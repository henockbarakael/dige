package org.epstesige.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import io.quarkus.panache.common.Page;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityManager;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.net.URI;
import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import org.epstesige.dto.FullFormResponse;
import org.epstesige.dto.FullFormResponseST1;
import org.epstesige.dto.FullFormResponseST2;
import org.epstesige.dto.FullFormResponseST3;
import org.epstesige.mappers.FullFormMapper;
import org.epstesige.models.FormSt;
import org.epstesige.models.User;
import org.epstesige.models.commun.CelluleOrientationFormation;
import org.epstesige.models.commun.EducationEnvironnementale;
import org.epstesige.models.commun.Etablissement;
import org.epstesige.models.commun.InformationRelativePersonnel;
import org.epstesige.models.commun.InformationsGenerale;
import org.epstesige.models.commun.InventaireBanc;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.models.commun.PersonnelEnseignant;
import org.epstesige.models.commun.ReferenceJuridique;
import org.epstesige.models.commun.ReglementVigueur;
import org.epstesige.models.commun.SanteSexuelleReproductive;
import org.epstesige.models.commun.SensibilisationContreAbus;
import org.epstesige.models.commun.StatistiqueEnseignantsForme;
import org.epstesige.models.commun.VihSida;
import org.epstesige.models.commun.Violences;
import org.epstesige.models.st_2.RepartitionAffectationNiveau;
import org.epstesige.repositories.st2_repo.RepartitionAffectationNiveauRepository;
import org.epstesige.repository.FormStRepository;
import org.epstesige.services.CommunFormSaverService;
import org.epstesige.services.FormEnsureService;
import org.epstesige.services.FormEventPublisher;
import org.epstesige.services.FormStCommandService;
import org.epstesige.services.st1_service.St1FormSaverService;
import org.epstesige.services.st2_service.St2FormSaverService;
import org.epstesige.services.st3_service.St3FormSaverService;
import org.epstesige.util.ExcelExportUtil;
import org.hibernate.Hibernate;
import org.jboss.logging.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

@Path("/form")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FormStController {
        private static final Logger LOG = Logger.getLogger(FormStController.class);

        @Inject
        CommunFormSaverService communService;

        @Inject
        FormStRepository repo;

        @Inject
        FormEnsureService ensureService;
        @Inject
        St1FormSaverService st1Service;
        @Inject
        FormStCommandService formStCommandService;
        @Inject
        St2FormSaverService st2Service;
        @Inject
        St3FormSaverService st3Service;
        @Inject
        FormEventPublisher formEventPublisher;
        @Inject
        FormStRepository formStRepository;
        @Inject
        EntityManager entityManager;

        // Injection de l'EntityManager pour requêtes JPQL
        @Inject
        EntityManager em;

        @Inject
        RepartitionAffectationNiveauRepository st2RepartitionAffectationRepository;

        /**
         * Récupère un formulaire et toutes ses sections liées (vue complète)
         * GET /form/{id}/full
         */
        @GET
        @Path("/{id}/full")
        public Response getFullById(@PathParam("id") Long id) {
                FormSt form = FormSt.findById(id);
                if (form == null) {
                        return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(buildFullResponse(form)).build();
        }

        // GET lecture pure (sauf ensure=true)
        @GET
        @Path("/full-by-keys")
        @Transactional
        public Response getFullByKeys(
                        @QueryParam("idetablissement") Long etablissement_id,
                        @QueryParam("idannee") Long idannee,
                        @QueryParam("type") String type,
                        @QueryParam("sousProvedId") Long sousProvedId,
                        @QueryParam("ensure") @DefaultValue("true") boolean ensure) {

        String reqId = java.util.UUID.randomUUID().toString().substring(0, 8);
        long t0 = System.nanoTime();

    if (type == null || type.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                            .entity("Le paramètre 'type' est requis").build();
    }

    String normalizedType = type.trim().toUpperCase(java.util.Locale.ROOT);
    LOG.infof("[%s] GET full-by-keys idetab=%s idannee=%s type=%s sousProvedId=%s ensure=%s",
                    reqId, etablissement_id, idannee, normalizedType, sousProvedId, ensure);

    // var foundOpt = formStRepository.findFullFormWithRelatio
    // etablissement_id, idannee, normalizedType, sousProvedId);
    var foundOpt = formStRepository.findFullFormWithRelations(etablissement_id, idannee, normalizedType, sousProvedId);

    if (foundOpt.isPresent()) {
            FormSt form = foundOpt.get();
            LOG.infof("[%s] FormSt trouvé: id=%s, etablissement_id=%s, nomEtab=%s, idannee=%s, type=%s, sousProvedId=%s",
                            reqId, form.getId(), form.getEtablissementId(), form.getNomEtab(), form.getIdannee(),
                        form.getType(),
                            form.getSousProvedId());
} else {
        LOG.infof("[%s] Aucun FormSt trouvé pour les critères donnés.", reqId);
}

    FormSt form = foundOpt.orElse(null);
    if (form == null && ensure) {
            if (etablissement_id == null || idannee == null || sousProvedId == null) {
                    return Response.status(Response.Status.BAD_REQUEST)
                                    .entity("Pour ensure=true, fournir idannee, sousProvedId (et idéalement etablissement_id)")
                                    .build();
            }
            Map<String, Object> etablissementInfos = ensureService.getEtablissementInfos(etablissement_id);
            Long provinceId = (Long) etablissementInfos.get("provinceId");
            Long provedId = (Long) etablissementInfos.get("provedId");
            String nomEtab = (String) etablissementInfos.get("nomEtab");
            // 1) Création en transaction séparée
            // FormSt ensured = ensureService.ensureFormTx(
            // normalizedType, idannee, sousProvedId, provedId, provinceId,
            // etablissement_id);

            // 1) Création en transaction séparée
            FormSt ensured = ensureService.ensureFormTx(normalizedType, idannee, sousProvedId, provedId, provinceId,
                            etablissement_id);
            ensured.setNomEtab(nomEtab);
            ensured.setProvedId(provedId);
            ensured.setProvinceId(provinceId);
            LOG.infof("[%s] Formulaire créé: id=%s, etablissement_id=%s", reqId, ensured.getId(),
                            ensured.getEtablissementId());

        // 2) Recharge dans une nouvelle transaction (après la fin de la transaction de
        // persistance)
        form = repo.findFullByIdWithRelations(ensured.getId())
                        .orElseThrow(() -> new IllegalStateException("Formulaire introuvable après persistance"));

        LOG.infof("[%s] Formulaire rechargé: id=%s, etablissement_id=%s", reqId, form.getId(),
                        form.getEtablissementId());
} else if (form == null) {
        return Response.status(Response.Status.NOT_FOUND)
                        .entity("Formulaire introuvable pour ces clés").build();
}

        Map<String, Object> response = new HashMap<>();

        // Champs communs à tous les types de formulaires
        response.put("informationsGenerales", form.getInformationsGenerale() != null ? form.getInformationsGenerale()
                        : new InformationsGenerale());
        response.put("referenceJuridique",
                        form.getReferenceJuridique() != null ? form.getReferenceJuridique() : new ReferenceJuridique());
        response.put("localisationAdministrative",
                        form.getLocalisationAdministrative() != null ? form.getLocalisationAdministrative()
                                        : new LocalisationAdministrative());
        response.put("localisationScolaire", form.getLocalisationScolaire() != null ? form.getLocalisationScolaire()
                        : new LocalisationScolaire());
        response.put("reglementVigueur",
                        form.getReglementVigueur() != null ? form.getReglementVigueur() : new ReglementVigueur());
        response.put("santeSexuelle",
                        form.getSanteSexuelle() != null ? form.getSanteSexuelle() : new SanteSexuelleReproductive());
        response.put("vihSida", form.getVihSida() != null ? form.getVihSida() : new VihSida());
        response.put("violences", form.getViolences() != null ? form.getViolences() : new Violences());
        response.put("statistiquesEnseignants",
                        form.getStatistiquesEnseignants() != null ? form.getStatistiquesEnseignants()
                                        : new StatistiqueEnseignantsForme());
        response.put("educationEnvironnementale",
                        form.getEducationEnvironnementale() != null ? form.getEducationEnvironnementale()
                                        : new EducationEnvironnementale());
        response.put("sensibilisationAbus", form.getSensibilisationAbus() != null ? form.getSensibilisationAbus()
                        : new SensibilisationContreAbus());
        response.put("infoPersonnel",
                        form.getInfoPersonnel() != null ? form.getInfoPersonnel() : new InformationRelativePersonnel());
        response.put("celluleOrientation", form.getCelluleOrientation() != null ? form.getCelluleOrientation()
                        : new CelluleOrientationFormation());
        response.put("personnel", form.getPersonnel() != null ? form.getPersonnel() : new PersonnelEnseignant());
        response.put("inventaireBanc",
                        form.getInventaireBanc() != null ? form.getInventaireBanc() : new InventaireBanc());

        switch (normalizedType) {
                case "ST1" -> {
                        FullFormResponseST1 st1Dto = FullFormMapper.toDtoST1(form);
                        response.put("form", st1Dto.getFormMetadata());
                        response.put("enseignantST1", st1Dto.getEnseignantST1());
                        response.put("infrastructureST1", st1Dto.getInfrastructureST1());
                        response.put("effectifsParAgeST1", st1Dto.getEffectifsParAgeST1());
                        response.put("groupesSpecifiquesST1", st1Dto.getGroupesSpecifiquesST1());
                        response.put("locauxST1", st1Dto.getLocauxST1());
                        response.put("manuelsEnfantsST1", st1Dto.getManuelsEnfantsST1());
                        response.put("personnelAdministratifST1", st1Dto.getPersonnelAdministratifST1());
                        response.put("guidesEducateursST1", st1Dto.getGuidesEducateursST1());
                }
                case "ST2" -> {
                        FullFormResponseST2 st2Dto = FullFormMapper.toDtoST2(form);
                        response.put("form", st2Dto.getFormMetadata());
                        response.put("classesAutoriseesEtOrganiseesST2", st2Dto.getClassesAutoriseesEtOrganiseesST2());
                        response.put("manuelsDisponiblesST2", st2Dto.getManuelsDisponiblesST2());
                        response.put("guidesPedagogiquesDisponiblesST2", st2Dto.getGuidesPedagogiquesDisponiblesST2());
                        response.put("personnelAdministratifEtOuvrierST2",
                                        st2Dto.getPersonnelAdministratifEtOuvrierST2());
                        response.put("etatDesLocauxST2", st2Dto.getEtatDesLocauxST2());
                        response.put("etatDesLocauxSpecifiquesST2", st2Dto.getEtatDesLocauxSpecifiquesST2());
                        response.put("environnementEtDeveloppementST2", st2Dto.getEnvironnementEtDeveloppementST2());
                        response.put("resultatsENAFEPSanteST2", st2Dto.getResultatsENAFEPSanteST2());
                        response.put("repartitionReleveST2", st2Dto.getRepartitionReleveST2());
                        response.put("repartitionEnseignantsEligiblesST2",
                                        st2Dto.getRepartitionEnseignantsEligiblesST2());
                        response.put("effectifsPreprimaireST2", st2Dto.getEffectifsPreprimaireST2());
                        response.put("effectifsPremiereST2", st2Dto.getEffectifsPremiereST2());
                        response.put("effectifsDeuxiemeST2", st2Dto.getEffectifsDeuxiemeST2());
                        response.put("effectifsTroisiemeST2", st2Dto.getEffectifsTroisiemeST2());
                        response.put("effectifsQuatriemeST2", st2Dto.getEffectifsQuatriemeST2());
                        response.put("effectifsCinquiemeST2", st2Dto.getEffectifsCinquiemeST2());
                        response.put("effectifsSixiemeST2", st2Dto.getEffectifsSixiemeST2());
                        response.put("equipementsAteliersOuLaboratoiresST2",
                                        st2Dto.getEquipementsAteliersOuLaboratoiresST2());
                        response.put("repartitionAffectationNiveauST2", st2Dto.getRepartitionAffectationNiveauST2());
                }
                case "ST3" -> {
                        FullFormResponseST3 st3Dto = FullFormMapper.toDtoST3(form);
                        response.put("form", st3Dto.getFormMetadata());
                        response.put("disponibiliteProgrammeNationalST3",
                                        st3Dto.getDisponibiliteProgrammeNationalST3());
                        response.put("documentationST3", st3Dto.getDocumentationST3());
                        response.put("dualInputSectionST3", st3Dto.getDualInputSectionST3());
                        response.put("formationST3", st3Dto.getFormationST3());
                        response.put("infrastructureActivitesST3", st3Dto.getInfrastructureActivitesST3());
                        response.put("manuelDisponibleNiveauST3", st3Dto.getManuelDisponibleNiveauST3());
                        response.put("nombreLocauxCaracteristiqueEtatMurST3",
                                        st3Dto.getNombreLocauxCaracteristiqueEtatMurST3());
                        response.put("nombreLocauxCaracteristiqueEtatNatureToilletteST3",
                                        st3Dto.getNombreLocauxCaracteristiqueEtatNatureToilletteST3());
                        response.put("noteSectionST3", st3Dto.getNoteSectionST3());
                        response.put("personnelEnseignantSexeQualificationST3",
                                        st3Dto.getPersonnelEnseignantSexeQualificationST3());
                        response.put("repartitionTempsFormationST3", st3Dto.getRepartitionTempsFormationST3());
                        response.put("reseauxEnvironnementST3", st3Dto.getReseauxEnvironnementST3());
                        response.put("effectifEleveInscritSexeAnneeEtudeAgeRevoluST3",
                                        st3Dto.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3());
                        response.put("personnelAdministratifFonctionSexeST3",
                                        st3Dto.getPersonnelAdministratifFonctionSexeST3());
                        response.put("elevesST3", st3Dto.getElevesST3());
                        response.put("enregistrementEquipementsST3", st3Dto.getEnregistrementEquipementsST3());
                        response.put("equipementsExistantsST3", st3Dto.getEquipementsExistantsST3());
                        response.put("resultatsExamenEtatST3", st3Dto.getResultatsExamenEtatST3());
                        response.put("resultatsJuryNationalST3", st3Dto.getResultatsJuryNationalST3());
                }
                default -> {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("Type de formulaire inconnu : " + type).build();
                }
        }

        long ms = (System.nanoTime() - t0) / 1_000_000;
        LOG.infof("[%s] ✅ OK full-by-keys en %d ms", reqId, ms);
        return Response.ok(response).build();
        }

        // Endpoint d’ensure explicite (idempotent)
        @PUT
        @Path("/full-by-keys/ensure")
        @Transactional
        public Response ensureFullByKeys(
                        @QueryParam("idannee") Long idannee,
                        @QueryParam("type") String type,
                        @QueryParam("sousProvedId") Long sousProvedId,
                        @QueryParam("provedId") Long provedId,
                        @QueryParam("provinceId") Long provinceId,
                        @QueryParam("idetablissement") Long etablissement_id) {
                if (type == null || type.isBlank())
                        return Response.status(Response.Status.BAD_REQUEST).entity("type requis").build();
                if (etablissement_id == null)
                        return Response.status(Response.Status.BAD_REQUEST).entity("etablissement_id requis").build();
                if (idannee == null || sousProvedId == null)
                        return Response.status(Response.Status.BAD_REQUEST).entity("idannee et sousProvedId requis")
                                        .build();

                String normalizedType = type.trim().toUpperCase(java.util.Locale.ROOT);

                var form = ensureService.ensureFormTx(
                                normalizedType, idannee, sousProvedId, provedId, provinceId, etablissement_id);

                // Renvoie le squelette complet mappé
                Object dto = switch (normalizedType) {
                        case "ST1" -> FullFormMapper.toDtoST1(form);
                        case "ST2" -> FullFormMapper.toDtoST2(form);
                        case "ST3" -> FullFormMapper.toDtoST3(form);
                        default -> null;
                };
                if (dto == null) {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("Type de formulaire inconnu : " + type).build();
        }
        return Response.ok(dto).build();
}

@GET
@Path("/full-by-keys-noetab")
@Transactional
public Response getFullByKeysNoEtab(
                @QueryParam("idannee") Long idannee,
                @QueryParam("type") String type,
                @QueryParam("sousProvedId") Long sousProvedId,
                @QueryParam("ensure") @DefaultValue("true") boolean ensure) {

        String reqId = java.util.UUID.randomUUID().toString().substring(0, 8);
        long t0 = System.nanoTime();

                if (type == null || type.isBlank()) {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("Le paramètre 'type' est requis").build();
                }

                String normalizedType = type.trim().toUpperCase(java.util.Locale.ROOT);
                LOG.infof("[%s] GET full-by-keys-noetab idannee=%s type=%s sousProvedId=%s ensure=%s",
                                reqId, idannee, normalizedType, sousProvedId, ensure);

                // 👉 Ici on ne passe pas idetablissement
                var foundOpt = formStRepository.findFullFormWithRelations(null, idannee, normalizedType, sousProvedId);

                FormSt form = foundOpt.orElse(null);

                if (form == null && ensure) {
                        if (idannee == null || sousProvedId == null) {
                                return Response.status(Response.Status.BAD_REQUEST)
                                                .entity("Pour ensure=true, fournir idannee et sousProvedId").build();
                        }

                        // ⚠️ Ici pas d’etabId → donc ensureService doit gérer ça
                        FormSt ensured = ensureService.ensureFormTx(normalizedType, idannee, sousProvedId, null, null,
                                        null);

                        LOG.infof("[%s] Formulaire créé: id=%s", reqId, ensured.getId());

                        form = repo.findFullByIdWithRelations(ensured.getId())
                                        .orElseThrow(() -> new IllegalStateException(
                                                        "Formulaire introuvable après persistance"));

                        LOG.infof("[%s] Formulaire rechargé: id=%s", reqId, form.getId());
                } else if (form == null) {
                        return Response.status(Response.Status.NOT_FOUND)
                                        .entity("Formulaire introuvable pour ces clés").build();
                }

                // 📝 Ensuite tu gardes exactement le même bloc de construction de `response`
                Map<String, Object> response = new HashMap<>();
                response.put("informationsGenerales",
                                form.getInformationsGenerale() != null ? form.getInformationsGenerale()
                                                : new InformationsGenerale());
                response.put("referenceJuridique",
                                form.getReferenceJuridique() != null ? form.getReferenceJuridique()
                                                : new ReferenceJuridique());
                response.put("localisationAdministrative",
                                form.getLocalisationAdministrative() != null ? form.getLocalisationAdministrative()
                                                : new LocalisationAdministrative());
                response.put("localisationScolaire",
                                form.getLocalisationScolaire() != null ? form.getLocalisationScolaire()
                                                : new LocalisationScolaire());
                response.put("reglementVigueur",
                                form.getReglementVigueur() != null ? form.getReglementVigueur()
                                                : new ReglementVigueur());
                response.put("santeSexuelle",
                                form.getSanteSexuelle() != null ? form.getSanteSexuelle()
                                                : new SanteSexuelleReproductive());
                response.put("vihSida", form.getVihSida() != null ? form.getVihSida() : new VihSida());
                response.put("violences", form.getViolences() != null ? form.getViolences() : new Violences());
                response.put("statistiquesEnseignants",
                                form.getStatistiquesEnseignants() != null ? form.getStatistiquesEnseignants()
                                                : new StatistiqueEnseignantsForme());
                response.put("educationEnvironnementale",
                                form.getEducationEnvironnementale() != null ? form.getEducationEnvironnementale()
                                                : new EducationEnvironnementale());
                response.put("sensibilisationAbus",
                                form.getSensibilisationAbus() != null ? form.getSensibilisationAbus()
                                                : new SensibilisationContreAbus());
                response.put("infoPersonnel",
                                form.getInfoPersonnel() != null ? form.getInfoPersonnel()
                                                : new InformationRelativePersonnel());
                response.put("celluleOrientation", form.getCelluleOrientation() != null ? form.getCelluleOrientation()
                                : new CelluleOrientationFormation());
                response.put("personnel",
                                form.getPersonnel() != null ? form.getPersonnel() : new PersonnelEnseignant());
                response.put("inventaireBanc",
                                form.getInventaireBanc() != null ? form.getInventaireBanc() : new InventaireBanc());

                // 👉 Même switch selon le type
                switch (normalizedType) {
                        case "ST1" -> {
                                FullFormResponseST1 st1Dto = FullFormMapper.toDtoST1(form);
                                response.put("form", st1Dto.getFormMetadata());
                                response.put("enseignantST1", st1Dto.getEnseignantST1());
                                response.put("infrastructureST1", st1Dto.getInfrastructureST1());
                                response.put("effectifsParAgeST1", st1Dto.getEffectifsParAgeST1());
                                response.put("groupesSpecifiquesST1", st1Dto.getGroupesSpecifiquesST1());
                                response.put("locauxST1", st1Dto.getLocauxST1());
                                response.put("manuelsEnfantsST1", st1Dto.getManuelsEnfantsST1());
                                response.put("personnelAdministratifST1", st1Dto.getPersonnelAdministratifST1());
                                response.put("guidesEducateursST1", st1Dto.getGuidesEducateursST1());
                        }
                        case "ST2" -> {
                                FullFormResponseST2 st2Dto = FullFormMapper.toDtoST2(form);
                                response.put("form", st2Dto.getFormMetadata());
                                response.put("classesAutoriseesEtOrganiseesST2",
                                                st2Dto.getClassesAutoriseesEtOrganiseesST2());
                                response.put("manuelsDisponiblesST2", st2Dto.getManuelsDisponiblesST2());
                                response.put("guidesPedagogiquesDisponiblesST2",
                                                st2Dto.getGuidesPedagogiquesDisponiblesST2());
                                response.put("personnelAdministratifEtOuvrierST2",
                                                st2Dto.getPersonnelAdministratifEtOuvrierST2());
                                response.put("etatDesLocauxST2", st2Dto.getEtatDesLocauxST2());
                                response.put("etatDesLocauxSpecifiquesST2", st2Dto.getEtatDesLocauxSpecifiquesST2());
                                response.put("environnementEtDeveloppementST2",
                                                st2Dto.getEnvironnementEtDeveloppementST2());
                                response.put("resultatsENAFEPSanteST2", st2Dto.getResultatsENAFEPSanteST2());
                                response.put("repartitionReleveST2", st2Dto.getRepartitionReleveST2());
                                response.put("repartitionEnseignantsEligiblesST2",
                                                st2Dto.getRepartitionEnseignantsEligiblesST2());
                                response.put("effectifsPreprimaireST2", st2Dto.getEffectifsPreprimaireST2());
                                response.put("effectifsPremiereST2", st2Dto.getEffectifsPremiereST2());
                                response.put("effectifsDeuxiemeST2", st2Dto.getEffectifsDeuxiemeST2());
                                response.put("effectifsTroisiemeST2", st2Dto.getEffectifsTroisiemeST2());
                                response.put("effectifsQuatriemeST2", st2Dto.getEffectifsQuatriemeST2());
                                response.put("effectifsCinquiemeST2", st2Dto.getEffectifsCinquiemeST2());
                                response.put("effectifsSixiemeST2", st2Dto.getEffectifsSixiemeST2());
                                response.put("equipementsAteliersOuLaboratoiresST2",
                                                st2Dto.getEquipementsAteliersOuLaboratoiresST2());
                                response.put("repartitionAffectationNiveauST2",
                                                st2Dto.getRepartitionAffectationNiveauST2());
                        }
                        case "ST3" -> {
                                FullFormResponseST3 st3Dto = FullFormMapper.toDtoST3(form);
                                response.put("form", st3Dto.getFormMetadata());
                                response.put("disponibiliteProgrammeNationalST3",
                                                st3Dto.getDisponibiliteProgrammeNationalST3());
                                response.put("documentationST3", st3Dto.getDocumentationST3());
                                response.put("dualInputSectionST3", st3Dto.getDualInputSectionST3());
                                response.put("formationST3", st3Dto.getFormationST3());
                                response.put("infrastructureActivitesST3", st3Dto.getInfrastructureActivitesST3());
                                response.put("manuelDisponibleNiveauST3", st3Dto.getManuelDisponibleNiveauST3());
                                response.put("nombreLocauxCaracteristiqueEtatMurST3",
                                                st3Dto.getNombreLocauxCaracteristiqueEtatMurST3());
                                response.put("nombreLocauxCaracteristiqueEtatNatureToilletteST3",
                                                st3Dto.getNombreLocauxCaracteristiqueEtatNatureToilletteST3());
                                response.put("noteSectionST3", st3Dto.getNoteSectionST3());
                                response.put("personnelEnseignantSexeQualificationST3",
                                                st3Dto.getPersonnelEnseignantSexeQualificationST3());
                                response.put("repartitionTempsFormationST3", st3Dto.getRepartitionTempsFormationST3());
                                response.put("reseauxEnvironnementST3", st3Dto.getReseauxEnvironnementST3());
                                response.put("effectifEleveInscritSexeAnneeEtudeAgeRevoluST3",
                                                st3Dto.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3());
                                response.put("personnelAdministratifFonctionSexeST3",
                                                st3Dto.getPersonnelAdministratifFonctionSexeST3());
                                response.put("elevesST3", st3Dto.getElevesST3());
                                response.put("enregistrementEquipementsST3", st3Dto.getEnregistrementEquipementsST3());
                                response.put("equipementsExistantsST3", st3Dto.getEquipementsExistantsST3());
                                response.put("resultatsExamenEtatST3", st3Dto.getResultatsExamenEtatST3());
                                response.put("resultatsJuryNationalST3", st3Dto.getResultatsJuryNationalST3());
                        }
                        default -> {
                                return Response.status(Response.Status.BAD_REQUEST)
                                                .entity("Type de formulaire inconnu : " + type).build();
                        }
                }

                long ms = (System.nanoTime() - t0) / 1_000_000;
                LOG.infof("[%s] ✅ OK full-by-keys-noetab en %d ms", reqId, ms);
                return Response.ok(response).build();
        }


        private Map<String, Object> buildUpdateFormulaire(String type) {
                Map<String, Object> formulaire = new HashMap<>();

                switch (type.toLowerCase()) {
                        case "st2":
                                // Champs de base
                                formulaire.put("province", null);
                                formulaire.put("proved", null);
                                formulaire.put("sousProved", null);
                                formulaire.put("centreRegroupement", null);
                                formulaire.put("nom_etablissement", null);
                                formulaire.put("nomChefEtablissement", null);
                                formulaire.put("typeEtablissement", null);
                                formulaire.put("niveauxEnseignement", null);
                                formulaire.put("capaciteAccueil", null);
                                formulaire.put("nombreEleves", null);
                                formulaire.put("nombreEnseignants", null);
                                formulaire.put("adresse_etablissement", null);
                                formulaire.put("telephone_etablissement", null);
                                formulaire.put("email", null);
                                formulaire.put("anneeCreation", null);
                                formulaire.put("infrastructures", null);
                                formulaire.put("validation", false);
                                formulaire.put("created_at", null);
                                formulaire.put("annee", null);
                                formulaire.put("ville", null);
                                formulaire.put("territoire_commune", null);
                                formulaire.put("village", null);
                                formulaire.put("province_educationnelle", null);
                                formulaire.put("sous_division", null);
                                formulaire.put("code_adm_ets", null);
                                formulaire.put("code_adm_ets_auto", null);
                                formulaire.put("regime_gestion", null);
                                formulaire.put("latitude", null);
                                formulaire.put("longitude", null);
                                formulaire.put("altitude", null);
                                formulaire.put("centre_regroupement", null);
                                formulaire.put("milieu", null);
                                formulaire.put("reference_juridique", null);
                                formulaire.put("matricule_secope", null);
                                formulaire.put("etat_etablissement", null);
                                formulaire.put("statut_occupation", null);
                                formulaire.put("programmes_officiels", null);
                                formulaire.put("copa", null);
                                formulaire.put("copa_operationnel", null);
                                formulaire.put("reunions_pv", 0);
                                formulaire.put("nombre_femmes_copa", 0);
                                formulaire.put("coges", null);
                                formulaire.put("coges_operationnel", null);
                                formulaire.put("reunions_rapport", 0);
                                formulaire.put("nombre_femmes_coges", 0);
                                formulaire.put("locaux_utilises", null);
                                formulaire.put("nom_second_etablissement", null);
                                formulaire.put("point_eau", null);
                                formulaire.put("type_point_eau", null);
                                formulaire.put("sources_energie", null);
                                formulaire.put("type_sources_energie", null);
                                formulaire.put("latrines", null);
                                formulaire.put("nombre_compartiments", 0);
                                formulaire.put("compartiments_filles", 0);
                                formulaire.put("cour_recreation", null);
                                formulaire.put("terrain_jeux", null);
                                formulaire.put("cloture", null);
                                formulaire.put("nature_cloture", null);
                                formulaire.put("intinternat", null);
                                formulaire.put("programme_refugies", null);
                                formulaire.put("nom_organisme", null);
                                formulaire.put("projet_develope", null);
                                formulaire.put("prevision_budgetaire", null);
                                formulaire.put("plan_action_operationel", null);
                                formulaire.put("tableau_bord", null);
                                formulaire.put("rap_organisee", null);
                                formulaire.put("nb_educateurs_formes", 0);
                                formulaire.put("nb_enseignants_cotes_positivement", 0);
                                formulaire.put("nb_enseignants_inspectes", 0);
                                formulaire.put("chef_formation", null);
                                formulaire.put("chef_cote_positivement", null);
                                formulaire.put("st2_activites_parascolaires", null);
                                formulaire.put("st2_unite_pedagogique", null);
                                formulaire.put("st2_gouvernement_eleves", null);
                                formulaire.put("st2_pv_eleves", 0);
                                formulaire.put("st2_manuel_procedure", null);
                                formulaire.put("st2_plan_communication", null);
                                formulaire.put("st2_participation_rep", null);
                                formulaire.put("st2_reseaux_locaux_directeurs", null);
                                formulaire.put("st2_etablissement_locaux_directeurs_rld", null);
                                formulaire.put("st2_dispose_arbres", null);
                                formulaire.put("st2_nombre_arbres_plantes", 0);
                                formulaire.put("st2_enseignants_formes_premiers_soins", 0);
                                formulaire.put("st2_coins_dechets", null);
                                formulaire.put("st2_femmes_enseignantes_recrutees", 0);
                                formulaire.put("st2_enseignants_formes_genre", 0);

                                // Champs de violences
                                formulaire.put("intimidation_g", 0);
                                formulaire.put("intimidation_f", 0);
                                formulaire.put("chatiment_g", 0);
                                formulaire.put("chatiment_f", 0);
                                formulaire.put("harcelement_g", 0);
                                formulaire.put("harcelement_f", 0);
                                formulaire.put("discrimination_g", 0);
                                formulaire.put("discrimination_f", 0);
                                formulaire.put("abus_sexuels_g", 0);
                                formulaire.put("abus_sexuels_f", 0);
                                formulaire.put("autres_violences_g", 0);
                                formulaire.put("autres_violences_f", 0);

                                // Champs booléens
                                formulaire.put("vih_sida_enseigne", false);
                                formulaire.put("vih_sida_programme", false);
                                formulaire.put("vih_sida_discipline", false);
                                formulaire.put("vih_sida_active_parascolaire", false);
                                formulaire.put("sante_reproductive_enseigne", false);
                                formulaire.put("sante_reproductive_programme", false);
                                formulaire.put("sante_reproductive_discipline", false);
                                formulaire.put("sante_reproductive_parascolaire", false);
                                formulaire.put("sensibilisation_abus_enseigne", false);
                                formulaire.put("sensibilisation_abus_programme", false);
                                formulaire.put("sensibilisation_abus_discipline", false);
                                formulaire.put("sensibilisation_abus_parascolaire", false);
                                formulaire.put("education_environnementale_enseigne", false);
                                formulaire.put("education_environnementale_programme", false);
                                formulaire.put("education_environnementale_discipline", false);
                                formulaire.put("education_environnementale_parascolaire", false);
                                formulaire.put("reglement_securite_physique", false);
                                formulaire.put("reglement_discrimination", false);
                                formulaire.put("reglement_harcelement", false);
                                formulaire.put("cellule_orientation_evf", false);
                                formulaire.put("enseignants_evf_formes", false);

                                // Champs numériques
                                formulaire.put("nb_enseignants_evf", 0);
                                formulaire.put("nb_enseignants_forme_h", 0);
                                formulaire.put("nb_enseignants_forme_f", 0);
                                formulaire.put("nb_enseignants_evf_dispense_h", 0);
                                formulaire.put("nb_enseignants_evf_dispense_f", 0);

                                        // Classes et effectifs
                                        formulaire.put("st2_nombre_classes_autorise_0", 0);
                                        formulaire.put("st2_nombre_classes_organise_0", 0);
                                        formulaire.put("st2_nombre_classes_autorise_1", 0);
                                        formulaire.put("st2_nombre_classes_organise_1", 0);
                                        formulaire.put("st2_nombre_classes_autorise_2", 0);
                                        formulaire.put("st2_nombre_classes_organise_2", 0);
                                        formulaire.put("st2_nombre_classes_autorise_3", 0);
                                        formulaire.put("st2_nombre_classes_organise_3", 0);
                                        formulaire.put("st2_nombre_classes_autorise_4", 0);
                                        formulaire.put("st2_nombre_classes_organise_4", 0);
                                        formulaire.put("st2_nombre_classes_autorise_5", 0);
                                        formulaire.put("st2_nombre_classes_organise_5", 0);
                                        formulaire.put("st2_nombre_classes_autorise_6", 0);
                                        formulaire.put("st2_nombre_classes_organise_6", 0);

                                // Effectifs pré-primaires
                                formulaire.put("st2_nombre_preprimaire_g_moins6", 0);
                                formulaire.put("st2_nombre_preprimaire_f_moins6", 0);
                                formulaire.put("st2_nombre_preprimaire_f_6", 0);
                                formulaire.put("st2_nombre_preprimaire_g_7", 0);
                                formulaire.put("st2_nombre_preprimaire_g_8", 0);
                                formulaire.put("st2_nombre_preprimaire_g_6", 0);
                                formulaire.put("st2_nombre_preprimaire_f_7", 0);
                                formulaire.put("st2_nombre_preprimaire_f_8", 0);
                                formulaire.put("st2_nombre_preprimaire_g_9", 0);
                                formulaire.put("st2_nombre_preprimaire_f_9", 0);
                                formulaire.put("st2_nombre_preprimaire_g_10", 0);
                                formulaire.put("st2_nombre_preprimaire_f_10", 0);
                                formulaire.put("st2_nombre_preprimaire_g_11", 0);
                                formulaire.put("st2_nombre_preprimaire_f_11", 0);
                                formulaire.put("st2_nombre_preprimaire_g_plus11", 0);
                                formulaire.put("st2_nombre_preprimaire_f_plus11", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_redoublons", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_redoublons", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_redoublons_de6", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_redoublons_de6", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_internants", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_internants", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_orphelins", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_orphelins", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_autochtone", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_autochtone", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_etrangers", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_etrangers", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_refugies", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_refugies", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_deplaces", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_deplaces", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_reintegrants", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_reintegrants", 0);
                                formulaire.put("st2_nombre_preprimaire_g_dont_avec_handicap", 0);
                                formulaire.put("st2_nombre_preprimaire_f_dont_avec_handicap", 0);

                                // Effectifs première année
                                formulaire.put("st2_nombre_premiere_g_moins6", 0);
                                formulaire.put("st2_nombre_premiere_f_moins6", 0);
                                formulaire.put("st2_nombre_premiere_g_6", 0);
                                formulaire.put("st2_nombre_premiere_f_6", 0);
                                formulaire.put("st2_nombre_premiere_g_7", 0);
                                formulaire.put("st2_nombre_premiere_f_7", 0);
                                formulaire.put("st2_nombre_premiere_g_8", 0);
                                formulaire.put("st2_nombre_premiere_f_8", 0);
                                formulaire.put("st2_nombre_premiere_g_9", 0);
                                formulaire.put("st2_nombre_premiere_f_9", 0);
                                formulaire.put("st2_nombre_premiere_g_10", 0);
                                formulaire.put("st2_nombre_premiere_f_10", 0);
                                formulaire.put("st2_nombre_premiere_g_11", 0);
                                formulaire.put("st2_nombre_premiere_f_11", 0);
                                formulaire.put("st2_nombre_premiere_g_plus11", 0);
                                formulaire.put("st2_nombre_premiere_f_plus11", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_redoublons", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_redoublons", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_redoublons_de6", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_redoublons_de6", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_internants", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_internants", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_orphelins", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_orphelins", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_autochtone", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_autochtone", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_etrangers", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_etrangers", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_refugies", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_refugies", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_deplaces", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_deplaces", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_reintegrants", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_reintegrants", 0);
                                formulaire.put("st2_nombre_premiere_g_dont_avec_handicap", 0);
                                formulaire.put("st2_nombre_premiere_f_dont_avec_handicap", 0);

                                // Ajoutez les autres champs spécifiques à ST2 ici...
                                break;

                        case "st1":
                                // Champs spécifiques à ST1

                                formulaire.put("province", null);
                                formulaire.put("proved", null);
                                formulaire.put("sousProved", null);
                                formulaire.put("centreRegroupement", null);
                                formulaire.put("nom_etablissement", null);
                                formulaire.put("nomChefEtablissement", null);
                                formulaire.put("adresse_etablissement", null);
                                formulaire.put("telephone_etablissement", null);
                                formulaire.put("email", null);
                                formulaire.put("validation", false);
                                formulaire.put("created_at", null);
                                formulaire.put("nom_chef_etablissement", null);
                                formulaire.put("ville", null);
                                formulaire.put("territoire_commune", null);
                                formulaire.put("village", null);
                                formulaire.put("province_educationnelle", null);
                                formulaire.put("sous_division", null);
                                formulaire.put("code_adm_ets_auto", null);
                                formulaire.put("annee", null);
                                formulaire.put("latitude", null);
                                formulaire.put("longitude", null);
                                formulaire.put("altitude", null);
                                formulaire.put("centre_regroupement", null);
                                formulaire.put("milieu", null);
                                formulaire.put("regime_gestion", null);
                                formulaire.put("reference_juridique", null);
                                formulaire.put("matricule_secope", null);
                                formulaire.put("etat_etablissement", null);
                                formulaire.put("statut_occupation", null);
                                formulaire.put("programmes_officiels", null);
                                formulaire.put("copa", null);
                                formulaire.put("copa_operationnel", null);
                                formulaire.put("reunions_pv", 0);
                                formulaire.put("nbr_femmes_dans_copa", 0);
                                formulaire.put("coges", null);
                                formulaire.put("coges_operationnel", null);
                                formulaire.put("reunions_rapport", 0);
                                formulaire.put("nmb_femme_dans_coges", 0);
                                formulaire.put("locaux_utilises", null);
                                formulaire.put("nom_second_etablissement", null);
                                formulaire.put("point_eau", null);
                                formulaire.put("type_point_eau", null);
                                formulaire.put("sources_energie", null);
                                formulaire.put("type_sources_energie", null);
                                formulaire.put("latrines", null);
                                formulaire.put("nombre_compartiments", 0);
                                formulaire.put("compartiments_filles", 0);
                                formulaire.put("cour_recreation", null);
                                formulaire.put("terrain_jeux", null);
                                formulaire.put("cloture", null);
                                formulaire.put("nature_cloture", null);
                                formulaire.put("internat", null);
                                formulaire.put("etablissement_pris_en_charge_programme_refugies", null);
                                formulaire.put("par_quel_organisme", null);
                                formulaire.put("projet_etablissement", null);
                                formulaire.put("prevision_budgetaire", null);
                                formulaire.put("plan_action", null);
                                formulaire.put("tableau_bord", null);
                                formulaire.put("revue_performance", null);
                                formulaire.put("educateurs_formes", 0);
                                formulaire.put("educateurs_cotes_positifs", 0);
                                formulaire.put("educateurs_inspectes", 0);
                                formulaire.put("chef_formation", null);
                                formulaire.put("chef_cote_positif", null);

                                // Violences
                                formulaire.put("intimidation_g", 0);
                                formulaire.put("intimidation_f", 0);
                                formulaire.put("chatiment_g", 0);
                                formulaire.put("chatiment_f", 0);
                                formulaire.put("harcelement_g", 0);
                                formulaire.put("harcelement_f", 0);
                                formulaire.put("discrimination_g", 0);
                                formulaire.put("discrimination_f", 0);
                                formulaire.put("abus_sexuels_g", 0);
                                formulaire.put("abus_sexuels_f", 0);
                                formulaire.put("autres_violences_g", 0);
                                formulaire.put("autres_violences_f", 0);
                                formulaire.put("nb_reunion_visite_inspection_annee_passee", 0);

                                // Booléens
                                formulaire.put("vih_sida_enseigne", false);
                                formulaire.put("vih_sida_programme", false);
                                formulaire.put("vih_sida_discipline", false);
                                formulaire.put("vih_sida_active_parascolaire", false);
                                formulaire.put("sante_reproductive_enseigne", false);
                                formulaire.put("sante_reproductive_programme", false);
                                formulaire.put("sante_reproductive_discipline", false);
                                formulaire.put("sante_reproductive_parascolaire", false);
                                formulaire.put("sensibilisation_abus_enseigne", false);
                                formulaire.put("sensibilisation_abus_programme", false);
                                formulaire.put("sensibilisation_abus_discipline", false);
                                formulaire.put("sensibilisation_abus_parascolaire", false);
                                formulaire.put("education_environnementale_enseigne", false);
                                formulaire.put("education_environnementale_programme", false);
                                formulaire.put("education_environnementale_discipline", false);
                                formulaire.put("education_environnementale_parascolaire", false);
                                formulaire.put("reglement_securite_physique", false);
                                formulaire.put("reglement_discrimination", false);
                                formulaire.put("reglement_harcelement", false);
                                formulaire.put("cellule_orientation_evf1", false);
                                formulaire.put("enseignants_evf_formes", false);

                                // Numériques
                                formulaire.put("nb_enseignants_evf", 0);
                                formulaire.put("nb_enseignants_forme_h", 0);
                                formulaire.put("nb_enseignants_forme_f", 0);
                                formulaire.put("nb_enseignants_evf_dispense_h", 0);
                                formulaire.put("nb_enseignants_evf_dispense_f", 0);
                                formulaire.put("personnel_eligible_retraite", 0);

                                // Directeurs et personnel administratif
                                formulaire.put("-d4_directeur_h", 0);
                                formulaire.put("-d4_directeur_adjoint_h", 0);
                                formulaire.put("-d4_directeur_f", 0);
                                formulaire.put("-d4_directeur_adjoint_f", 0);
                                formulaire.put("-d4_surveillant_h", 0);
                                formulaire.put("-d4_surveillant_f", 0);
                                formulaire.put("-d4_ouvrier_h", 0);
                                formulaire.put("-d4_ouvrier_f", 0);

                                formulaire.put("em_directeur_h", 0);
                                formulaire.put("em_directeur_f", 0);
                                formulaire.put("em_directeur_adjoint_h", 0);
                                formulaire.put("em_directeur_adjoint_f", 0);
                                formulaire.put("em_surveillant_h", 0);
                                formulaire.put("em_surveillant_f", 0);
                                formulaire.put("em_ouvrier_h", 0);
                                formulaire.put("em_ouvrier_f", 0);

                                formulaire.put("d4_directeur_h", 0);
                                formulaire.put("d4_directeur_f", 0);
                                formulaire.put("d4_directeur_adjoint_h", 0);
                                formulaire.put("d4_directeur_adjoint_f", 0);
                                formulaire.put("d4_surveillant_h", 0);
                                formulaire.put("d4_surveillant_f", 0);
                                formulaire.put("d4_ouvrier_h", 0);
                                formulaire.put("d4_ouvrier_f", 0);

                                formulaire.put("p6_directeur_h", 0);
                                formulaire.put("p6_directeur_f", 0);
                                formulaire.put("p6_directeur_adjoint_h", 0);
                                formulaire.put("p6_directeur_adjoint_f", 0);
                                formulaire.put("p6_surveillant_h", 0);
                                formulaire.put("p6_surveillant_f", 0);
                                formulaire.put("p6_ouvrier_h", 0);
                                formulaire.put("p6_ouvrier_f", 0);

                                formulaire.put("d6_directeur_h", 0);
                                formulaire.put("d6_directeur_f", 0);
                                formulaire.put("d6_directeur_adjoint_h", 0);
                                formulaire.put("d6_directeur_adjoint_f", 0);
                                formulaire.put("d6_surveillant_h", 0);
                                formulaire.put("d6_surveillant_f", 0);
                                formulaire.put("d6_ouvrier_h", 0);
                                formulaire.put("d6_ouvrier_f", 0);

                                formulaire.put("autres_directeur_h", 0);
                                formulaire.put("autres_directeur_f", 0);
                                formulaire.put("autres_directeur_adjoint_h", 0);
                                formulaire.put("autres_directeur_adjoint_f", 0);
                                formulaire.put("autres_surveillant_h", 0);
                                formulaire.put("autres_surveillant_f", 0);
                                formulaire.put("autres_ouvrier_h", 0);
                                formulaire.put("autres_ouvrier_f", 0);

                                // Salles autorisées et organisées
                                formulaire.put("nb_salles_autorisees_1ere", 0);
                                formulaire.put("nb_salles_autorisees_2eme", 0);
                                formulaire.put("nb_salles_autorisees_3eme", 0);
                                formulaire.put("nb_salles_organisees_1ere", 0);
                                formulaire.put("nb_salles_organisees_2eme", 0);
                                formulaire.put("nb_salles_organisees_3eme", 0);

                                // Effectifs par âge et niveau
                                formulaire.put("effectif_garcons_-3ans_1ere", 0);
                                formulaire.put("effectif_filles_-3ans_1ere", 0);
                                formulaire.put("effectif_garcons_3ans_1ere", 0);
                                formulaire.put("effectif_filles_3ans_1ere", 0);
                                formulaire.put("effectif_garcons_4ans_1ere", 0);
                                formulaire.put("effectif_filles_4ans_1ere", 0);
                                formulaire.put("effectif_garcons_5ans_1ere", 0);
                                formulaire.put("effectif_filles_5ans_1ere", 0);
                                formulaire.put("effectif_garcons_+ 5ans_1ere", 0);
                                formulaire.put("effectif_filles_+ 5ans_1ere", 0);

                                formulaire.put("effectif_garcons_-3ans_2eme", 0);
                                formulaire.put("effectif_filles_-3ans_2eme", 0);
                                formulaire.put("effectif_garcons_3ans_2eme", 0);
                                formulaire.put("effectif_filles_3ans_2eme", 0);
                                formulaire.put("effectif_garcons_4ans_2eme", 0);
                                formulaire.put("effectif_filles_4ans_2eme", 0);
                                formulaire.put("effectif_garcons_5ans_2eme", 0);
                                formulaire.put("effectif_filles_5ans_2eme", 0);
                                formulaire.put("effectif_garcons_+ 5ans_2eme", 0);
                                formulaire.put("effectif_filles_+ 5ans_2eme", 0);

                                formulaire.put("effectif_garcons_-3ans_3eme", 0);
                                formulaire.put("effectif_filles_-3ans_3eme", 0);
                                formulaire.put("effectif_garcons_3ans_3eme", 0);
                                formulaire.put("effectif_filles_3ans_3eme", 0);
                                formulaire.put("effectif_garcons_4ans_3eme", 0);
                                formulaire.put("effectif_filles_4ans_3eme", 0);
                                formulaire.put("effectif_garcons_5ans_3eme", 0);
                                formulaire.put("effectif_filles_5ans_3eme", 0);
                                formulaire.put("effectif_garcons_+ 5ans_3eme", 0);
                                formulaire.put("effectif_filles_+ 5ans_3eme", 0);

                                // Groupes spécifiques
                                formulaire.put("autochtones_garcons_1ere", 0);
                                formulaire.put("autochtones_filles_1ere", 0);
                                formulaire.put("autochtones_garcons_2eme", 0);
                                formulaire.put("autochtones_filles_2eme", 0);
                                formulaire.put("autochtones_garcons_3eme", 0);
                                formulaire.put("autochtones_filles_3eme", 0);

                                formulaire.put("etrangers_garcons_1ere", 0);
                                formulaire.put("etrangers_filles_1ere", 0);
                                formulaire.put("etrangers_garcons_2eme", 0);
                                formulaire.put("etrangers_filles_2eme", 0);
                                formulaire.put("etrangers_garcons_3eme", 0);
                                formulaire.put("etrangers_filles_3eme", 0);

                                formulaire.put("orphelins_garcons_1ere", 0);
                                formulaire.put("orphelins_filles_1ere", 0);
                                formulaire.put("orphelins_garcons_2eme", 0);
                                formulaire.put("orphelins_filles_2eme", 0);
                                formulaire.put("orphelins_garcons_3eme", 0);
                                formulaire.put("orphelins_filles_3eme", 0);

                                formulaire.put("refugies_garcons_1ere", 0);
                                formulaire.put("refugies_filles_1ere", 0);
                                formulaire.put("refugies_garcons_2eme", 0);
                                formulaire.put("refugies_filles_2eme", 0);
                                formulaire.put("refugies_garcons_3eme", 0);
                                formulaire.put("refugies_filles_3eme", 0);

                                formulaire.put("deplaces_externes_garcons_1ere", 0);
                                formulaire.put("deplaces_externes_filles_1ere", 0);
                                formulaire.put("deplaces_externes_garcons_2eme", 0);
                                formulaire.put("deplaces_externes_filles_2eme", 0);
                                formulaire.put("deplaces_externes_garcons_3eme", 0);
                                formulaire.put("deplaces_externes_filles_3eme", 0);

                                formulaire.put("deplaces_internes_garcons_1ere", 0);
                                formulaire.put("deplaces_internes_filles_1ere", 0);
                                formulaire.put("deplaces_internes_garcons_2eme", 0);
                                formulaire.put("deplaces_internes_filles_2eme", 0);
                                formulaire.put("deplaces_internes_garcons_3eme", 0);
                                formulaire.put("deplaces_internes_filles_3eme", 0);

                                formulaire.put("reintegrants_garcons_1ere", 0);
                                formulaire.put("reintegrants_filles_1ere", 0);
                                formulaire.put("reintegrants_garcons_2eme", 0);
                                formulaire.put("reintegrants_filles_2eme", 0);
                                formulaire.put("reintegrants_garcons_3eme", 0);
                                formulaire.put("reintegrants_filles_3eme", 0);

                                formulaire.put("handicaps_garcons_1ere", 0);
                                formulaire.put("handicaps_filles_1ere", 0);
                                formulaire.put("handicaps_garcons_2eme", 0);
                                formulaire.put("handicaps_filles_2eme", 0);
                                formulaire.put("handicaps_garcons_3eme", 0);
                                formulaire.put("handicaps_filles_3eme", 0);

                                // Enseignants
                                formulaire.put("enseignants_d4_hommes_1ere", 0);
                                formulaire.put("enseignants_d4_femmes_1ere", 0);
                                formulaire.put("enseignants_d4_hommes_2eme", 0);
                                formulaire.put("enseignants_d4_femmes_2eme", 0);
                                formulaire.put("enseignants_d4_hommes_3eme", 0);
                                formulaire.put("enseignants_d4_femmes_3eme", 0);

                                formulaire.put("enseignants_em_hommes_1ere", 0);
                                formulaire.put("enseignants_em_femmes_1ere", 0);
                                formulaire.put("enseignants_em_hommes_2eme", 0);
                                formulaire.put("enseignants_em_femmes_2eme", 0);
                                formulaire.put("enseignants_em_hommes_3eme", 0);
                                formulaire.put("enseignants_em_femmes_3eme", 0);

                                formulaire.put("enseignants_d4p_hommes_1ere", 0);
                                formulaire.put("enseignants_d4p_femmes_1ere", 0);
                                formulaire.put("enseignants_d4p_hommes_2eme", 0);
                                formulaire.put("enseignants_d4p_femmes_2eme", 0);
                                formulaire.put("enseignants_d4p_hommes_3eme", 0);
                                formulaire.put("enseignants_d4p_femmes_3eme", 0);

                                formulaire.put("enseignants_p6_hommes_1ere", 0);
                                formulaire.put("enseignants_p6_femmes_1ere", 0);
                                formulaire.put("enseignants_p6_hommes_2eme", 0);
                                formulaire.put("enseignants_p6_femmes_2eme", 0);
                                formulaire.put("enseignants_p6_hommes_3eme", 0);
                                formulaire.put("enseignants_p6_femmes_3eme", 0);

                                formulaire.put("enseignants_d6_hommes_1ere", 0);
                                formulaire.put("enseignants_d6_femmes_1ere", 0);
                                formulaire.put("enseignants_d6_hommes_2eme", 0);
                                formulaire.put("enseignants_d6_femmes_2eme", 0);
                                formulaire.put("enseignants_d6_hommes_3eme", 0);
                                formulaire.put("enseignants_d6_femmes_3eme", 0);

                                formulaire.put("enseignants_autres_hommes_1ere", 0);
                                formulaire.put("enseignants_autres_femmes_1ere", 0);
                                formulaire.put("enseignants_autres_hommes_2eme", 0);
                                formulaire.put("enseignants_autres_femmes_2eme", 0);
                                formulaire.put("enseignants_autres_hommes_3eme", 0);
                                formulaire.put("enseignants_autres_femmes_3eme", 0);

                                // Manuels
                                formulaire.put("manuels_français_1ere", 0);
                                formulaire.put("manuels_français_2eme", 0);
                                formulaire.put("manuels_français_3eme", 0);
                                formulaire.put("manuels_comptage_1ere", 0);
                                formulaire.put("manuels_comptage_2eme", 0);
                                formulaire.put("manuels_comptage_3eme", 0);
                                formulaire.put("manuels_eveil_1ere", 0);
                                formulaire.put("manuels_eveil_2eme", 0);
                                formulaire.put("manuels_eveil_3eme", 0);
                                formulaire.put("manuels_etude_du_milieu_1ere", 0);
                                formulaire.put("manuels_etude_du_milieu_2eme", 0);
                                formulaire.put("manuels_etude_du_milieu_3eme", 0);
                                formulaire.put("manuels_thèmes_transversaux_1ere", 0);
                                formulaire.put("manuels_thèmes_transversaux_2eme", 0);
                                formulaire.put("manuels_thèmes_transversaux_3eme", 0);
                                formulaire.put("manuels_autres_1ere", 0);
                                formulaire.put("manuels_autres_2eme", 0);
                                formulaire.put("manuels_autres_3eme", 0);

                                // Guides
                                formulaire.put("guides_français_1ere", 0);
                                formulaire.put("guides_français_2eme", 0);
                                formulaire.put("guides_français_3eme", 0);
                                formulaire.put("guides_comptage_1ere", 0);
                                formulaire.put("guides_comptage_2eme", 0);
                                formulaire.put("guides_comptage_3eme", 0);
                                formulaire.put("guides_eveil_1ere", 0);
                                formulaire.put("guides_eveil_2eme", 0);
                                formulaire.put("guides_eveil_3eme", 0);
                                formulaire.put("guides_etude_du_milieu_1ere", 0);
                                formulaire.put("guides_etude_du_milieu_2eme", 0);
                                formulaire.put("guides_etude_du_milieu_3eme", 0);
                                formulaire.put("guides_thèmes_transversaux_1ere", 0);
                                formulaire.put("guides_thèmes_transversaux_2eme", 0);
                                formulaire.put("guides_thèmes_transversaux_3eme", 0);
                                formulaire.put("guides_autres_1ere", 0);
                                formulaire.put("guides_autres_2eme", 0);
                                formulaire.put("guides_autres_3eme", 0);

                                // Salles
                                formulaire.put("salle_activites_dur_bon", 0);
                                formulaire.put("salle_activites_dur_mauvais", 0);
                                formulaire.put("salle_activites_semidur_bon", 0);
                                formulaire.put("salle_activites_semidur_mauvais", 0);
                                formulaire.put("salle_activites_terre_bon", 0);
                                formulaire.put("salle_activites_terre_mauvais", 0);
                                formulaire.put("salle_activites_paille_bon", 0);
                                formulaire.put("salle_activites_paille_mauvais", 0);
                                formulaire.put("salle_activites_detruits", 0);

                                formulaire.put("salle_repos_dur_bon", 0);
                                formulaire.put("salle_repos_dur_mauvais", 0);
                                formulaire.put("salle_repos_semidur_bon", 0);
                                formulaire.put("salle_repos_semidur_mauvais", 0);
                                formulaire.put("salle_repos_terre_bon", 0);
                                formulaire.put("salle_repos_terre_mauvais", 0);
                                formulaire.put("salle_repos_paille_bon", 0);
                                formulaire.put("salle_repos_paille_mauvais", 0);

                                formulaire.put("salle_jeux_dur_bon", 0);
                                formulaire.put("salle_jeux_dur_mauvais", 0);
                                formulaire.put("salle_jeux_semidur_bon", 0);
                                formulaire.put("salle_jeux_semidur_mauvais", 0);
                                formulaire.put("salle_jeux_terre_bon", 0);
                                formulaire.put("salle_jeux_terre_mauvais", 0);
                                formulaire.put("salle_jeux_paille_bon", 0);
                                formulaire.put("salle_jeux_paille_mauvais", 0);

                                formulaire.put("salle_attente_dur_bon", 0);
                                formulaire.put("salle_attente_dur_mauvais", 0);
                                formulaire.put("salle_attente_semidur_bon", 0);
                                formulaire.put("salle_attente_semidur_mauvais", 0);
                                formulaire.put("salle_attente_terre_bon", 0);
                                formulaire.put("salle_attente_terre_mauvais", 0);
                                formulaire.put("salle_attente_paille_bon", 0);
                                formulaire.put("salle_attente_paille_mauvais", 0);

                                formulaire.put("bureau_dur_bon", 0);
                                formulaire.put("bureau_dur_mauvais", 0);
                                formulaire.put("bureau_semidur_bon", 0);
                                formulaire.put("bureau_semidur_mauvais", 0);
                                formulaire.put("bureau_terre_bon", 0);
                                formulaire.put("bureau_terre_mauvais", 0);
                                formulaire.put("bureau_paille_bon", 0);
                                formulaire.put("bureau_paille_mauvais", 0);

                                formulaire.put("magasin_dur_bon", 0);
                                formulaire.put("magasin_dur_mauvais", 0);
                                formulaire.put("magasin_semidur_bon", 0);
                                formulaire.put("magasin_semidur_mauvais", 0);
                                formulaire.put("magasin_terre_bon", 0);
                                formulaire.put("magasin_terre_mauvais", 0);
                                formulaire.put("magasin_paille_bon", 0);
                                formulaire.put("magasin_paille_mauvais", 0);

                                // Personnel (liste vide)
                                formulaire.put("personnelList", Collections.emptyList());
                                break;

                        case "st3":
                                // Champs spécifiques à ST3
                                formulaire.put("nom_etablissement", null);
                                formulaire.put("province", null);
                                formulaire.put("ville", null);
                                formulaire.put("territoire_commune", null);
                                formulaire.put("village", null);
                                formulaire.put("province_educationnelle", null);
                                formulaire.put("sous_division", null);
                                formulaire.put("code_adm_ets_auto", null);
                                formulaire.put("annee", null);
                                formulaire.put("latitude", "0");
                                formulaire.put("longitude", "0");
                                formulaire.put("altitude", "0");
                                formulaire.put("centre_regroupement", null);
                                formulaire.put("milieu", null);
                                formulaire.put("regime_gestion", null);
                                formulaire.put("reference_juridique", null);
                                formulaire.put("matricule_secope", null);
                                formulaire.put("etat_etablissement", null);
                                formulaire.put("statut_occupation", null);
                                formulaire.put("programmes_officiels", null);
                                formulaire.put("copa", null);
                                formulaire.put("copa_operationnel", null);
                                formulaire.put("reunions_pv", 0);
                                formulaire.put("nbr_femmes_dans_copa", 0);
                                formulaire.put("coges", null);
                                formulaire.put("coges_operationnel", null);
                                formulaire.put("reunions_rapport", 0);
                                formulaire.put("nmb_femme_dans_coges", 0);
                                formulaire.put("locaux_utilises", null);
                                formulaire.put("nom_second_etablissement", null);
                                formulaire.put("point_eau", null);
                                formulaire.put("type_point_eau", null);
                                formulaire.put("sources_energie", null);
                                formulaire.put("type_sources_energie", null);
                                formulaire.put("latrines", null);
                                formulaire.put("nombre_compartiments", 0);
                                formulaire.put("compartiments_filles", 0);
                                formulaire.put("cour_recreation", null);
                                formulaire.put("terrain_jeux", null);
                                formulaire.put("cloture", null);
                                formulaire.put("nature_cloture", null);
                                formulaire.put("internat", null);
                                formulaire.put("etablissement_pris_en_charge_programme_refugies", null);
                                formulaire.put("projet_etablissement", null);
                                formulaire.put("par_quel_organisme", null);
                                formulaire.put("prevision_budgetaire", null);
                                formulaire.put("plan_action", null);
                                formulaire.put("tableau_bord", null);
                                formulaire.put("revue_performance", null);
                                formulaire.put("educateurs_formes", 0);
                                formulaire.put("educateurs_cotes_positifs", 0);
                                formulaire.put("educateurs_inspectes", 0);
                                formulaire.put("chef_formation", null);
                                formulaire.put("chef_cote_positif", null);
                                formulaire.put("st3_activites_parascolaires", false);
                                formulaire.put("st3_unite_pedagogique", false);
                                formulaire.put("st3_gouvernement_eleves", false);
                                formulaire.put("st3_pv_reunions", 0);
                                formulaire.put("st3_manuel_procedure", false);
                                formulaire.put("st3_plan_communication", false);
                                formulaire.put("st3_participation_rep", false);
                                formulaire.put("st3_reseaux_locaux_directeurs", false);
                                formulaire.put("st3_chef_participe_rld", false);
                                formulaire.put("st3_dispose_arbres", false);
                                formulaire.put("st3_nombre_arbres_plantes", 0);
                                formulaire.put("st3_nombre_enseignant_formes_sur_administration_1_soin", 0);
                                formulaire.put("st3_coins_dechets", false);
                                formulaire.put("st3_femmes_enseignantes_recrutees", 0);
                                formulaire.put("st3_enseignants_formes_genre", 0);
                                formulaire.put("st3_note", null);
                                formulaire.put("intimidation_g", 0);
                                formulaire.put("intimidation_f", 0);
                                formulaire.put("chatiment_g", 0);
                                formulaire.put("chatiment_f", 0);
                                formulaire.put("harcelement_g", 0);
                                formulaire.put("harcelement_f", 0);
                                formulaire.put("discrimination_g", 0);
                                formulaire.put("discrimination_f", 0);
                                formulaire.put("abus_sexuels_g", 0);
                                formulaire.put("abus_sexuels_f", 0);
                                formulaire.put("autres_violences_g", 0);
                                formulaire.put("autres_violences_f", 0);
                                formulaire.put("vih_sida_enseigne", false);
                                formulaire.put("vih_sida_programme", false);
                                formulaire.put("vih_sida_active_parascolaire", false);
                                formulaire.put("vih_sida_discipline", false);
                                formulaire.put("sante_reproductive_enseigne", false);
                                formulaire.put("sante_reproductive_programme", false);
                                formulaire.put("sante_reproductive_discipline", false);
                                formulaire.put("sante_reproductive_parascolaire", false);
                                formulaire.put("sensibilisation_abus_enseigne", false);
                                formulaire.put("sensibilisation_abus_programme", false);
                                formulaire.put("sensibilisation_abus_discipline", false);
                                formulaire.put("sensibilisation_abus_parascolaire", false);
                                formulaire.put("education_environnementale_enseigne", false);
                                formulaire.put("education_environnementale_programme", false);
                                formulaire.put("education_environnementale_discipline", false);
                                formulaire.put("education_environnementale_parascolaire", false);
                                formulaire.put("reglement_securite_physique", false);
                                formulaire.put("reglement_discrimination", false);
                                formulaire.put("reglement_harcelement", false);
                                formulaire.put("cellule_orientation_evf", false);
                                formulaire.put("enseignants_evf_formes", false);
                                formulaire.put("nb_enseignants_evf", 0);
                                formulaire.put("nb_enseignants_forme_h", 0);
                                formulaire.put("nb_enseignants_forme_f", 0);
                                formulaire.put("EffectifEleves7G_Moins12", 0);
                                formulaire.put("EffectifEleves7F_Moins12", 0);
                                formulaire.put("EffectifEleves7G_12", 0);
                                formulaire.put("EffectifEleves7F_12", 0);
                                formulaire.put("EffectifEleves7G_13", 0);
                                formulaire.put("EffectifEleves7F_13", 0);
                                formulaire.put("EffectifEleves7G_14", 0);
                                formulaire.put("EffectifEleves7F_14", 0);
                                formulaire.put("EffectifEleves7G_15", 0);
                                formulaire.put("EffectifEleves7F_15", 0);
                                formulaire.put("EffectifEleves7G_16", 0);
                                formulaire.put("EffectifEleves7F_16", 0);
                                formulaire.put("EffectifEleves7G_17", 0);
                                formulaire.put("EffectifEleves7F_17", 0);
                                formulaire.put("EffectifEleves7G_Plus17", 0);
                                formulaire.put("EffectifEleves7F_Plus17", 0);
                                formulaire.put("EffectifEleves7G_Redoublons", 0);
                                formulaire.put("EffectifEleves7F_Redoublons", 0);
                                formulaire.put("EffectifEleves7G_Autochtone", 0);
                                formulaire.put("EffectifEleves7F_Autochtone", 0);
                                formulaire.put("EffectifEleves7G_Orphelins", 0);
                                formulaire.put("EffectifEleves7F_Orphelins", 0);
                                formulaire.put("EffectifEleves7G_Internat", 0);
                                formulaire.put("EffectifEleves7F_Internat", 0);
                                formulaire.put("EffectifEleves7G_Etrangers", 0);
                                formulaire.put("EffectifEleves7F_Etrangers", 0);
                                formulaire.put("EffectifEleves7G_Refugies", 0);
                                formulaire.put("EffectifEleves7F_Refugies", 0);
                                formulaire.put("EffectifEleves7G_DeplacesInternes", 0);
                                formulaire.put("EffectifEleves7F_DeplacesInternes", 0);
                                formulaire.put("EffectifEleves7G_DeplacesExternes", 0);
                                formulaire.put("EffectifEleves7F_DeplacesExternes", 0);
                                formulaire.put("EffectifEleves7G_ReIntegrant", 0);
                                formulaire.put("EffectifEleves7F_ReIntegrant", 0);
                                formulaire.put("EffectifEleves7G_AvecHandicap", 0);
                                formulaire.put("EffectifEleves7F_AvecHandicap", 0);
                                formulaire.put("EffectifEleves8G_Moins12", 0);
                                formulaire.put("EffectifEleves8F_Moins12", 0);
                                formulaire.put("EffectifEleves8G_12", 0);
                                formulaire.put("EffectifEleves8F_12", 0);
                                formulaire.put("EffectifEleves8G_13", 0);
                                formulaire.put("EffectifEleves8F_13", 0);
                                formulaire.put("EffectifEleves8G_14", 0);
                                formulaire.put("EffectifEleves8F_14", 0);
                                formulaire.put("EffectifEleves8G_15", 0);
                                formulaire.put("EffectifEleves8F_15", 0);
                                formulaire.put("EffectifEleves8G_16", 0);
                                formulaire.put("EffectifEleves8F_16", 0);
                                formulaire.put("EffectifEleves8G_17", 0);
                                formulaire.put("EffectifEleves8F_17", 0);
                                formulaire.put("EffectifEleves8G_Plus17", 0);
                                formulaire.put("EffectifEleves8F_Plus17", 0);
                                formulaire.put("EffectifEleves8G_Redoublons", 0);
                                formulaire.put("EffectifEleves8F_Redoublons", 0);
                                formulaire.put("EffectifEleves8G_Autochtone", 0);
                                formulaire.put("EffectifEleves8F_Autochtone", 0);
                                formulaire.put("EffectifEleves8G_Orphelins", 0);
                                formulaire.put("EffectifEleves8F_Orphelins", 0);
                                formulaire.put("EffectifEleves8G_Internat", 0);
                                formulaire.put("EffectifEleves8F_Internat", 0);
                                formulaire.put("EffectifEleves8G_Etrangers", 0);
                                formulaire.put("EffectifEleves8F_Etrangers", 0);
                                formulaire.put("EffectifEleves8G_Refugies", 0);
                                formulaire.put("EffectifEleves8F_Refugies", 0);
                                formulaire.put("EffectifEleves8G_DeplacesInternes", 0);
                                formulaire.put("EffectifEleves8F_DeplacesInternes", 0);
                                formulaire.put("EffectifEleves8G_DeplacesExternes", 0);
                                formulaire.put("EffectifEleves8F_DeplacesExternes", 0);
                                formulaire.put("EffectifEleves8G_ReIntegrant", 0);
                                formulaire.put("EffectifEleves8F_ReIntegrant", 0);
                                formulaire.put("EffectifEleves8G_AvecHandicap", 0);
                                formulaire.put("EffectifEleves8F_AvecHandicap", 0);
                                formulaire.put("st_3_EnseignementGeneral7NombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral7G", 0);
                                formulaire.put("st_3_EnseignementGeneral7F", 0);
                                formulaire.put("st_3_EnseignementGeneral7G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral7F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral8NombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral8G", 0);
                                formulaire.put("st_3_EnseignementGeneral8F", 0);
                                formulaire.put("st_3_EnseignementGeneral8G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral8F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral1HNombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral1HG", 0);
                                formulaire.put("st_3_EnseignementGeneral1HF", 0);
                                formulaire.put("st_3_EnseignementGeneral1HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral1HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral2HNombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral2HG", 0);
                                formulaire.put("st_3_EnseignementGeneral2HF", 0);
                                formulaire.put("st_3_EnseignementGeneral2HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral2HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral3HNombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral3HG", 0);
                                formulaire.put("st_3_EnseignementGeneral3HF", 0);
                                formulaire.put("st_3_EnseignementGeneral3HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral3HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral4HNombreClass", 0);
                                formulaire.put("st_3_EnseignementGeneral4HG", 0);
                                formulaire.put("st_3_EnseignementGeneral4HF", 0);
                                formulaire.put("st_3_EnseignementGeneral4HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementGeneral4HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal1HNombreClass", 0);
                                formulaire.put("st_3_EnseignementNormal1HG", 0);
                                formulaire.put("st_3_EnseignementNormal1HF", 0);
                                formulaire.put("st_3_EnseignementNormal1HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal1HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal2HNombreClass", 0);
                                formulaire.put("st_3_EnseignementNormal2HG", 0);
                                formulaire.put("st_3_EnseignementNormal2HF", 0);
                                formulaire.put("st_3_EnseignementNormal2HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal2HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal3HNombreClass", 0);
                                formulaire.put("st_3_EnseignementNormal3HG", 0);
                                formulaire.put("st_3_EnseignementNormal3HF", 0);
                                formulaire.put("st_3_EnseignementNormal3HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal3HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal4HNombreClass", 0);
                                formulaire.put("st_3_EnseignementNormal4HG", 0);
                                formulaire.put("st_3_EnseignementNormal4HF", 0);
                                formulaire.put("st_3_EnseignementNormal4HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementNormal4HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique7NombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique7G", 0);
                                formulaire.put("st_3_EnseignementTechnique7F", 0);
                                formulaire.put("st_3_EnseignementTechnique7G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique7F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique8NombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique8G", 0);
                                formulaire.put("st_3_EnseignementTechnique8F", 0);
                                formulaire.put("st_3_EnseignementTechnique8G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique8F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique1HNombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique1HG", 0);
                                formulaire.put("st_3_EnseignementTechnique1HF", 0);
                                formulaire.put("st_3_EnseignementTechnique1HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique1HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique2HNombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique2HG", 0);
                                formulaire.put("st_3_EnseignementTechnique2HF", 0);
                                formulaire.put("st_3_EnseignementTechnique2HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique2HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique3HNombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique3HG", 0);
                                formulaire.put("st_3_EnseignementTechnique3HF", 0);
                                formulaire.put("st_3_EnseignementTechnique3HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique3HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique4HNombreClass", 0);
                                formulaire.put("st_3_EnseignementTechnique4HG", 0);
                                formulaire.put("st_3_EnseignementTechnique4HF", 0);
                                formulaire.put("st_3_EnseignementTechnique4HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementTechnique4HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel7NombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel7G", 0);
                                formulaire.put("st_3_EnseignementProfessionnel7F", 0);
                                formulaire.put("st_3_EnseignementProfessionnel7G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel7F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel8NombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel8G", 0);
                                formulaire.put("st_3_EnseignementProfessionnel8F", 0);
                                formulaire.put("st_3_EnseignementProfessionnel8G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel8F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel1HNombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel1HG", 0);
                                formulaire.put("st_3_EnseignementProfessionnel1HF", 0);
                                formulaire.put("st_3_EnseignementProfessionnel1HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel1HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel2HNombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel2HG", 0);
                                formulaire.put("st_3_EnseignementProfessionnel2HF", 0);
                                formulaire.put("st_3_EnseignementProfessionnel2HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel2HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel3HNombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel3HG", 0);
                                formulaire.put("st_3_EnseignementProfessionnel3HF", 0);
                                formulaire.put("st_3_EnseignementProfessionnel3HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel3HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel4HNombreClass", 0);
                                formulaire.put("st_3_EnseignementProfessionnel4HG", 0);
                                formulaire.put("st_3_EnseignementProfessionnel4HF", 0);
                                formulaire.put("st_3_EnseignementProfessionnel4HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementProfessionnel4HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers7NombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers7G", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers7F", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers7G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers7F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers8NombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers8G", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers8F", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers8G_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers8F_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers1HNombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers1HG", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers1HF", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers1HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers1HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers2HNombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers2HG", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers2HF", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers2HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers2HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers3HNombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers3HG", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers3HF", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers3HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers3HF_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers4HNombreClass", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers4HG", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers4HF", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers4HG_Redoublant", 0);
                                formulaire.put("st_3_EnseignementArtsEtMetiers4HF_Redoublant", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCours_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialisee_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Paille_Feuillage_Mauvais_Etat",
                                                0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Magasin_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWC_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Laboratoire_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Endur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Semi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Terre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Paille_Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Endur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Semi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Terre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_Paille_Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_Autres_dontDetruite_occupees", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseeTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_BureauAdministratifTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LatrineWCTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoireTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresEndur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresSemi-dur_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresTerre_Battu_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresEndur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresSemi-dur_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresTerre_Mauvais_Etat", 0);
                                formulaire.put("st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat", 0);
                                formulaire.put("nom_filiere_tableau4", null);
                                formulaire.put("nom_filiere_tableau13", null);
                                formulaire.put("nom_filiere_tableau6", null);
                                formulaire.put("nom_filiere", null);
                                formulaire.put("equipement", 0);
                                formulaire.put("niveauxEnseignement", Collections.emptyList());
                                formulaire.put("infrastructures", Collections.emptyList());
                                formulaire.put("filiereList", Collections.emptyList());
                                formulaire.put("resultatsList", Collections.emptyList());
                                formulaire.put("equipementsExistantList", Collections.emptyList());
                                Map<String, Integer> inventaireBancs = new HashMap<>();
                                inventaireBancs.put("st_3_Banc1PlaceEnBonEtat", 0);
                                inventaireBancs.put("st_3_Banc1PlaceEnMauvaisEtat", 0);
                                inventaireBancs.put("st_3_Banc2PlaceEnBonEtat", 0);
                                inventaireBancs.put("st_3_Banc2PlaceEnMauvaisEtat", 0);
                                inventaireBancs.put("st_3_Banc3PlaceEnBonEtat", 0);
                                inventaireBancs.put("st_3_Banc3PlaceEnMauvaisEtat", 0);
                                inventaireBancs.put("st_3_Banc4PlaceEnBonEtat", 0);
                                inventaireBancs.put("st_3_Banc4PlaceEnMauvaisEtat", 0);
                                inventaireBancs.put("st_3_BancPlus4PlaceEnBonEtat", 0);
                                inventaireBancs.put("st_3_BancPlus4PlaceEnMauvaisEtat", 0);
                                inventaireBancs.put("totalBonEtat", 0);
                                inventaireBancs.put("totalMauvaisEtat", 0);
                                inventaireBancs.put("totalGeneral", 0);
                                formulaire.put("inventaireBancs", inventaireBancs);
                                // formulaire.put("inventaireBancs", Map.of(
                                // "st_3_Banc1PlaceEnBonEtat", 0,
                                // "st_3_Banc1PlaceEnMauvaisEtat", 0,
                                // "st_3_Banc2PlaceEnBonEtat", 0,
                                // "st_3_Banc2PlaceEnMauvaisEtat", 0,
                                // "st_3_Banc3PlaceEnBonEtat", 0,
                                // "st_3_Banc3PlaceEnMauvaisEtat", 0,
                                // "st_3_Banc4PlaceEnBonEtat", 0,
                                // "st_3_Banc4PlaceEnMauvaisEtat", 0,
                                // "st_3_BancPlus4PlaceEnBonEtat", 0,
                                // "st_3_BancPlus4PlaceEnMauvaisEtat", 0,
                                // "totalBonEtat", 0,
                                // "totalMauvaisEtat", 0,
                                // "totalGeneral", 0));
                                formulaire.put("equipementsList", Collections.emptyList());
                                formulaire.put("personnelList", Collections.emptyList());
                                formulaire.put("st_3_NombreEnseigantSecondaireH_MoinsD6", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_MoinsD6", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_P6", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_P6", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_A1", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_A1", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_G3", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_G3", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_L2", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_L2", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_L2A", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_L2A", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_LA", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_LA", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_IR", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_IR", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_DR", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_DR", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireH_Autres", 0);
                                formulaire.put("st_3_NombreEnseigantSecondaireF_Autres", 0);
                                formulaire.put("st_3_NombreEnseignantARetraite", 0);
                                formulaire.put("st_3_NombreEnseignantNonPaye", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_MoinsD6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_MoinsD6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_P6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_P6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_D6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_D6", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_A1", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_A1", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_G3", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_G3", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_L2", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_L2", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_L2A", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_L2A", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_LA", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_LA", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_IR", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_IR", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_DR", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_DR", 0);
                                formulaire.put("st_3_NombrePrefetEtudesH_Autres", 0);
                                formulaire.put("st_3_NombrePrefetEtudesF_Autres", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_MoinsD6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_MoinsD6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_P6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_P6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_D6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_D6", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_A1", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_A1", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_G3", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_G3", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_L2", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_L2", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_L2A", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_L2A", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_LA", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_LA", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_IR", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_IR", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_DR", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_DR", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesH_Autres", 0);
                                formulaire.put("st_3_NombreDirecteurEtudesF_Autres", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_MoinsD6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_MoinsD6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_P6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_P6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_D6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_D6", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_A1", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_A1", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_G3", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_G3", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_L2", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_L2", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_L2A", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_L2A", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_LA", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_LA", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_IR", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_IR", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_DR", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_DR", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineH_Autres", 0);
                                formulaire.put("st_3_NombreDirecteurDisciplineF_Autres", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_MoinsD6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_MoinsD6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_P6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_P6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_D6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_D6", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_A1", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_A1", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_G3", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_G3", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_L2", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_L2", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_L2A", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_L2A", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_LA", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_LA", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_IR", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_IR", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_DR", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_DR", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueH_Autres", 0);
                                formulaire.put("st_3_NombreConseillerPedagogiqueF_Autres", 0);
                                formulaire.put("st_3_NombreSurveillantH_MoinsD6", 0);
                                formulaire.put("st_3_NombreSurveillantF_MoinsD6", 0);
                                formulaire.put("st_3_NombreSurveillantH_P6", 0);
                                formulaire.put("st_3_NombreSurveillantF_P6", 0);
                                formulaire.put("st_3_NombreSurveillantH_D6", 0);
                                formulaire.put("st_3_NombreSurveillantF_D6", 0);
                                formulaire.put("st_3_NombreSurveillantH_A1", 0);
                                formulaire.put("st_3_NombreSurveillantF_A1", 0);
                                formulaire.put("st_3_NombreSurveillantH_G3", 0);
                                formulaire.put("st_3_NombreSurveillantF_G3", 0);
                                formulaire.put("st_3_NombreSurveillantH_L2", 0);
                                formulaire.put("st_3_NombreSurveillantF_L2", 0);
                                formulaire.put("st_3_NombreSurveillantH_L2A", 0);
                                formulaire.put("st_3_NombreSurveillantF_L2A", 0);
                                formulaire.put("st_3_NombreSurveillantH_LA", 0);
                                formulaire.put("st_3_NombreSurveillantF_LA", 0);
                                formulaire.put("st_3_NombreSurveillantH_IR", 0);
                                formulaire.put("st_3_NombreSurveillantF_IR", 0);
                                formulaire.put("st_3_NombreSurveillantH_DR", 0);
                                formulaire.put("st_3_NombreSurveillantF_DR", 0);
                                formulaire.put("st_3_NombreSurveillantH_Autres", 0);
                                formulaire.put("st_3_NombreSurveillantF_Autres", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_MoinsD6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_MoinsD6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_P6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_P6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_D6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_D6", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_A1", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_A1", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_G3", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_G3", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_L2", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_L2", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_L2A", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_L2A", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_LA", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_LA", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_IR", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_IR", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_DR", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_DR", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresH_Autres", 0);
                                formulaire.put("st_3_NombreOuvriersEtAutresF_Autres", 0);
                                formulaire.put("st_3_manuel_francais_7eme_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_7eme_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_7eme_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_7eme_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_7eme_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_7eme_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_7eme_annee", 0);
                                formulaire.put("st_3_manuel_Autre_7eme_annee", 0);
                                formulaire.put("st_3_manuel_francais_8eme_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_8eme_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_8eme_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_8eme_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_8eme_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_8eme_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_8eme_annee", 0);
                                formulaire.put("st_3_manuel_Autre_8eme_annee", 0);
                                formulaire.put("st_3_manuel_francais_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Autre_1eme_H_annee", 0);
                                formulaire.put("st_3_manuel_francais_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Autre_2eme_H_annee", 0);
                                formulaire.put("st_3_manuel_francais_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Autre_3eme_H_annee", 0);
                                formulaire.put("st_3_manuel_francais_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Mathematique_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Sciences_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_ThemesTransversaux_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourFieliere_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_PourLapaix_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_EducationCiviqueMorale_4eme_H_annee", 0);
                                formulaire.put("st_3_manuel_Autre_4eme_H_annee", 0);
                                formulaire.put("programmesList", Collections.emptyList());
                                formulaire.put("resultatsJuryNational", Collections.emptyList());
                                formulaire.put("tempsFormationList", Collections.emptyList());
                                formulaire.put("elevesSortantsList", Collections.emptyList());
                                break;

                        default:
                                throw new IllegalArgumentException("Type de formulaire inconnu : " + type);
                }

                return formulaire;
        }

        private Object buildFullResponse(FormSt form) {
                // Initialisation explicite de TOUTES les collections avant la sérialisation
                if (form != null) {
                        // Initialisation des collections communes
                        Hibernate.initialize(form.getInformationsGenerale());
                        Hibernate.initialize(form.getReferenceJuridique());
                        Hibernate.initialize(form.getLocalisationAdministrative());
                        Hibernate.initialize(form.getLocalisationScolaire());
                        Hibernate.initialize(form.getReglementVigueur());
                        Hibernate.initialize(form.getSanteSexuelle());
                        Hibernate.initialize(form.getVihSida());
                        Hibernate.initialize(form.getViolences());
                        Hibernate.initialize(form.getStatistiquesEnseignants());
                        Hibernate.initialize(form.getEducationEnvironnementale());
                        Hibernate.initialize(form.getSensibilisationAbus());
                        Hibernate.initialize(form.getInfoPersonnel());
                        Hibernate.initialize(form.getCelluleOrientation());
                        Hibernate.initialize(form.getPersonnel());

                        String type = form.getType().toLowerCase();
                        switch (type) {
                                case "st1":
                                        Hibernate.initialize(form.getEnseignantST1());
                                        Hibernate.initialize(form.getInfrastructureST1());
                                        Hibernate.initialize(form.getEffectifsParAgeST1());
                                        Hibernate.initialize(form.getGroupesSpecifiquesST1());
                                        Hibernate.initialize(form.getLocauxST1());
                                        Hibernate.initialize(form.getManuelsEnfantsST1());
                                        Hibernate.initialize(form.getPersonnelAdministratifST1());
                                        Hibernate.initialize(form.getGuidesEducateursST1());

                                        FullFormResponseST1 dtoST1 = new FullFormResponseST1();
                                        fillCommonFields(dtoST1, form);
                                        dtoST1.setEnseignantST1(form.getEnseignantST1());
                                        dtoST1.setInfrastructureST1(form.getInfrastructureST1());
                                        dtoST1.setEffectifsParAgeST1(form.getEffectifsParAgeST1());
                                        dtoST1.setGroupesSpecifiquesST1(form.getGroupesSpecifiquesST1());
                                        dtoST1.setLocauxST1(form.getLocauxST1());
                                        dtoST1.setManuelsEnfantsST1(form.getManuelsEnfantsST1());
                                        dtoST1.setPersonnelAdministratifST1(form.getPersonnelAdministratifST1());
                                        dtoST1.setGuidesEducateursST1(form.getGuidesEducateursST1());
                                        return dtoST1;

                                case "st2":
                                        Hibernate.initialize(form.getClassesAutoriseesEtOrganiseesST2());
                                        Hibernate.initialize(form.getManuelsDisponiblesST2());
                                        Hibernate.initialize(form.getGuidesPedagogiquesDisponiblesST2());
                                        Hibernate.initialize(form.getPersonnelAdministratifEtOuvrierST2());
                                        Hibernate.initialize(form.getEtatDesLocauxST2());
                                        Hibernate.initialize(form.getEtatDesLocauxSpecifiquesST2());
                                        Hibernate.initialize(form.getEquipementsAteliersOuLaboratoiresST2());
                                        Hibernate.initialize(form.getEnvironnementEtDeveloppementST2());
                                        Hibernate.initialize(form.getResultatsENAFEPSanteST2());
                                        Hibernate.initialize(form.getRepartitionReleveST2());
                                        Hibernate.initialize(form.getRepartitionAffectationNiveauST2());
                                        Hibernate.initialize(form.getRepartitionEnseignantsEligiblesST2());
                                        Hibernate.initialize(form.getEffectifsPreprimaireST2());
                                        Hibernate.initialize(form.getEffectifsPremiereST2());
                                        Hibernate.initialize(form.getEffectifsDeuxiemeST2());
                                        Hibernate.initialize(form.getEffectifsTroisiemeST2());
                                        Hibernate.initialize(form.getEffectifsQuatriemeST2());
                                        Hibernate.initialize(form.getEffectifsCinquiemeST2());
                                        Hibernate.initialize(form.getEffectifsSixiemeST2());
                                        Hibernate.initialize(form.getEquipementsAteliersOuLaboratoiresST2());

                                        FullFormResponseST2 dtoST2 = new FullFormResponseST2();
                                        fillCommonFields(dtoST2, form);
                                        dtoST2.setClassesAutoriseesEtOrganiseesST2(
                                                        form.getClassesAutoriseesEtOrganiseesST2());
                                        dtoST2.setManuelsDisponiblesST2(form.getManuelsDisponiblesST2());
                                        dtoST2.setGuidesPedagogiquesDisponiblesST2(
                                                        form.getGuidesPedagogiquesDisponiblesST2());
                                        dtoST2.setPersonnelAdministratifEtOuvrierST2(
                                                        form.getPersonnelAdministratifEtOuvrierST2());
                                        dtoST2.setEtatDesLocauxST2(form.getEtatDesLocauxST2());
                                        dtoST2.setEtatDesLocauxSpecifiquesST2(form.getEtatDesLocauxSpecifiquesST2());
                                        dtoST2.setEquipementsAteliersOuLaboratoiresST2(
                                                        form.getEquipementsAteliersOuLaboratoiresST2());
                                        dtoST2.setEnvironnementEtDeveloppementST2(
                                                        form.getEnvironnementEtDeveloppementST2());
                                        dtoST2.setResultatsENAFEPSanteST2(form.getResultatsENAFEPSanteST2());
                                        dtoST2.setRepartitionReleveST2(form.getRepartitionReleveST2());
                                        dtoST2.setRepartitionAffectationNiveauST2(
                                                        form.getRepartitionAffectationNiveauST2());
                                        dtoST2.setRepartitionEnseignantsEligiblesST2(
                                                        form.getRepartitionEnseignantsEligiblesST2());
                                        dtoST2.setEffectifsPreprimaireST2(form.getEffectifsPreprimaireST2());
                                        dtoST2.setEffectifsPremiereST2(form.getEffectifsPremiereST2());
                                        dtoST2.setEffectifsDeuxiemeST2(form.getEffectifsDeuxiemeST2());
                                        dtoST2.setEffectifsTroisiemeST2(form.getEffectifsTroisiemeST2());
                                        dtoST2.setEffectifsQuatriemeST2(form.getEffectifsQuatriemeST2());
                                        dtoST2.setEffectifsCinquiemeST2(form.getEffectifsCinquiemeST2());
                                        dtoST2.setEffectifsSixiemeST2(form.getEffectifsSixiemeST2());
                                        return dtoST2;

                                case "st3":
                                        Hibernate.initialize(form.getDisponibiliteProgrammeNationalST3());
                                        Hibernate.initialize(form.getDocumentationST3());
                                        Hibernate.initialize(form.getDualInputSectionST3());
                                        Hibernate.initialize(form.getElevesST3());
                                        Hibernate.initialize(form.getEnregistrementEquipementsST3());
                                        Hibernate.initialize(form.getEquipementsExistantsST3());
                                        Hibernate.initialize(form.getFormationST3());
                                        Hibernate.initialize(form.getInfrastructureActivitesST3());
                                        Hibernate.initialize(form.getManuelDisponibleNiveauST3());
                                        Hibernate.initialize(form.getNombreLocauxCaracteristiqueEtatMurST3());
                                        Hibernate.initialize(form
                                                        .getNombreLocauxCaracteristiqueEtatNatureToilletteST3());
                                        Hibernate.initialize(form.getNoteSectionST3());
                                        Hibernate.initialize(form.getPersonnelEnseignantSexeQualificationST3());
                                        Hibernate.initialize(form.getRepartitionTempsFormationST3());
                                        Hibernate.initialize(form.getReseauxEnvironnementST3());
                                        Hibernate.initialize(form.getResultatsExamenEtatST3());
                                        Hibernate.initialize(form.getResultatsJuryNationalST3());
                                        Hibernate.initialize(form
                                                        .getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3());
                                        Hibernate.initialize(form.getPersonnelAdministratifFonctionSexeST3());

                                        FullFormResponseST3 dtoST3 = new FullFormResponseST3();
                                        fillCommonFields(dtoST3, form);
                                        dtoST3.setDisponibiliteProgrammeNationalST3(
                                                        form.getDisponibiliteProgrammeNationalST3());
                                        dtoST3.setDocumentationST3(form.getDocumentationST3());
                                        dtoST3.setDualInputSectionST3(form.getDualInputSectionST3());
                                        dtoST3.setElevesST3(form.getElevesST3());
                                                dtoST3.setEnregistrementEquipementsST3(
                                                                form.getEnregistrementEquipementsST3());
                                                dtoST3.setEquipementsExistantsST3(form.getEquipementsExistantsST3());
                                                dtoST3.setFormationST3(form.getFormationST3());
                                                dtoST3.setInfrastructureActivitesST3(
                                                                form.getInfrastructureActivitesST3());
                                                dtoST3.setManuelDisponibleNiveauST3(
                                                                form.getManuelDisponibleNiveauST3());
                                                dtoST3.setNombreLocauxCaracteristiqueEtatMurST3(
                                                                form.getNombreLocauxCaracteristiqueEtatMurST3());
                                                dtoST3.setNombreLocauxCaracteristiqueEtatNatureToilletteST3(
                                                                form.getNombreLocauxCaracteristiqueEtatNatureToilletteST3());
                                                dtoST3.setNoteSectionST3(form.getNoteSectionST3());
                                                dtoST3.setPersonnelEnseignantSexeQualificationST3(
                                                                form.getPersonnelEnseignantSexeQualificationST3());
                                                dtoST3.setRepartitionTempsFormationST3(
                                                                form.getRepartitionTempsFormationST3());
                                                dtoST3.setReseauxEnvironnementST3(form.getReseauxEnvironnementST3());
                                                dtoST3.setResultatsExamenEtatST3(form.getResultatsExamenEtatST3());
                                                dtoST3.setResultatsJuryNationalST3(form.getResultatsJuryNationalST3());
                                                dtoST3.setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(
                                                                form.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3());
                                                dtoST3.setPersonnelAdministratifFonctionSexeST3(
                                                                form.getPersonnelAdministratifFonctionSexeST3());
                                                return dtoST3;

                                        default:
                                                throw new IllegalArgumentException(
                                                                "Type de formulaire inconnu : " + type);
                                }
                        }
                        return null;
}

/**
 * Remplit les champs communs pour tous les types de DTO.
 */
        private void fillCommonFields(FullFormResponse dto, FormSt form) {
                // dto.setForm(form);
                dto.setInformationsGenerales(form.getInformationsGenerale());
                dto.setReferenceJuridique(form.getReferenceJuridique());
                dto.setLocalisationAdministrative(form.getLocalisationAdministrative());
                dto.setLocalisationScolaire(form.getLocalisationScolaire());
                dto.setReglementVigueur(form.getReglementVigueur());
                dto.setSanteSexuelle(form.getSanteSexuelle());
                dto.setVihSida(form.getVihSida());
                dto.setViolences(form.getViolences());
                dto.setStatistiquesEnseignants(form.getStatistiquesEnseignants());
                dto.setEducationEnvironnementale(form.getEducationEnvironnementale());
                dto.setSensibilisationAbus(form.getSensibilisationAbus());
                dto.setInfoPersonnel(form.getInfoPersonnel());
                dto.setCelluleOrientation(form.getCelluleOrientation());
                dto.setPersonnel(form.getPersonnel());
        }


        private Map<String, Object> buildEmptyST1Payload(
                        long etablissement_id,
                        long idannee,
                        Long provinceId,
                        Long provedId,
                        Long sousProvedId) {
                Map<String, Object> payload = new HashMap<>();
                payload.put("type", "st1");
                payload.put("etablissement_id", etablissement_id);
                payload.put("idannee", idannee);
                payload.put("nomEtab", null);
                payload.put("provinceId", provinceId);
                payload.put("provedId", provedId);
                payload.put("sousProvedId", sousProvedId);
                payload.put("date", LocalDate.now().toString());

                Map<String, Object> formulaire = new HashMap<>();

                // Champs de base
                formulaire.put("province", null);
                formulaire.put("proved", null);
                formulaire.put("sousProved", null);
                formulaire.put("centreRegroupement", null);
                formulaire.put("nom_etablissement", null);
                formulaire.put("nomChefEtablissement", null);
                formulaire.put("adresse_etablissement", null);
                formulaire.put("telephone_etablissement", null);
                formulaire.put("email", null);
                formulaire.put("validation", false);
                formulaire.put("created_at", null);
                formulaire.put("nom_chef_etablissement", null);
                formulaire.put("ville", null);
                formulaire.put("territoire_commune", null);
                formulaire.put("village", null);
                formulaire.put("province_educationnelle", null);
                formulaire.put("sous_division", null);
                formulaire.put("code_adm_ets_auto", null);
                formulaire.put("annee", null);
                formulaire.put("latitude", null);
                formulaire.put("longitude", null);
                formulaire.put("altitude", null);
                formulaire.put("centre_regroupement", null);
                formulaire.put("milieu", null);
                formulaire.put("regime_gestion", null);
                formulaire.put("reference_juridique", null);
                formulaire.put("matricule_secope", null);
                formulaire.put("etat_etablissement", null);
                formulaire.put("statut_occupation", null);
                formulaire.put("programmes_officiels", null);
                formulaire.put("copa", null);
                formulaire.put("copa_operationnel", null);
                formulaire.put("reunions_pv", 0);
                formulaire.put("nbr_femmes_dans_copa", 0);
                formulaire.put("coges", null);
                formulaire.put("coges_operationnel", null);
                formulaire.put("reunions_rapport", 0);
                formulaire.put("nmb_femme_dans_coges", 0);
                formulaire.put("locaux_utilises", null);
                formulaire.put("nom_second_etablissement", null);
                formulaire.put("point_eau", null);
                formulaire.put("type_point_eau", null);
                formulaire.put("sources_energie", null);
                formulaire.put("type_sources_energie", null);
                formulaire.put("latrines", null);
                formulaire.put("nombre_compartiments", 0);
                formulaire.put("compartiments_filles", 0);
                formulaire.put("cour_recreation", null);
                formulaire.put("terrain_jeux", null);
                formulaire.put("cloture", null);
                formulaire.put("nature_cloture", null);
                formulaire.put("internat", null);
                formulaire.put("etablissement_pris_en_charge_programme_refugies", null);
                formulaire.put("par_quel_organisme", null);
                formulaire.put("projet_etablissement", null);
                formulaire.put("prevision_budgetaire", null);
                formulaire.put("plan_action", null);
                formulaire.put("tableau_bord", null);
                formulaire.put("revue_performance", null);
                formulaire.put("educateurs_formes", 0);
                formulaire.put("educateurs_cotes_positifs", 0);
                formulaire.put("educateurs_inspectes", 0);
                formulaire.put("chef_formation", null);
                formulaire.put("chef_cote_positif", null);

                // Violences
                formulaire.put("intimidation_g", 0);
                formulaire.put("intimidation_f", 0);
                formulaire.put("chatiment_g", 0);
                formulaire.put("chatiment_f", 0);
                formulaire.put("harcelement_g", 0);
                formulaire.put("harcelement_f", 0);
                formulaire.put("discrimination_g", 0);
                formulaire.put("discrimination_f", 0);
                formulaire.put("abus_sexuels_g", 0);
                formulaire.put("abus_sexuels_f", 0);
                formulaire.put("autres_violences_g", 0);
                formulaire.put("autres_violences_f", 0);
                formulaire.put("nb_reunion_visite_inspection_annee_passee", 0);

                // Booléens
                formulaire.put("vih_sida_enseigne", false);
                formulaire.put("vih_sida_programme", false);
                formulaire.put("vih_sida_discipline", false);
                formulaire.put("vih_sida_active_parascolaire", false);
                formulaire.put("sante_reproductive_enseigne", false);
                formulaire.put("sante_reproductive_programme", false);
                formulaire.put("sante_reproductive_discipline", false);
                formulaire.put("sante_reproductive_parascolaire", false);
                formulaire.put("sensibilisation_abus_enseigne", false);
                formulaire.put("sensibilisation_abus_programme", false);
                formulaire.put("sensibilisation_abus_discipline", false);
                formulaire.put("sensibilisation_abus_parascolaire", false);
                formulaire.put("education_environnementale_enseigne", false);
                formulaire.put("education_environnementale_programme", false);
                formulaire.put("education_environnementale_discipline", false);
                formulaire.put("education_environnementale_parascolaire", false);
                formulaire.put("reglement_securite_physique", false);
                formulaire.put("reglement_discrimination", false);
                formulaire.put("reglement_harcelement", false);
                formulaire.put("cellule_orientation_evf1", false);
                formulaire.put("enseignants_evf_formes", false);

                // Numériques
                formulaire.put("nb_enseignants_evf", 0);
                formulaire.put("nb_enseignants_forme_h", 0);
                formulaire.put("nb_enseignants_forme_f", 0);
                formulaire.put("nb_enseignants_evf_dispense_h", 0);
                formulaire.put("nb_enseignants_evf_dispense_f", 0);
                formulaire.put("personnel_eligible_retraite", 0);

                // Directeurs et personnel administratif
                formulaire.put("-d4_directeur_h", 0);
                formulaire.put("-d4_directeur_adjoint_h", 0);
                formulaire.put("-d4_directeur_f", 0);
                formulaire.put("-d4_directeur_adjoint_f", 0);
                formulaire.put("-d4_surveillant_h", 0);
                formulaire.put("-d4_surveillant_f", 0);
                formulaire.put("-d4_ouvrier_h", 0);
                formulaire.put("-d4_ouvrier_f", 0);

                formulaire.put("em_directeur_h", 0);
                formulaire.put("em_directeur_f", 0);
                formulaire.put("em_directeur_adjoint_h", 0);
                formulaire.put("em_directeur_adjoint_f", 0);
                formulaire.put("em_surveillant_h", 0);
                formulaire.put("em_surveillant_f", 0);
                formulaire.put("em_ouvrier_h", 0);
                formulaire.put("em_ouvrier_f", 0);

                formulaire.put("d4_directeur_h", 0);
                formulaire.put("d4_directeur_f", 0);
                formulaire.put("d4_directeur_adjoint_h", 0);
                formulaire.put("d4_directeur_adjoint_f", 0);
                formulaire.put("d4_surveillant_h", 0);
                formulaire.put("d4_surveillant_f", 0);
                formulaire.put("d4_ouvrier_h", 0);
                formulaire.put("d4_ouvrier_f", 0);

                formulaire.put("p6_directeur_h", 0);
                formulaire.put("p6_directeur_f", 0);
                formulaire.put("p6_directeur_adjoint_h", 0);
                formulaire.put("p6_directeur_adjoint_f", 0);
                formulaire.put("p6_surveillant_h", 0);
                formulaire.put("p6_surveillant_f", 0);
                formulaire.put("p6_ouvrier_h", 0);
                formulaire.put("p6_ouvrier_f", 0);

                formulaire.put("d6_directeur_h", 0);
                formulaire.put("d6_directeur_f", 0);
                formulaire.put("d6_directeur_adjoint_h", 0);
                formulaire.put("d6_directeur_adjoint_f", 0);
                formulaire.put("d6_surveillant_h", 0);
                formulaire.put("d6_surveillant_f", 0);
                formulaire.put("d6_ouvrier_h", 0);
                formulaire.put("d6_ouvrier_f", 0);

                formulaire.put("autres_directeur_h", 0);
                formulaire.put("autres_directeur_f", 0);
                formulaire.put("autres_directeur_adjoint_h", 0);
                formulaire.put("autres_directeur_adjoint_f", 0);
                formulaire.put("autres_surveillant_h", 0);
                formulaire.put("autres_surveillant_f", 0);
                formulaire.put("autres_ouvrier_h", 0);
                formulaire.put("autres_ouvrier_f", 0);

                // Salles autorisées et organisées
                formulaire.put("nb_salles_autorisees_1ere", 0);
                formulaire.put("nb_salles_autorisees_2eme", 0);
                formulaire.put("nb_salles_autorisees_3eme", 0);
                formulaire.put("nb_salles_organisees_1ere", 0);
                formulaire.put("nb_salles_organisees_2eme", 0);
                formulaire.put("nb_salles_organisees_3eme", 0);

                // Effectifs par âge et niveau
                formulaire.put("effectif_garcons_-3ans_1ere", 0);
                formulaire.put("effectif_filles_-3ans_1ere", 0);
                formulaire.put("effectif_garcons_3ans_1ere", 0);
                formulaire.put("effectif_filles_3ans_1ere", 0);
                formulaire.put("effectif_garcons_4ans_1ere", 0);
                formulaire.put("effectif_filles_4ans_1ere", 0);
                formulaire.put("effectif_garcons_5ans_1ere", 0);
                formulaire.put("effectif_filles_5ans_1ere", 0);
                formulaire.put("effectif_garcons_+ 5ans_1ere", 0);
                formulaire.put("effectif_filles_+ 5ans_1ere", 0);

                formulaire.put("effectif_garcons_-3ans_2eme", 0);
                formulaire.put("effectif_filles_-3ans_2eme", 0);
                formulaire.put("effectif_garcons_3ans_2eme", 0);
                formulaire.put("effectif_filles_3ans_2eme", 0);
                formulaire.put("effectif_garcons_4ans_2eme", 0);
                formulaire.put("effectif_filles_4ans_2eme", 0);
                formulaire.put("effectif_garcons_5ans_2eme", 0);
                formulaire.put("effectif_filles_5ans_2eme", 0);
                formulaire.put("effectif_garcons_+ 5ans_2eme", 0);
                formulaire.put("effectif_filles_+ 5ans_2eme", 0);

                formulaire.put("effectif_garcons_-3ans_3eme", 0);
                formulaire.put("effectif_filles_-3ans_3eme", 0);
                formulaire.put("effectif_garcons_3ans_3eme", 0);
                formulaire.put("effectif_filles_3ans_3eme", 0);
                formulaire.put("effectif_garcons_4ans_3eme", 0);
                formulaire.put("effectif_filles_4ans_3eme", 0);
                formulaire.put("effectif_garcons_5ans_3eme", 0);
                formulaire.put("effectif_filles_5ans_3eme", 0);
                formulaire.put("effectif_garcons_+ 5ans_3eme", 0);
                formulaire.put("effectif_filles_+ 5ans_3eme", 0);

                // Groupes spécifiques
                formulaire.put("autochtones_garcons_1ere", 0);
                formulaire.put("autochtones_filles_1ere", 0);
                formulaire.put("autochtones_garcons_2eme", 0);
                formulaire.put("autochtones_filles_2eme", 0);
                formulaire.put("autochtones_garcons_3eme", 0);
                formulaire.put("autochtones_filles_3eme", 0);

                formulaire.put("etrangers_garcons_1ere", 0);
                formulaire.put("etrangers_filles_1ere", 0);
                formulaire.put("etrangers_garcons_2eme", 0);
                formulaire.put("etrangers_filles_2eme", 0);
                formulaire.put("etrangers_garcons_3eme", 0);
                formulaire.put("etrangers_filles_3eme", 0);

                formulaire.put("orphelins_garcons_1ere", 0);
                formulaire.put("orphelins_filles_1ere", 0);
                formulaire.put("orphelins_garcons_2eme", 0);
                formulaire.put("orphelins_filles_2eme", 0);
                formulaire.put("orphelins_garcons_3eme", 0);
                formulaire.put("orphelins_filles_3eme", 0);

                formulaire.put("refugies_garcons_1ere", 0);
                formulaire.put("refugies_filles_1ere", 0);
                formulaire.put("refugies_garcons_2eme", 0);
                formulaire.put("refugies_filles_2eme", 0);
                formulaire.put("refugies_garcons_3eme", 0);
                formulaire.put("refugies_filles_3eme", 0);

                formulaire.put("deplaces_externes_garcons_1ere", 0);
                formulaire.put("deplaces_externes_filles_1ere", 0);
                formulaire.put("deplaces_externes_garcons_2eme", 0);
                formulaire.put("deplaces_externes_filles_2eme", 0);
                formulaire.put("deplaces_externes_garcons_3eme", 0);
                formulaire.put("deplaces_externes_filles_3eme", 0);

                formulaire.put("deplaces_internes_garcons_1ere", 0);
                formulaire.put("deplaces_internes_filles_1ere", 0);
                formulaire.put("deplaces_internes_garcons_2eme", 0);
                formulaire.put("deplaces_internes_filles_2eme", 0);
                formulaire.put("deplaces_internes_garcons_3eme", 0);
                formulaire.put("deplaces_internes_filles_3eme", 0);

                formulaire.put("reintegrants_garcons_1ere", 0);
                formulaire.put("reintegrants_filles_1ere", 0);
                formulaire.put("reintegrants_garcons_2eme", 0);
                formulaire.put("reintegrants_filles_2eme", 0);
                formulaire.put("reintegrants_garcons_3eme", 0);
                formulaire.put("reintegrants_filles_3eme", 0);

                formulaire.put("handicaps_garcons_1ere", 0);
                formulaire.put("handicaps_filles_1ere", 0);
                formulaire.put("handicaps_garcons_2eme", 0);
                formulaire.put("handicaps_filles_2eme", 0);
                formulaire.put("handicaps_garcons_3eme", 0);
                formulaire.put("handicaps_filles_3eme", 0);

                // Enseignants
                formulaire.put("enseignants_d4_hommes_1ere", 0);
                formulaire.put("enseignants_d4_femmes_1ere", 0);
                formulaire.put("enseignants_d4_hommes_2eme", 0);
                formulaire.put("enseignants_d4_femmes_2eme", 0);
                formulaire.put("enseignants_d4_hommes_3eme", 0);
                formulaire.put("enseignants_d4_femmes_3eme", 0);

                formulaire.put("enseignants_em_hommes_1ere", 0);
                formulaire.put("enseignants_em_femmes_1ere", 0);
                formulaire.put("enseignants_em_hommes_2eme", 0);
                formulaire.put("enseignants_em_femmes_2eme", 0);
                formulaire.put("enseignants_em_hommes_3eme", 0);
                formulaire.put("enseignants_em_femmes_3eme", 0);

                formulaire.put("enseignants_d4p_hommes_1ere", 0);
                formulaire.put("enseignants_d4p_femmes_1ere", 0);
                formulaire.put("enseignants_d4p_hommes_2eme", 0);
                formulaire.put("enseignants_d4p_femmes_2eme", 0);
                formulaire.put("enseignants_d4p_hommes_3eme", 0);
                formulaire.put("enseignants_d4p_femmes_3eme", 0);

                formulaire.put("enseignants_p6_hommes_1ere", 0);
                formulaire.put("enseignants_p6_femmes_1ere", 0);
                formulaire.put("enseignants_p6_hommes_2eme", 0);
                formulaire.put("enseignants_p6_femmes_2eme", 0);
                formulaire.put("enseignants_p6_hommes_3eme", 0);
                formulaire.put("enseignants_p6_femmes_3eme", 0);

                formulaire.put("enseignants_d6_hommes_1ere", 0);
                formulaire.put("enseignants_d6_femmes_1ere", 0);
                formulaire.put("enseignants_d6_hommes_2eme", 0);
                formulaire.put("enseignants_d6_femmes_2eme", 0);
                formulaire.put("enseignants_d6_hommes_3eme", 0);
                formulaire.put("enseignants_d6_femmes_3eme", 0);

                formulaire.put("enseignants_autres_hommes_1ere", 0);
                formulaire.put("enseignants_autres_femmes_1ere", 0);
                formulaire.put("enseignants_autres_hommes_2eme", 0);
                formulaire.put("enseignants_autres_femmes_2eme", 0);
                formulaire.put("enseignants_autres_hommes_3eme", 0);
                formulaire.put("enseignants_autres_femmes_3eme", 0);

                // Manuels
                formulaire.put("manuels_français_1ere", 0);
                formulaire.put("manuels_français_2eme", 0);
                formulaire.put("manuels_français_3eme", 0);
                formulaire.put("manuels_comptage_1ere", 0);
                formulaire.put("manuels_comptage_2eme", 0);
                formulaire.put("manuels_comptage_3eme", 0);
                formulaire.put("manuels_eveil_1ere", 0);
                formulaire.put("manuels_eveil_2eme", 0);
                formulaire.put("manuels_eveil_3eme", 0);
                formulaire.put("manuels_etude_du_milieu_1ere", 0);
                formulaire.put("manuels_etude_du_milieu_2eme", 0);
                formulaire.put("manuels_etude_du_milieu_3eme", 0);
                formulaire.put("manuels_thèmes_transversaux_1ere", 0);
                formulaire.put("manuels_thèmes_transversaux_2eme", 0);
                formulaire.put("manuels_thèmes_transversaux_3eme", 0);
                formulaire.put("manuels_autres_1ere", 0);
                formulaire.put("manuels_autres_2eme", 0);
                formulaire.put("manuels_autres_3eme", 0);

                // Guides
                formulaire.put("guides_français_1ere", 0);
                formulaire.put("guides_français_2eme", 0);
                formulaire.put("guides_français_3eme", 0);
                formulaire.put("guides_comptage_1ere", 0);
                formulaire.put("guides_comptage_2eme", 0);
                formulaire.put("guides_comptage_3eme", 0);
                formulaire.put("guides_eveil_1ere", 0);
                formulaire.put("guides_eveil_2eme", 0);
                formulaire.put("guides_eveil_3eme", 0);
                formulaire.put("guides_etude_du_milieu_1ere", 0);
                formulaire.put("guides_etude_du_milieu_2eme", 0);
                formulaire.put("guides_etude_du_milieu_3eme", 0);
                formulaire.put("guides_thèmes_transversaux_1ere", 0);
                formulaire.put("guides_thèmes_transversaux_2eme", 0);
                formulaire.put("guides_thèmes_transversaux_3eme", 0);
                formulaire.put("guides_autres_1ere", 0);
                formulaire.put("guides_autres_2eme", 0);
                formulaire.put("guides_autres_3eme", 0);

                // Salles
                formulaire.put("salle_activites_dur_bon", 0);
                formulaire.put("salle_activites_dur_mauvais", 0);
                formulaire.put("salle_activites_semidur_bon", 0);
                formulaire.put("salle_activites_semidur_mauvais", 0);
                formulaire.put("salle_activites_terre_bon", 0);
                formulaire.put("salle_activites_terre_mauvais", 0);
                formulaire.put("salle_activites_paille_bon", 0);
                formulaire.put("salle_activites_paille_mauvais", 0);
                formulaire.put("salle_activites_detruits", 0);

                formulaire.put("salle_repos_dur_bon", 0);
                formulaire.put("salle_repos_dur_mauvais", 0);
                formulaire.put("salle_repos_semidur_bon", 0);
                formulaire.put("salle_repos_semidur_mauvais", 0);
                formulaire.put("salle_repos_terre_bon", 0);
                formulaire.put("salle_repos_terre_mauvais", 0);
                formulaire.put("salle_repos_paille_bon", 0);
                formulaire.put("salle_repos_paille_mauvais", 0);

                formulaire.put("salle_jeux_dur_bon", 0);
                formulaire.put("salle_jeux_dur_mauvais", 0);
                formulaire.put("salle_jeux_semidur_bon", 0);
                formulaire.put("salle_jeux_semidur_mauvais", 0);
                formulaire.put("salle_jeux_terre_bon", 0);
                formulaire.put("salle_jeux_terre_mauvais", 0);
                formulaire.put("salle_jeux_paille_bon", 0);
                formulaire.put("salle_jeux_paille_mauvais", 0);

                formulaire.put("salle_attente_dur_bon", 0);
                formulaire.put("salle_attente_dur_mauvais", 0);
                formulaire.put("salle_attente_semidur_bon", 0);
                formulaire.put("salle_attente_semidur_mauvais", 0);
                formulaire.put("salle_attente_terre_bon", 0);
                formulaire.put("salle_attente_terre_mauvais", 0);
                formulaire.put("salle_attente_paille_bon", 0);
                formulaire.put("salle_attente_paille_mauvais", 0);

                formulaire.put("bureau_dur_bon", 0);
                formulaire.put("bureau_dur_mauvais", 0);
                formulaire.put("bureau_semidur_bon", 0);
                formulaire.put("bureau_semidur_mauvais", 0);
                formulaire.put("bureau_terre_bon", 0);
                formulaire.put("bureau_terre_mauvais", 0);
                formulaire.put("bureau_paille_bon", 0);
                formulaire.put("bureau_paille_mauvais", 0);

                formulaire.put("magasin_dur_bon", 0);
                formulaire.put("magasin_dur_mauvais", 0);
                formulaire.put("magasin_semidur_bon", 0);
                formulaire.put("magasin_semidur_mauvais", 0);
                formulaire.put("magasin_terre_bon", 0);
                formulaire.put("magasin_terre_mauvais", 0);
                formulaire.put("magasin_paille_bon", 0);
                formulaire.put("magasin_paille_mauvais", 0);

                // Personnel (liste vide)
                formulaire.put("personnelList", Collections.emptyList());

                payload.put("formulaire", formulaire);
                return payload;
        }

        private Map<String, Object> buildEmptyST2Payload(long etablissement_id,
                        long idannee,
                        Long provinceId,
                        Long provedId,
                        Long sousProvedId) {
                Map<String, Object> payload = new HashMap<>();
                payload.put("type", "st2");
                payload.put("etablissement_id", etablissement_id);
                payload.put("idannee", idannee);
                payload.put("nomEtab", null);
                payload.put("provinceId", provinceId);
                payload.put("provedId", provedId);
                payload.put("sousProvedId", sousProvedId);
                payload.put("date", LocalDate.now().toString());

                Map<String, Object> formulaire = new HashMap<>();

                // Champs de base
                formulaire.put("province", null);
                formulaire.put("proved", null);
                formulaire.put("sousProved", null);
                formulaire.put("centreRegroupement", null);
                formulaire.put("nom_etablissement", null);
                formulaire.put("nomChefEtablissement", null);
                formulaire.put("typeEtablissement", null);
                formulaire.put("niveauxEnseignement", null);
                formulaire.put("capaciteAccueil", null);
                formulaire.put("nombreEleves", null);
                formulaire.put("nombreEnseignants", null);
                formulaire.put("adresse_etablissement", null);
                formulaire.put("telephone_etablissement", null);
                formulaire.put("email", null);
                formulaire.put("anneeCreation", null);
                formulaire.put("infrastructures", null);
                formulaire.put("validation", false);
                formulaire.put("created_at", null);
                formulaire.put("annee", null);
                formulaire.put("ville", null);
                formulaire.put("territoire_commune", null);
                formulaire.put("village", null);
                formulaire.put("province_educationnelle", null);
                formulaire.put("sous_division", null);
                formulaire.put("code_adm_ets", null);
                formulaire.put("code_adm_ets_auto", null);
                formulaire.put("regime_gestion", null);
                formulaire.put("latitude", null);
                formulaire.put("longitude", null);
                formulaire.put("altitude", null);
                formulaire.put("centre_regroupement", null);
                formulaire.put("milieu", null);
                formulaire.put("reference_juridique", null);
                formulaire.put("matricule_secope", null);
                formulaire.put("etat_etablissement", null);
                formulaire.put("statut_occupation", null);
                formulaire.put("programmes_officiels", null);
                formulaire.put("copa", null);
                formulaire.put("copa_operationnel", null);
                formulaire.put("reunions_pv", 0);
                formulaire.put("nombre_femmes_copa", 0);
                formulaire.put("coges", null);
                formulaire.put("coges_operationnel", null);
                formulaire.put("reunions_rapport", 0);
                formulaire.put("nombre_femmes_coges", 0);
                formulaire.put("locaux_utilises", null);
                formulaire.put("nom_second_etablissement", null);
                formulaire.put("point_eau", null);
                formulaire.put("type_point_eau", null);
                formulaire.put("sources_energie", null);
                formulaire.put("type_sources_energie", null);
                formulaire.put("latrines", null);
                formulaire.put("nombre_compartiments", 0);
                formulaire.put("compartiments_filles", 0);
                formulaire.put("cour_recreation", null);
                formulaire.put("terrain_jeux", null);
                formulaire.put("cloture", null);
                formulaire.put("nature_cloture", null);
                formulaire.put("intinternat", null);
                formulaire.put("programme_refugies", null);
                formulaire.put("nom_organisme", null);
                formulaire.put("projet_develope", null);
                formulaire.put("prevision_budgetaire", null);
                formulaire.put("plan_action_operationel", null);
                formulaire.put("tableau_bord", null);
                formulaire.put("rap_organisee", null);
                formulaire.put("nb_educateurs_formes", 0);
                formulaire.put("nb_enseignants_cotes_positivement", 0);
                formulaire.put("nb_enseignants_inspectes", 0);
                formulaire.put("chef_formation", null);
                formulaire.put("chef_cote_positivement", null);
                formulaire.put("st2_activites_parascolaires", null);
                formulaire.put("st2_unite_pedagogique", null);
                formulaire.put("st2_gouvernement_eleves", null);
                formulaire.put("st2_pv_eleves", 0);
                formulaire.put("st2_manuel_procedure", null);
                formulaire.put("st2_plan_communication", null);
                formulaire.put("st2_participation_rep", null);
                formulaire.put("st2_reseaux_locaux_directeurs", null);
                formulaire.put("st2_etablissement_locaux_directeurs_rld", null);
                formulaire.put("st2_dispose_arbres", null);
                formulaire.put("st2_nombre_arbres_plantes", 0);
                formulaire.put("st2_enseignants_formes_premiers_soins", 0);
                formulaire.put("st2_coins_dechets", null);
                formulaire.put("st2_femmes_enseignantes_recrutees", 0);
                formulaire.put("st2_enseignants_formes_genre", 0);

                // Champs de violences
                formulaire.put("intimidation_g", 0);
                formulaire.put("intimidation_f", 0);
                formulaire.put("chatiment_g", 0);
                formulaire.put("chatiment_f", 0);
                formulaire.put("harcelement_g", 0);
                formulaire.put("harcelement_f", 0);
                formulaire.put("discrimination_g", 0);
                formulaire.put("discrimination_f", 0);
                formulaire.put("abus_sexuels_g", 0);
                formulaire.put("abus_sexuels_f", 0);
                formulaire.put("autres_violences_g", 0);
                formulaire.put("autres_violences_f", 0);

                // Champs booléens
                formulaire.put("vih_sida_enseigne", false);
                formulaire.put("vih_sida_programme", false);
                formulaire.put("vih_sida_discipline", false);
                formulaire.put("vih_sida_active_parascolaire", false);
                formulaire.put("sante_reproductive_enseigne", false);
                formulaire.put("sante_reproductive_programme", false);
                formulaire.put("sante_reproductive_discipline", false);
                formulaire.put("sante_reproductive_parascolaire", false);
                formulaire.put("sensibilisation_abus_enseigne", false);
                formulaire.put("sensibilisation_abus_programme", false);
                formulaire.put("sensibilisation_abus_discipline", false);
                formulaire.put("sensibilisation_abus_parascolaire", false);
                formulaire.put("education_environnementale_enseigne", false);
                formulaire.put("education_environnementale_programme", false);
                formulaire.put("education_environnementale_discipline", false);
                formulaire.put("education_environnementale_parascolaire", false);
                formulaire.put("reglement_securite_physique", false);
                formulaire.put("reglement_discrimination", false);
                formulaire.put("reglement_harcelement", false);
                formulaire.put("cellule_orientation_evf", false);
                formulaire.put("enseignants_evf_formes", false);

                // Champs numériques
                formulaire.put("nb_enseignants_evf", 0);
                formulaire.put("nb_enseignants_forme_h", 0);
                formulaire.put("nb_enseignants_forme_f", 0);
                formulaire.put("nb_enseignants_evf_dispense_h", 0);
                formulaire.put("nb_enseignants_evf_dispense_f", 0);

                // Classes et effectifs
                formulaire.put("st2_nombre_classes_autorise_0", 0);
                formulaire.put("st2_nombre_classes_organise_0", 0);
                formulaire.put("st2_nombre_classes_autorise_1", 0);
                formulaire.put("st2_nombre_classes_organise_1", 0);
                formulaire.put("st2_nombre_classes_autorise_2", 0);
                formulaire.put("st2_nombre_classes_organise_2", 0);
                formulaire.put("st2_nombre_classes_autorise_3", 0);
                formulaire.put("st2_nombre_classes_organise_3", 0);
                formulaire.put("st2_nombre_classes_autorise_4", 0);
                formulaire.put("st2_nombre_classes_organise_4", 0);
                formulaire.put("st2_nombre_classes_autorise_5", 0);
                formulaire.put("st2_nombre_classes_organise_5", 0);
                formulaire.put("st2_nombre_classes_autorise_6", 0);
                formulaire.put("st2_nombre_classes_organise_6", 0);

                // Effectifs pré-primaires
                formulaire.put("st2_nombre_preprimaire_g_moins6", 0);
                formulaire.put("st2_nombre_preprimaire_f_moins6", 0);
                formulaire.put("st2_nombre_preprimaire_f_6", 0);
                formulaire.put("st2_nombre_preprimaire_g_7", 0);
                formulaire.put("st2_nombre_preprimaire_g_8", 0);
                formulaire.put("st2_nombre_preprimaire_g_6", 0);
                formulaire.put("st2_nombre_preprimaire_f_7", 0);
                formulaire.put("st2_nombre_preprimaire_f_8", 0);
                formulaire.put("st2_nombre_preprimaire_g_9", 0);
                formulaire.put("st2_nombre_preprimaire_f_9", 0);
                formulaire.put("st2_nombre_preprimaire_g_10", 0);
                formulaire.put("st2_nombre_preprimaire_f_10", 0);
                formulaire.put("st2_nombre_preprimaire_g_11", 0);
                formulaire.put("st2_nombre_preprimaire_f_11", 0);
                formulaire.put("st2_nombre_preprimaire_g_plus11", 0);
                formulaire.put("st2_nombre_preprimaire_f_plus11", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_redoublons_de6", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_redoublons_de6", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_internants", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_internants", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_refugies", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_refugies", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_preprimaire_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_preprimaire_f_dont_avec_handicap", 0);

                // Effectifs première année
                formulaire.put("st2_nombre_premiere_g_moins6", 0);
                formulaire.put("st2_nombre_premiere_f_moins6", 0);
                formulaire.put("st2_nombre_premiere_g_6", 0);
                formulaire.put("st2_nombre_premiere_f_6", 0);
                formulaire.put("st2_nombre_premiere_g_7", 0);
                formulaire.put("st2_nombre_premiere_f_7", 0);
                formulaire.put("st2_nombre_premiere_g_8", 0);
                formulaire.put("st2_nombre_premiere_f_8", 0);
                formulaire.put("st2_nombre_premiere_g_9", 0);
                formulaire.put("st2_nombre_premiere_f_9", 0);
                formulaire.put("st2_nombre_premiere_g_10", 0);
                formulaire.put("st2_nombre_premiere_f_10", 0);
                formulaire.put("st2_nombre_premiere_g_11", 0);
                formulaire.put("st2_nombre_premiere_f_11", 0);
                formulaire.put("st2_nombre_premiere_g_plus11", 0);
                formulaire.put("st2_nombre_premiere_f_plus11", 0);
                formulaire.put("st2_nombre_premiere_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_premiere_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_premiere_g_dont_redoublons_de6", 0);
                formulaire.put("st2_nombre_premiere_f_dont_redoublons_de6", 0);
                formulaire.put("st2_nombre_premiere_g_dont_internants", 0);
                formulaire.put("st2_nombre_premiere_f_dont_internants", 0);
                formulaire.put("st2_nombre_premiere_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_premiere_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_premiere_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_premiere_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_premiere_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_premiere_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_premiere_g_dont_refugies", 0);
                formulaire.put("st2_nombre_premiere_f_dont_refugies", 0);
                formulaire.put("st2_nombre_premiere_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_premiere_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_premiere_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_premiere_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_premiere_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_premiere_f_dont_avec_handicap", 0);

                // Effectifs deuxième année
                formulaire.put("st2_nombre_deuxieme_g_6", 0);
                formulaire.put("st2_nombre_deuxieme_f_6", 0);
                formulaire.put("st2_nombre_deuxieme_g_7", 0);
                formulaire.put("st2_nombre_deuxieme_f_7", 0);
                formulaire.put("st2_nombre_deuxieme_g_8", 0);
                formulaire.put("st2_nombre_deuxieme_f_8", 0);
                formulaire.put("st2_nombre_deuxieme_g_9", 0);
                formulaire.put("st2_nombre_deuxieme_f_9", 0);
                formulaire.put("st2_nombre_deuxieme_g_10", 0);
                formulaire.put("st2_nombre_deuxieme_f_10", 0);
                formulaire.put("st2_nombre_deuxieme_g_11", 0);
                formulaire.put("st2_nombre_deuxieme_f_11", 0);
                formulaire.put("st2_nombre_deuxieme_g_plus11", 0);
                formulaire.put("st2_nombre_deuxieme_f_plus11", 0);

                // Effectifs troisième année
                formulaire.put("st2_nombre_troisieme_g_7", 0);
                formulaire.put("st2_nombre_troisieme_g_8", 0);
                formulaire.put("st2_nombre_troisieme_f_8", 0);
                formulaire.put("st2_nombre_troisieme_g_9", 0);
                formulaire.put("st2_nombre_troisieme_g_10", 0);
                formulaire.put("st2_nombre_troisieme_g_11", 0);
                formulaire.put("st2_nombre_troisieme_g_plus11", 0);
                formulaire.put("st2_nombre_troisieme_f_7", 0);
                formulaire.put("st2_nombre_troisieme_f_8", 0);
                formulaire.put("st2_nombre_troisieme_f_9", 0);
                formulaire.put("st2_nombre_troisieme_f_10", 0);
                formulaire.put("st2_nombre_troisieme_f_11", 0);
                formulaire.put("st2_nombre_troisieme_f_plus11", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_internants", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_internants", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_refugies", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_refugies", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_troisieme_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_troisieme_f_dont_avec_handicap", 0);

                // Effectifs quatrième année
                formulaire.put("st2_nombre_quatrieme_g_8", 0);
                formulaire.put("st2_nombre_quatrieme_f_8", 0);
                formulaire.put("st2_nombre_quatrieme_g_9", 0);
                formulaire.put("st2_nombre_quatrieme_f_9", 0);
                formulaire.put("st2_nombre_quatrieme_g_10", 0);
                formulaire.put("st2_nombre_quatrieme_f_10", 0);
                formulaire.put("st2_nombre_quatrieme_g_11", 0);
                formulaire.put("st2_nombre_quatrieme_f_11", 0);
                formulaire.put("st2_nombre_quatrieme_g_plus11", 0);
                formulaire.put("st2_nombre_quatrieme_f_plus11", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_internants", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_internants", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_refugies", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_refugies", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_quatrieme_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_quatrieme_f_dont_avec_handicap", 0);

                // Effectifs cinquième année
                formulaire.put("st2_nombre_cinquieme_g_9", 0);
                formulaire.put("st2_nombre_cinquieme_f_10", 0);
                formulaire.put("st2_nombre_cinquieme_f_9", 0);
                formulaire.put("st2_nombre_cinquieme_g_10", 0);
                formulaire.put("st2_nombre_cinquieme_g_11", 0);
                formulaire.put("st2_nombre_cinquieme_f_11", 0);
                formulaire.put("st2_nombre_cinquieme_g_plus11", 0);
                formulaire.put("st2_nombre_cinquieme_f_plus11", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_internants", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_internants", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_refugies", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_refugies", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_cinquieme_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_cinquieme_f_dont_avec_handicap", 0);

                // Effectifs sixième année
                formulaire.put("st2_nombre_sixieme_g_10", 0);
                formulaire.put("st2_nombre_sixieme_f_10", 0);
                formulaire.put("st2_nombre_sixieme_g_11", 0);
                formulaire.put("st2_nombre_sixieme_f_11", 0);
                formulaire.put("st2_nombre_sixieme_g_plus11", 0);
                formulaire.put("st2_nombre_sixieme_f_plus11", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_redoublons", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_redoublons", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_internants", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_internants", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_orphelins", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_orphelins", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_autochtone", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_autochtone", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_etrangers", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_etrangers", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_refugies", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_refugies", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_deplaces", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_deplaces", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_reintegrants", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_reintegrants", 0);
                formulaire.put("st2_nombre_sixieme_g_dont_avec_handicap", 0);
                formulaire.put("st2_nombre_sixieme_f_dont_avec_handicap", 0);

                // Effectifs et résultats
                formulaire.put("st2_effectif_eleves_inscrit_g", 0);
                formulaire.put("st2_effectif_eleves_inscrit_f", 0);
                formulaire.put("st2_effectif_eleves_present_g", 0);
                formulaire.put("st2_effectif_eleves_present_f", 0);
                formulaire.put("st2_total_admis_g_reussie_test", 0);
                formulaire.put("st2_total_admis_f_reussie_test", 0);
                formulaire.put("st2_effectif_eleves_admis_francais_g", 0);
                formulaire.put("st2_effectif_eleves_admis_francais_f", 0);
                formulaire.put("st2_effectif_eleves_admis_maths_g", 0);
                formulaire.put("st2_effectif_eleves_admis_maths_f", 0);
                formulaire.put("st2_nombre_total_eleves_1", 0);
                formulaire.put("st2_nombre_total_eleves_2", 0);
                formulaire.put("st2_nombre_total_eleves_3", 0);
                formulaire.put("st2_nombre_total_eleves_4", 0);
                formulaire.put("st2_nombre_total_eleves_5", 0);
                formulaire.put("st2_nombre_total_eleves_6", 0);
                formulaire.put("st2_nombre_absences_eleves_1", 0);
                formulaire.put("st2_nombre_absences_eleves_2", 0);
                formulaire.put("st2_nombre_absences_eleves_3", 0);
                formulaire.put("st2_nombre_absences_eleves_4", 0);
                formulaire.put("st2_nombre_absences_eleves_5", 0);
                formulaire.put("st2_nombre_absences_eleves_6", 0);
                formulaire.put("st2_nombre_jours_ouvrables_1", 0);
                formulaire.put("st2_nombre_jours_ouvrables_2", 0);
                formulaire.put("st2_nombre_jours_ouvrables_3", 0);
                formulaire.put("st2_nombre_jours_ouvrables_4", 0);
                formulaire.put("st2_nombre_jours_ouvrables_5", 0);
                formulaire.put("st2_nombre_jours_ouvrables_6", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_1", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_2", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_3", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_4", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_5", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_visite_medicales_6", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_1", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_2", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_3", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_4", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_5", 0);
                formulaire.put("st2_nombre_eleves_beneficiants_deparasitage_6", 0);

                // Affectations
                formulaire.put("st2_class_affectation_1h_pred4", 0);
                formulaire.put("st2_class_affectation_1h_d4", 0);
                formulaire.put("st2_class_affectation_1h_p6", 0);
                formulaire.put("st2_class_affectation_1h_d6", 0);
                formulaire.put("st2_class_affectation_1h_autres", 0);
                formulaire.put("st2_class_affectation_2h_pred4", 0);
                formulaire.put("st2_class_affectation_2h_d4", 0);
                formulaire.put("st2_class_affectation_2h_p6", 0);
                formulaire.put("st2_class_affectation_2h_d6", 0);
                formulaire.put("st2_class_affectation_2h_autres", 0);
                formulaire.put("st2_class_affectation_3h_pred4", 0);
                formulaire.put("st2_class_affectation_3h_d4", 0);
                formulaire.put("st2_class_affectation_3h_p6", 0);
                formulaire.put("st2_class_affectation_3h_d6", 0);
                formulaire.put("st2_class_affectation_3h_autres", 0);
                formulaire.put("st2_class_affectation_4h_pred4", 0);
                formulaire.put("st2_class_affectation_4h_d4", 0);
                formulaire.put("st2_class_affectation_4h_p6", 0);
                formulaire.put("st2_class_affectation_4h_d6", 0);
                formulaire.put("st2_class_affectation_4h_autres", 0);
                formulaire.put("st2_class_affectation_5h_pred4", 0);
                formulaire.put("st2_class_affectation_5h_d4", 0);
                formulaire.put("st2_class_affectation_5h_p6", 0);
                formulaire.put("st2_class_affectation_5h_d6", 0);
                formulaire.put("st2_class_affectation_5h_autres", 0);
                formulaire.put("st2_class_affectation_6h_pred4", 0);
                formulaire.put("st2_class_affectation_6h_d4", 0);
                formulaire.put("st2_class_affectation_6h_p6", 0);
                formulaire.put("st2_class_affectation_6h_d6", 0);
                formulaire.put("st2_class_affectation_6h_autres", 0);

                // Affectations féminines
                formulaire.put("st2_class_affectation_1f_pred4", 0);
                formulaire.put("st2_class_affectation_1f_d4", 0);
                formulaire.put("st2_class_affectation_1f_p6", 0);
                formulaire.put("st2_class_affectation_1f_d6", 0);
                formulaire.put("st2_class_affectation_1f_autres", 0);
                formulaire.put("st2_class_affectation_2f_pred4", 0);
                formulaire.put("st2_class_affectation_2f_d4", 0);
                formulaire.put("st2_class_affectation_2f_p6", 0);
                formulaire.put("st2_class_affectation_2f_d6", 0);
                formulaire.put("st2_class_affectation_2f_autres", 0);
                formulaire.put("st2_class_affectation_3f_pred4", 0);
                formulaire.put("st2_class_affectation_3f_d4", 0);
                formulaire.put("st2_class_affectation_3f_p6", 0);
                formulaire.put("st2_class_affectation_3f_d6", 0);
                formulaire.put("st2_class_affectation_3f_autres", 0);
                formulaire.put("st2_class_affectation_4f_pred4", 0);
                formulaire.put("st2_class_affectation_4f_d4", 0);
                formulaire.put("st2_class_affectation_4f_p6", 0);
                formulaire.put("st2_class_affectation_4f_d6", 0);
                formulaire.put("st2_class_affectation_4f_autres", 0);
                formulaire.put("st2_class_affectation_5f_pred4", 0);
                formulaire.put("st2_class_affectation_5f_d4", 0);
                formulaire.put("st2_class_affectation_5f_p6", 0);
                formulaire.put("st2_class_affectation_5f_d6", 0);
                formulaire.put("st2_class_affectation_5f_autres", 0);
                formulaire.put("st2_class_affectation_6f_pred4", 0);
                formulaire.put("st2_class_affectation_6f_d4", 0);
                formulaire.put("st2_class_affectation_6f_p6", 0);
                formulaire.put("st2_class_affectation_6f_d6", 0);
                formulaire.put("st2_class_affectation_6f_autres", 0);

                // Relevés
                formulaire.put("releve_pred4_h", 0);
                formulaire.put("releve_d4_h", 0);
                formulaire.put("releve_p6_h", 0);
                formulaire.put("releve_d6_h", 0);
                formulaire.put("releve_autres_h", 0);
                formulaire.put("releve_pred4_f", 0);
                formulaire.put("releve_d4_f", 0);
                formulaire.put("releve_p6_f", 0);
                formulaire.put("releve_d6_f", 0);
                formulaire.put("releve_autres_f", 0);

                // Personnel administratif
                formulaire.put("admin_moin_d4_directeur_h", 0);
                formulaire.put("admin_moin_d4_directeur_f", 0);
                formulaire.put("admin_moin_d4_directeur_adjoint_h", 0);
                formulaire.put("admin_moin_d4_directeur_adjoint_f", 0);
                formulaire.put("admin_moin_d4_surnumeraire_h", 0);
                formulaire.put("admin_moin_d4_surnumeraire_f", 0);
                formulaire.put("admin_moin_d4_surveillant_h", 0);
                formulaire.put("admin_moin_d4_surveillant_f", 0);
                formulaire.put("admin_moin_d4_ouvrier_autre_h", 0);
                formulaire.put("admin_moin_d4_ouvrier_autre_f", 0);
                formulaire.put("admin_d4_directeur_h", 0);
                formulaire.put("admin_d4_directeur_f", 0);
                formulaire.put("admin_d4_directeur_adjoint_h", 0);
                formulaire.put("admin_d4_directeur_adjoint_f", 0);
                formulaire.put("admin_d4_surnumeraire_h", 0);
                formulaire.put("admin_d4_surnumeraire_f", 0);
                formulaire.put("admin_d4_surveillant_h", 0);
                formulaire.put("admin_d4_surveillant_f", 0);
                formulaire.put("admin_d4_ouvrier_autre_h", 0);
                formulaire.put("admin_d4_ouvrier_autre_f", 0);
                formulaire.put("admin_p6_directeur_h", 0);
                formulaire.put("admin_p6_directeur_f", 0);
                formulaire.put("admin_p6_directeur_adjoint_h", 0);
                formulaire.put("admin_p6_directeur_adjoint_f", 0);
                formulaire.put("admin_p6_surnumeraire_h", 0);
                formulaire.put("admin_p6_surnumeraire_f", 0);
                formulaire.put("admin_p6_surveillant_h", 0);
                formulaire.put("admin_p6_surveillant_f", 0);
                formulaire.put("admin_p6_ouvrier_autre_h", 0);
                formulaire.put("admin_p6_ouvrier_autre_f", 0);
                formulaire.put("admin_d6_directeur_h", 0);
                formulaire.put("admin_d6_directeur_f", 0);
                formulaire.put("admin_d6_directeur_adjoint_h", 0);
                formulaire.put("admin_d6_directeur_adjoint_f", 0);
                formulaire.put("admin_d6_surnumeraire_h", 0);
                formulaire.put("admin_d6_surnumeraire_f", 0);
                formulaire.put("admin_d6_surveillant_h", 0);
                formulaire.put("admin_d6_surveillant_f", 0);
                formulaire.put("admin_d6_ouvrier_autre_h", 0);
                formulaire.put("admin_d6_ouvrier_autre_f", 0);
                formulaire.put("admin_autres_directeur_h", 0);
                formulaire.put("admin_autres_directeur_f", 0);
                formulaire.put("admin_autres_directeur_adjoint_h", 0);
                formulaire.put("admin_autres_directeur_adjoint_f", 0);
                formulaire.put("admin_autres_surnumeraire_h", 0);
                formulaire.put("admin_autres_surnumeraire_f", 0);
                formulaire.put("admin_autres_surveillant_h", 0);
                formulaire.put("admin_autres_surveillant_f", 0);
                formulaire.put("admin_autres_ouvrier_autre_h", 0);
                formulaire.put("admin_autres_ouvrier_autre_f", 0);

                // Personnel administratif (liste vide)
                formulaire.put("personnel_administratif_list", Collections.emptyList());

                // Manuels
                formulaire.put("manuels_francais_pre_primaire", 0);
                formulaire.put("manuels_francais_1ere", 0);
                formulaire.put("manuels_francais_2eme", 0);
                formulaire.put("manuels_francais_3eme", 0);
                formulaire.put("manuels_francais_4eme", 0);
                formulaire.put("manuels_francais_5eme", 0);
                formulaire.put("manuels_francais_6eme", 0);
                formulaire.put("manuels_mathematique_pre_primaire", 0);
                formulaire.put("manuels_mathematique_1ere", 0);
                formulaire.put("manuels_mathematique_2eme", 0);
                formulaire.put("manuels_mathematique_3eme", 0);
                formulaire.put("manuels_mathematique_4eme", 0);
                formulaire.put("manuels_mathematique_5eme", 0);
                formulaire.put("manuels_mathematique_6eme", 0);
                formulaire.put("manuels_Eveil_pre_primaire", 0);
                formulaire.put("manuels_Eveil_1ere", 0);
                formulaire.put("manuels_Eveil_2eme", 0);
                formulaire.put("manuels_Eveil_3eme", 0);
                formulaire.put("manuels_Eveil_4eme", 0);
                formulaire.put("manuels_Eveil_5eme", 0);
                formulaire.put("manuels_Eveil_6eme", 0);
                formulaire.put("manuels_education_civique_morale_pre_primaire", 0);
                formulaire.put("manuels_education_civique_morale_1ere", 0);
                formulaire.put("manuels_education_civique_morale_2eme", 0);
                formulaire.put("manuels_education_civique_morale_3eme", 0);
                formulaire.put("manuels_education_civique_morale_4eme", 0);
                formulaire.put("manuels_education_civique_morale_5eme", 0);
                formulaire.put("manuels_education_civique_morale_6eme", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_pre_primaire", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_1ere", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_2eme", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_3eme", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_4eme", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_5eme", 0);
                formulaire.put("manuels_manuel_themes_tranversaux_6eme", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_pre_primaire", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_1ere", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_2eme", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_3eme", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_4eme", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_5eme", 0);
                formulaire.put("manuels_manuel_education_pour_la_paix_6eme", 0);
                formulaire.put("manuels_manuel_autres_manuel_pre_primaire", 0);
                formulaire.put("manuels_manuel_autres_manuel_1ere", 0);
                formulaire.put("manuels_manuel_autres_manuel_2eme", 0);
                formulaire.put("manuels_manuel_autres_manuel_3eme", 0);
                formulaire.put("manuels_manuel_autres_manuel_4eme", 0);
                formulaire.put("manuels_manuel_autres_manuel_5eme", 0);
                formulaire.put("manuels_manuel_autres_manuel_6eme", 0);

                // Locaux
                formulaire.put("locaux_salle_de_cours_dur_bon", 0);
                formulaire.put("locaux_salle_de_cours_dur_mauvais", 0);
                formulaire.put("locaux_salle_de_cours_semidur_bon", 0);
                formulaire.put("locaux_salle_de_cours_semidur_mauvais", 0);
                formulaire.put("locaux_salle_de_cours_terre_bon", 0);
                formulaire.put("locaux_salle_de_cours_terre_mauvais", 0);
                formulaire.put("locaux_salle_de_cours_paille_bon", 0);
                formulaire.put("locaux_salle_de_cours_paille_mauvais", 0);
                formulaire.put("locaux_salle_de_cours_detruits", 0);
                formulaire.put("locaux_salle_specialisee_dur_bon", 0);
                formulaire.put("locaux_salle_specialisee_dur_mauvais", 0);
                formulaire.put("locaux_salle_specialisee_semidur_bon", 0);
                formulaire.put("locaux_salle_specialisee_semidur_mauvais", 0);
                formulaire.put("locaux_salle_specialisee_terre_bon", 0);
                formulaire.put("locaux_salle_specialisee_terre_mauvais", 0);
                formulaire.put("locaux_salle_specialisee_paille_bon", 0);
                formulaire.put("locaux_salle_specialisee_paille_mauvais", 0);
                formulaire.put("locaux_salle_specialisee_detruits", 0);
                formulaire.put("locaux_salle_bureau_administratif_dur_bon", 0);
                formulaire.put("locaux_salle_bureau_administratif_dur_mauvais", 0);
                formulaire.put("locaux_salle_bureau_administratif_semidur_bon", 0);
                formulaire.put("locaux_salle_bureau_administratif_semidur_mauvais", 0);
                formulaire.put("locaux_salle_bureau_administratif_terre_bon", 0);
                formulaire.put("locaux_salle_bureau_administratif_terre_mauvais", 0);
                formulaire.put("locaux_salle_bureau_administratif_paille_bon", 0);
                formulaire.put("locaux_salle_bureau_administratif_paille_mauvais", 0);
                formulaire.put("locaux_salle_bureau_administratif_detruits", 0);
                formulaire.put("locaux_magasin_dur_bon", 0);
                formulaire.put("locaux_magasin_dur_mauvais", 0);
                formulaire.put("locaux_magasin_semidur_bon", 0);
                formulaire.put("locaux_magasin_semidur_mauvais", 0);
                formulaire.put("locaux_magasin_terre_bon", 0);
                formulaire.put("locaux_magasin_terre_mauvais", 0);
                formulaire.put("locaux_magasin_paille_bon", 0);
                formulaire.put("locaux_magasin_paille_mauvais", 0);
                formulaire.put("locaux_magasin_detruits", 0);
                formulaire.put("locaux_latrine_dur_bon", 0);
                formulaire.put("locaux_latrine_dur_mauvais", 0);
                formulaire.put("locaux_latrine_semidur_bon", 0);
                formulaire.put("locaux_latrine_semidur_mauvais", 0);
                formulaire.put("locaux_latrine_terre_bon", 0);
                formulaire.put("locaux_latrine_terre_mauvais", 0);
                formulaire.put("locaux_latrine_paille_bon", 0);
                formulaire.put("locaux_latrine_paille_mauvais", 0);
                formulaire.put("locaux_latrine_detruits", 0);
                formulaire.put("locaux_activite_paille_feuillage_bon", 0);
                formulaire.put("locaux_activite_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_activite_entole_bon", 0);
                formulaire.put("locaux_activite_entole_mauvais", 0);
                formulaire.put("locaux_salle_jeux_sport_paille_feuillage_bon", 0);
                formulaire.put("locaux_salle_jeux_sport_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_salle_jeux_sport_entole_bon", 0);
                formulaire.put("locaux_salle_jeux_sport_entole_mauvais", 0);
                formulaire.put("locaux_salle_repos_paille_feuillage_bon", 0);
                formulaire.put("locaux_salle_repos_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_salle_repos_entole_bon", 0);
                formulaire.put("locaux_salle_repos_entole_mauvais", 0);
                formulaire.put("locaux_salle_attente_paille_feuillage_bon", 0);
                formulaire.put("locaux_salle_attente_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_bureau_paille_feuillage_bon", 0);
                formulaire.put("locaux_bureau_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_bureau_entole_bon", 0);
                formulaire.put("locaux_bureau_entole_mauvais", 0);
                formulaire.put("locaux_magasin_paille_feuillage_bon", 0);
                formulaire.put("locaux_magasin_paille_feuillage_mauvais", 0);
                formulaire.put("locaux_magasin_entole_bon", 0);
                formulaire.put("locaux_magasin_entole_mauvais", 0);

                // Équipements
                formulaire.put("st2_equipementsList", Collections.emptyList());

                // Inventaire des bancs
                Map<String, Integer> inventaireBancs = new HashMap<>();
                inventaireBancs.put("st2_Banc1PlaceEnBonEtat", 0);
                inventaireBancs.put("st2_Banc1PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st2_Banc2PlaceEnBonEtat", 0);
                inventaireBancs.put("st2_Banc2PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st2_Banc3PlaceEnBonEtat", 0);
                inventaireBancs.put("st2_Banc3PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st2_Banc4PlaceEnBonEtat", 0);
                inventaireBancs.put("st2_Banc4PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st2_BancPlus4PlaceEnBonEtat", 0);
                inventaireBancs.put("st2_BancPlus4PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st2_totalBonEtat", 0);
                inventaireBancs.put("st2_totalMauvaisEtat", 0);
                inventaireBancs.put("st2_totalGeneral", 0);
                formulaire.put("st2_inventaireBancs", inventaireBancs);

                payload.put("formulaire", formulaire);
                return payload;
        }

        private Map<String, Object> buildEmptyST3Payload(long etablissement_id,
                        long idannee,
                        Long provinceId,
                        Long provedId,
                        Long sousProvedId) {
                Map<String, Object> payload = new HashMap<>();
                payload.put("id", null);
                payload.put("type", "st3");
                payload.put("etablissement_id", etablissement_id);
                payload.put("idannee", idannee);
                payload.put("nomEtab", null);
                payload.put("provinceId", provinceId);
                payload.put("provedId", provedId);
                payload.put("sousProvedId", sousProvedId);
                payload.put("date", LocalDate.now().toString());
                payload.put("is_synced", 0);
                payload.put("sync_attempts", 0);
                payload.put("st3", "oui");
                payload.put("ids", null);

                Map<String, Object> formulaire = new HashMap<>();
                formulaire.put("nom_etablissement", null);
                formulaire.put("province", null);
                formulaire.put("ville", null);
                formulaire.put("territoire_commune", null);
                formulaire.put("village", null);
                formulaire.put("province_educationnelle", null);
                formulaire.put("sous_division", null);
                formulaire.put("code_adm_ets_auto", null);
                formulaire.put("annee", null);
                formulaire.put("latitude", "0");
                formulaire.put("longitude", "0");
                formulaire.put("altitude", "0");
                formulaire.put("centre_regroupement", null);
                formulaire.put("milieu", null);
                formulaire.put("regime_gestion", null);
                formulaire.put("reference_juridique", null);
                formulaire.put("matricule_secope", null);
                formulaire.put("etat_etablissement", null);
                formulaire.put("statut_occupation", null);
                formulaire.put("programmes_officiels", null);
                formulaire.put("copa", null);
                formulaire.put("copa_operationnel", null);
                formulaire.put("reunions_pv", 0);
                formulaire.put("nbr_femmes_dans_copa", 0);
                formulaire.put("coges", null);
                formulaire.put("coges_operationnel", null);
                formulaire.put("reunions_rapport", 0);
                formulaire.put("nmb_femme_dans_coges", 0);
                formulaire.put("locaux_utilises", null);
                formulaire.put("nom_second_etablissement", null);
                formulaire.put("point_eau", null);
                formulaire.put("type_point_eau", null);
                formulaire.put("sources_energie", null);
                formulaire.put("type_sources_energie", null);
                formulaire.put("latrines", null);
                formulaire.put("nombre_compartiments", 0);
                formulaire.put("compartiments_filles", 0);
                formulaire.put("cour_recreation", null);
                formulaire.put("terrain_jeux", null);
                formulaire.put("cloture", null);
                formulaire.put("nature_cloture", null);
                formulaire.put("internat", null);
                formulaire.put("etablissement_pris_en_charge_programme_refugies", null);
                formulaire.put("projet_etablissement", null);
                formulaire.put("par_quel_organisme", null);
                formulaire.put("prevision_budgetaire", null);
                formulaire.put("plan_action", null);
                formulaire.put("tableau_bord", null);
                formulaire.put("revue_performance", null);
                formulaire.put("educateurs_formes", 0);
                formulaire.put("educateurs_cotes_positifs", 0);
                formulaire.put("educateurs_inspectes", 0);
                formulaire.put("chef_formation", null);
                formulaire.put("chef_cote_positif", null);
                formulaire.put("st3_activites_parascolaires", false);
                formulaire.put("st3_unite_pedagogique", false);
                formulaire.put("st3_gouvernement_eleves", false);
                formulaire.put("st3_pv_reunions", 0);
                formulaire.put("st3_manuel_procedure", false);
                formulaire.put("st3_plan_communication", false);
                formulaire.put("st3_participation_rep", false);
                formulaire.put("st3_reseaux_locaux_directeurs", false);
                formulaire.put("st3_chef_participe_rld", false);
                formulaire.put("st3_dispose_arbres", false);
                formulaire.put("st3_nombre_arbres_plantes", 0);
                formulaire.put("st3_nombre_enseignant_formes_sur_administration_1_soin", 0);
                formulaire.put("st3_coins_dechets", false);
                formulaire.put("st3_femmes_enseignantes_recrutees", 0);
                formulaire.put("st3_enseignants_formes_genre", 0);
                formulaire.put("st3_note", null);
                formulaire.put("intimidation_g", 0);
                formulaire.put("intimidation_f", 0);
                formulaire.put("chatiment_g", 0);
                formulaire.put("chatiment_f", 0);
                formulaire.put("harcelement_g", 0);
                formulaire.put("harcelement_f", 0);
                formulaire.put("discrimination_g", 0);
                formulaire.put("discrimination_f", 0);
                formulaire.put("abus_sexuels_g", 0);
                formulaire.put("abus_sexuels_f", 0);
                formulaire.put("autres_violences_g", 0);
                formulaire.put("autres_violences_f", 0);
                formulaire.put("vih_sida_enseigne", false);
                formulaire.put("vih_sida_programme", false);
                formulaire.put("vih_sida_active_parascolaire", false);
                formulaire.put("vih_sida_discipline", false);
                formulaire.put("sante_reproductive_enseigne", false);
                formulaire.put("sante_reproductive_programme", false);
                formulaire.put("sante_reproductive_discipline", false);
                formulaire.put("sante_reproductive_parascolaire", false);
                formulaire.put("sensibilisation_abus_enseigne", false);
                formulaire.put("sensibilisation_abus_programme", false);
                formulaire.put("sensibilisation_abus_discipline", false);
                formulaire.put("sensibilisation_abus_parascolaire", false);
                formulaire.put("education_environnementale_enseigne", false);
                formulaire.put("education_environnementale_programme", false);
                formulaire.put("education_environnementale_discipline", false);
                formulaire.put("education_environnementale_parascolaire", false);
                formulaire.put("reglement_securite_physique", false);
                formulaire.put("reglement_discrimination", false);
                formulaire.put("reglement_harcelement", false);
                formulaire.put("cellule_orientation_evf", false);
                formulaire.put("enseignants_evf_formes", false);
                formulaire.put("nb_enseignants_evf", 0);
                formulaire.put("nb_enseignants_forme_h", 0);
                formulaire.put("nb_enseignants_forme_f", 0);
                formulaire.put("EffectifEleves7G_Moins12", 0);
                formulaire.put("EffectifEleves7F_Moins12", 0);
                formulaire.put("EffectifEleves7G_12", 0);
                formulaire.put("EffectifEleves7F_12", 0);
                formulaire.put("EffectifEleves7G_13", 0);
                formulaire.put("EffectifEleves7F_13", 0);
                formulaire.put("EffectifEleves7G_14", 0);
                formulaire.put("EffectifEleves7F_14", 0);
                formulaire.put("EffectifEleves7G_15", 0);
                formulaire.put("EffectifEleves7F_15", 0);
                formulaire.put("EffectifEleves7G_16", 0);
                formulaire.put("EffectifEleves7F_16", 0);
                formulaire.put("EffectifEleves7G_17", 0);
                formulaire.put("EffectifEleves7F_17", 0);
                formulaire.put("EffectifEleves7G_Plus17", 0);
                formulaire.put("EffectifEleves7F_Plus17", 0);
                formulaire.put("EffectifEleves7G_Redoublons", 0);
                formulaire.put("EffectifEleves7F_Redoublons", 0);
                formulaire.put("EffectifEleves7G_Autochtone", 0);
                formulaire.put("EffectifEleves7F_Autochtone", 0);
                formulaire.put("EffectifEleves7G_Orphelins", 0);
                formulaire.put("EffectifEleves7F_Orphelins", 0);
                formulaire.put("EffectifEleves7G_Internat", 0);
                formulaire.put("EffectifEleves7F_Internat", 0);
                formulaire.put("EffectifEleves7G_Etrangers", 0);
                formulaire.put("EffectifEleves7F_Etrangers", 0);
                formulaire.put("EffectifEleves7G_Refugies", 0);
                formulaire.put("EffectifEleves7F_Refugies", 0);
                formulaire.put("EffectifEleves7G_DeplacesInternes", 0);
                formulaire.put("EffectifEleves7F_DeplacesInternes", 0);
                formulaire.put("EffectifEleves7G_DeplacesExternes", 0);
                formulaire.put("EffectifEleves7F_DeplacesExternes", 0);
                formulaire.put("EffectifEleves7G_ReIntegrant", 0);
                formulaire.put("EffectifEleves7F_ReIntegrant", 0);
                formulaire.put("EffectifEleves7G_AvecHandicap", 0);
                formulaire.put("EffectifEleves7F_AvecHandicap", 0);
                formulaire.put("EffectifEleves8G_Moins12", 0);
                formulaire.put("EffectifEleves8F_Moins12", 0);
                formulaire.put("EffectifEleves8G_12", 0);
                formulaire.put("EffectifEleves8F_12", 0);
                formulaire.put("EffectifEleves8G_13", 0);
                formulaire.put("EffectifEleves8F_13", 0);
                formulaire.put("EffectifEleves8G_14", 0);
                formulaire.put("EffectifEleves8F_14", 0);
                formulaire.put("EffectifEleves8G_15", 0);
                formulaire.put("EffectifEleves8F_15", 0);
                formulaire.put("EffectifEleves8G_16", 0);
                formulaire.put("EffectifEleves8F_16", 0);
                formulaire.put("EffectifEleves8G_17", 0);
                formulaire.put("EffectifEleves8F_17", 0);
                formulaire.put("EffectifEleves8G_Plus17", 0);
                formulaire.put("EffectifEleves8F_Plus17", 0);
                formulaire.put("EffectifEleves8G_Redoublons", 0);
                formulaire.put("EffectifEleves8F_Redoublons", 0);
                formulaire.put("EffectifEleves8G_Autochtone", 0);
                formulaire.put("EffectifEleves8F_Autochtone", 0);
                formulaire.put("EffectifEleves8G_Orphelins", 0);
                formulaire.put("EffectifEleves8F_Orphelins", 0);
                formulaire.put("EffectifEleves8G_Internat", 0);
                formulaire.put("EffectifEleves8F_Internat", 0);
                formulaire.put("EffectifEleves8G_Etrangers", 0);
                formulaire.put("EffectifEleves8F_Etrangers", 0);
                formulaire.put("EffectifEleves8G_Refugies", 0);
                formulaire.put("EffectifEleves8F_Refugies", 0);
                formulaire.put("EffectifEleves8G_DeplacesInternes", 0);
                formulaire.put("EffectifEleves8F_DeplacesInternes", 0);
                formulaire.put("EffectifEleves8G_DeplacesExternes", 0);
                formulaire.put("EffectifEleves8F_DeplacesExternes", 0);
                formulaire.put("EffectifEleves8G_ReIntegrant", 0);
                formulaire.put("EffectifEleves8F_ReIntegrant", 0);
                formulaire.put("EffectifEleves8G_AvecHandicap", 0);
                formulaire.put("EffectifEleves8F_AvecHandicap", 0);
                formulaire.put("st_3_EnseignementGeneral7NombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral7G", 0);
                formulaire.put("st_3_EnseignementGeneral7F", 0);
                formulaire.put("st_3_EnseignementGeneral7G_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral7F_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral8NombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral8G", 0);
                formulaire.put("st_3_EnseignementGeneral8F", 0);
                formulaire.put("st_3_EnseignementGeneral8G_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral8F_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral1HNombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral1HG", 0);
                formulaire.put("st_3_EnseignementGeneral1HF", 0);
                formulaire.put("st_3_EnseignementGeneral1HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral1HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral2HNombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral2HG", 0);
                formulaire.put("st_3_EnseignementGeneral2HF", 0);
                formulaire.put("st_3_EnseignementGeneral2HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral2HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral3HNombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral3HG", 0);
                formulaire.put("st_3_EnseignementGeneral3HF", 0);
                formulaire.put("st_3_EnseignementGeneral3HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral3HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral4HNombreClass", 0);
                formulaire.put("st_3_EnseignementGeneral4HG", 0);
                formulaire.put("st_3_EnseignementGeneral4HF", 0);
                formulaire.put("st_3_EnseignementGeneral4HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementGeneral4HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal1HNombreClass", 0);
                formulaire.put("st_3_EnseignementNormal1HG", 0);
                formulaire.put("st_3_EnseignementNormal1HF", 0);
                formulaire.put("st_3_EnseignementNormal1HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal1HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal2HNombreClass", 0);
                formulaire.put("st_3_EnseignementNormal2HG", 0);
                formulaire.put("st_3_EnseignementNormal2HF", 0);
                formulaire.put("st_3_EnseignementNormal2HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal2HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal3HNombreClass", 0);
                formulaire.put("st_3_EnseignementNormal3HG", 0);
                formulaire.put("st_3_EnseignementNormal3HF", 0);
                formulaire.put("st_3_EnseignementNormal3HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal3HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal4HNombreClass", 0);
                formulaire.put("st_3_EnseignementNormal4HG", 0);
                formulaire.put("st_3_EnseignementNormal4HF", 0);
                formulaire.put("st_3_EnseignementNormal4HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementNormal4HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique7NombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique7G", 0);
                formulaire.put("st_3_EnseignementTechnique7F", 0);
                formulaire.put("st_3_EnseignementTechnique7G_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique7F_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique8NombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique8G", 0);
                formulaire.put("st_3_EnseignementTechnique8F", 0);
                formulaire.put("st_3_EnseignementTechnique8G_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique8F_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique1HNombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique1HG", 0);
                formulaire.put("st_3_EnseignementTechnique1HF", 0);
                formulaire.put("st_3_EnseignementTechnique1HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique1HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique2HNombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique2HG", 0);
                formulaire.put("st_3_EnseignementTechnique2HF", 0);
                formulaire.put("st_3_EnseignementTechnique2HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique2HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique3HNombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique3HG", 0);
                formulaire.put("st_3_EnseignementTechnique3HF", 0);
                formulaire.put("st_3_EnseignementTechnique3HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique3HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique4HNombreClass", 0);
                formulaire.put("st_3_EnseignementTechnique4HG", 0);
                formulaire.put("st_3_EnseignementTechnique4HF", 0);
                formulaire.put("st_3_EnseignementTechnique4HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementTechnique4HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel7NombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel7G", 0);
                formulaire.put("st_3_EnseignementProfessionnel7F", 0);
                formulaire.put("st_3_EnseignementProfessionnel7G_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel7F_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel8NombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel8G", 0);
                formulaire.put("st_3_EnseignementProfessionnel8F", 0);
                formulaire.put("st_3_EnseignementProfessionnel8G_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel8F_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel1HNombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel1HG", 0);
                formulaire.put("st_3_EnseignementProfessionnel1HF", 0);
                formulaire.put("st_3_EnseignementProfessionnel1HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel1HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel2HNombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel2HG", 0);
                formulaire.put("st_3_EnseignementProfessionnel2HF", 0);
                formulaire.put("st_3_EnseignementProfessionnel2HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel2HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel3HNombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel3HG", 0);
                formulaire.put("st_3_EnseignementProfessionnel3HF", 0);
                formulaire.put("st_3_EnseignementProfessionnel3HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel3HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel4HNombreClass", 0);
                formulaire.put("st_3_EnseignementProfessionnel4HG", 0);
                formulaire.put("st_3_EnseignementProfessionnel4HF", 0);
                formulaire.put("st_3_EnseignementProfessionnel4HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementProfessionnel4HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers7NombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers7G", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers7F", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers7G_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers7F_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers8NombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers8G", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers8F", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers8G_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers8F_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers1HNombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers1HG", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers1HF", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers1HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers1HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers2HNombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers2HG", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers2HF", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers2HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers2HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers3HNombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers3HG", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers3HF", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers3HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers3HF_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers4HNombreClass", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers4HG", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers4HF", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers4HG_Redoublant", 0);
                formulaire.put("st_3_EnseignementArtsEtMetiers4HF_Redoublant", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCours_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialisee_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Magasin_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWC_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Laboratoire_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Endur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Semi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Terre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Paille_Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Endur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Semi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Terre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_Paille_Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_Autres_dontDetruite_occupees", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseeTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_BureauAdministratifTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LatrineWCTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoireTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresEndur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresSemi-dur_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresTerre_Battu_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresEndur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresSemi-dur_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresTerre_Mauvais_Etat", 0);
                formulaire.put("st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat", 0);
                formulaire.put("nom_filiere_tableau4", null);
                formulaire.put("nom_filiere_tableau13", null);
                formulaire.put("nom_filiere_tableau6", null);
                formulaire.put("nom_filiere", null);
                formulaire.put("equipement", 0);
                formulaire.put("niveauxEnseignement", Collections.emptyList());
                formulaire.put("infrastructures", Collections.emptyList());
                formulaire.put("filiereList", Collections.emptyList());
                formulaire.put("resultatsList", Collections.emptyList());
                formulaire.put("equipementsExistantList", Collections.emptyList());
                Map<String, Integer> inventaireBancs = new HashMap<>();
                inventaireBancs.put("st_3_Banc1PlaceEnBonEtat", 0);
                inventaireBancs.put("st_3_Banc1PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st_3_Banc2PlaceEnBonEtat", 0);
                inventaireBancs.put("st_3_Banc2PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st_3_Banc3PlaceEnBonEtat", 0);
                inventaireBancs.put("st_3_Banc3PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st_3_Banc4PlaceEnBonEtat", 0);
                inventaireBancs.put("st_3_Banc4PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("st_3_BancPlus4PlaceEnBonEtat", 0);
                inventaireBancs.put("st_3_BancPlus4PlaceEnMauvaisEtat", 0);
                inventaireBancs.put("totalBonEtat", 0);
                inventaireBancs.put("totalMauvaisEtat", 0);
                inventaireBancs.put("totalGeneral", 0);
                formulaire.put("inventaireBancs", inventaireBancs);
                // formulaire.put("inventaireBancs", Map.of(
                // "st_3_Banc1PlaceEnBonEtat", 0,
                // "st_3_Banc1PlaceEnMauvaisEtat", 0,
                // "st_3_Banc2PlaceEnBonEtat", 0,
                // "st_3_Banc2PlaceEnMauvaisEtat", 0,
                // "st_3_Banc3PlaceEnBonEtat", 0,
                // "st_3_Banc3PlaceEnMauvaisEtat", 0,
                // "st_3_Banc4PlaceEnBonEtat", 0,
                // "st_3_Banc4PlaceEnMauvaisEtat", 0,
                // "st_3_BancPlus4PlaceEnBonEtat", 0,
                // "st_3_BancPlus4PlaceEnMauvaisEtat", 0,
                // "totalBonEtat", 0,
                // "totalMauvaisEtat", 0,
                // "totalGeneral", 0));
                formulaire.put("equipementsList", Collections.emptyList());
                formulaire.put("personnelList", Collections.emptyList());
                formulaire.put("st_3_NombreEnseigantSecondaireH_MoinsD6", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_MoinsD6", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_P6", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_P6", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_A1", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_A1", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_G3", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_G3", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_L2", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_L2", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_L2A", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_L2A", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_LA", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_LA", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_IR", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_IR", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_DR", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_DR", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireH_Autres", 0);
                formulaire.put("st_3_NombreEnseigantSecondaireF_Autres", 0);
                formulaire.put("st_3_NombreEnseignantARetraite", 0);
                formulaire.put("st_3_NombreEnseignantNonPaye", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_MoinsD6", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_MoinsD6", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_P6", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_P6", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_D6", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_D6", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_A1", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_A1", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_G3", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_G3", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_L2", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_L2", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_L2A", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_L2A", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_LA", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_LA", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_IR", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_IR", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_DR", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_DR", 0);
                formulaire.put("st_3_NombrePrefetEtudesH_Autres", 0);
                formulaire.put("st_3_NombrePrefetEtudesF_Autres", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_MoinsD6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_MoinsD6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_P6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_P6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_D6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_D6", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_A1", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_A1", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_G3", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_G3", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_L2", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_L2", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_L2A", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_L2A", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_LA", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_LA", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_IR", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_IR", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_DR", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_DR", 0);
                formulaire.put("st_3_NombreDirecteurEtudesH_Autres", 0);
                formulaire.put("st_3_NombreDirecteurEtudesF_Autres", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_MoinsD6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_MoinsD6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_P6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_P6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_D6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_D6", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_A1", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_A1", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_G3", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_G3", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_L2", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_L2", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_L2A", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_L2A", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_LA", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_LA", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_IR", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_IR", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_DR", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_DR", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineH_Autres", 0);
                formulaire.put("st_3_NombreDirecteurDisciplineF_Autres", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_MoinsD6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_MoinsD6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_P6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_P6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_D6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_D6", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_A1", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_A1", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_G3", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_G3", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_L2", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_L2", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_L2A", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_L2A", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_LA", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_LA", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_IR", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_IR", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_DR", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_DR", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueH_Autres", 0);
                formulaire.put("st_3_NombreConseillerPedagogiqueF_Autres", 0);
                formulaire.put("st_3_NombreSurveillantH_MoinsD6", 0);
                formulaire.put("st_3_NombreSurveillantF_MoinsD6", 0);
                formulaire.put("st_3_NombreSurveillantH_P6", 0);
                formulaire.put("st_3_NombreSurveillantF_P6", 0);
                formulaire.put("st_3_NombreSurveillantH_D6", 0);
                formulaire.put("st_3_NombreSurveillantF_D6", 0);
                formulaire.put("st_3_NombreSurveillantH_A1", 0);
                formulaire.put("st_3_NombreSurveillantF_A1", 0);
                formulaire.put("st_3_NombreSurveillantH_G3", 0);
                formulaire.put("st_3_NombreSurveillantF_G3", 0);
                formulaire.put("st_3_NombreSurveillantH_L2", 0);
                formulaire.put("st_3_NombreSurveillantF_L2", 0);
                formulaire.put("st_3_NombreSurveillantH_L2A", 0);
                formulaire.put("st_3_NombreSurveillantF_L2A", 0);
                formulaire.put("st_3_NombreSurveillantH_LA", 0);
                formulaire.put("st_3_NombreSurveillantF_LA", 0);
                formulaire.put("st_3_NombreSurveillantH_IR", 0);
                formulaire.put("st_3_NombreSurveillantF_IR", 0);
                formulaire.put("st_3_NombreSurveillantH_DR", 0);
                formulaire.put("st_3_NombreSurveillantF_DR", 0);
                formulaire.put("st_3_NombreSurveillantH_Autres", 0);
                formulaire.put("st_3_NombreSurveillantF_Autres", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_MoinsD6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_MoinsD6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_P6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_P6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_D6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_D6", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_A1", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_A1", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_G3", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_G3", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_L2", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_L2", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_L2A", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_L2A", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_LA", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_LA", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_IR", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_IR", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_DR", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_DR", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresH_Autres", 0);
                formulaire.put("st_3_NombreOuvriersEtAutresF_Autres", 0);
                formulaire.put("st_3_manuel_francais_7eme_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_7eme_annee", 0);
                formulaire.put("st_3_manuel_Sciences_7eme_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_7eme_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_7eme_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_7eme_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_7eme_annee", 0);
                formulaire.put("st_3_manuel_Autre_7eme_annee", 0);
                formulaire.put("st_3_manuel_francais_8eme_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_8eme_annee", 0);
                formulaire.put("st_3_manuel_Sciences_8eme_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_8eme_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_8eme_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_8eme_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_8eme_annee", 0);
                formulaire.put("st_3_manuel_Autre_8eme_annee", 0);
                formulaire.put("st_3_manuel_francais_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_Sciences_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_Autre_1eme_H_annee", 0);
                formulaire.put("st_3_manuel_francais_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_Sciences_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_Autre_2eme_H_annee", 0);
                formulaire.put("st_3_manuel_francais_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_Sciences_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_Autre_3eme_H_annee", 0);
                formulaire.put("st_3_manuel_francais_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_Mathematique_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_Sciences_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_ThemesTransversaux_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourFieliere_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_PourLapaix_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_EducationCiviqueMorale_4eme_H_annee", 0);
                formulaire.put("st_3_manuel_Autre_4eme_H_annee", 0);
                formulaire.put("programmesList", Collections.emptyList());
                formulaire.put("resultatsJuryNational", Collections.emptyList());
                formulaire.put("tempsFormationList", Collections.emptyList());
                formulaire.put("elevesSortantsList", Collections.emptyList());

                payload.put("formulaire", formulaire);
                return payload;
}

// Helpers
private static final Set<String> ALLOWED_TYPES = Set.of("ST1", "ST2", "ST3");

private static String normalizeType(Object raw) {
        if (raw == null)
                return null;
        String s = raw.toString().trim().toUpperCase(Locale.ROOT);
        return s.isEmpty() ? null : s;
}

private static boolean isUniqueViolation(Throwable t) {
        for (Throwable c = t; c != null; c = c.getCause()) {
                if (c instanceof org.hibernate.exception.ConstraintViolationException ex) {
                        var sql = ex.getSQLException();
                        if (sql != null && sql.getErrorCode() == 1062)
                                return true; // MySQL duplicate key
                }
        }
        return false;
}

private Etablissement getOrCreateBusinessVariant(Etablissement original, String formType) {
        if (formType.equals(original.getTypeEnseignement())) {
                return original;
        }

        Etablissement existing = Etablissement.find(
                        "libelle = ?1 and typeEnseignement = ?2 and anneeId = ?3 and sousProvedId = ?4",
                                original.getNomEtablissement(), formType, original.getAnneeId(),
                                original.getSousProvedId())
                                .firstResult();
                if (existing != null)
                        return existing;

                Etablissement neo = new Etablissement();
                neo.setNomEtablissement(original.getNomEtablissement());
                neo.setTypeEnseignement(formType); // MAJUSCULE
                neo.setAnneeId(original.getAnneeId());
                neo.setSousProvedId(original.getSousProvedId());
                // Autres champs utiles
                neo.setProvinceId(original.getProvinceId());
                neo.setProvedId(original.getProvedId());
                neo.setTerritoireId(original.getTerritoireId());
                neo.setAdresseEtablissement(original.getAdresseEtablissement());
                neo.setTelephoneEtablissement(original.getTelephoneEtablissement());
                neo.setNomChefEtablissement(original.getNomChefEtablissement());
                // 1–1 si requis chez toi
                neo.setInformationsGenerale(original.getInformationsGenerale());
                neo.setLocalisationAdministrative(original.getLocalisationAdministrative());
                neo.setLocalisationScolaire(original.getLocalisationScolaire());
                neo.setReferenceJuridique(original.getReferenceJuridique());

                try {
                        neo.persistAndFlush();
                        return neo;
                } catch (Exception e) {
                        if (isUniqueViolation(e)) {
                                // Course: quelqu’un a créé la même variante juste avant.
                                return Etablissement.find(
                                                "libelle = ?1 and typeEnseignement = ?2 and anneeId = ?3 and sousProvedId = ?4",
                                                original.getNomEtablissement(), formType, original.getAnneeId(),
                                                original.getSousProvedId()).firstResult();

                        }
                        throw e;
                }
        }

        @POST
        @Consumes(MediaType.APPLICATION_JSON)
        @Produces(MediaType.APPLICATION_JSON)
        @Transactional
        public Response createForm(Map<String, Object> payload) {
                try {
                        LOG.infof("📍 Endpoint appelé: POST /createForm");
                        LOG.infof("📥 Données reçues: %s", new ObjectMapper().writeValueAsString(payload));
                        Map<String, Object> formulaire = (Map<String, Object>) payload.get("formulaire");

                        Long etabId = getLongValue(payload, "etablissement_id");
                        if (etabId == null) {
                                return Response.status(Response.Status.BAD_REQUEST)
                                                .entity(Map.of("success", false, "message",
                                                                "Le champ 'etablissement_id' est requis.",
                                                                "errors", List.of("etablissement_id manquant")))
                                                .build();
                        }

                        // Charger l’original
                        Etablissement original = Etablissement.findById(etabId);
                        if (original == null) {
                                return Response.status(Response.Status.BAD_REQUEST)
                                                .entity(Map.of("success", false, "message",
                                                                "Établissement introuvable.",
                                                                "errors",
                                                                List.of("Aucun établissement avec id=" + etabId)))
                                                .build();
                        }

                        // Normaliser et valider le type
                        String formType = normalizeType(payload.get("type")); // -> ST1/ST2/ST3
                        if (formType == null || !ALLOWED_TYPES.contains(formType)) {
                                return Response.status(Response.Status.BAD_REQUEST)
                                                .entity(Map.of("success", false,
                                                                "message",
                                                                "Type de formulaire invalide. Attendu: ST1, ST2 ou ST3.",
                                                                "errors", List.of("type=" + payload.get("type"))))
                                                .build();
                        }

                        // === (1) TROUVER OU CRÉER l’établissement variante par CLÉ BUSINESS ===
                        // Clé business = (libelle, typeEnseignement, anneeId, sousProvedId)
                        String nom = original.getNomEtablissement(); // -> libelle
                        // 0) Récupérer l'année demandée (payload) ou fallback sur l'original
                        Long payloadAnnee = getLongValue(payload, "idannee"); // <<--- NOUVEAU
                        Long annee = (payloadAnnee != null) ? payloadAnnee : original.getAnneeId(); // <<--- NOUVEAU
                        Long sp = original.getSousProvedId();

                        long t0 = System.nanoTime();

                LOG.infof("🔎 Recherche établissement [libelle=%s, type=%s, anneeId=%s, sousProvedId=%s]",
                                nom, formType, annee, sp);

                Etablissement cible = Etablissement.find(
                                "libelle = ?1 and typeEnseignement = ?2 and anneeId = ?3 and sousProvedId = ?4",
                                nom, formType, annee, sp).firstResult();


                if (cible == null) {
                        LOG.warn("Aucun établissement trouvé pour les critères donnés !");
                        // Créer la variante (en copiant les champs utiles)
                        Etablissement neo = new Etablissement();
                        neo.setNomEtablissement(nom); // libelle
                        neo.setTypeEnseignement(formType); // MAJ
                        neo.setAnneeId(annee);
                        neo.setSousProvedId(sp);
                        neo.setProvinceId(original.getProvinceId());
                        neo.setProvedId(original.getProvedId());
                        neo.setTerritoireId(original.getTerritoireId());
                        neo.setAdresseEtablissement(original.getAdresseEtablissement());
                        neo.setTelephoneEtablissement(original.getTelephoneEtablissement());
                        neo.setNomChefEtablissement(original.getNomChefEtablissement());
                        neo.setInformationsGenerale(original.getInformationsGenerale());
                        neo.setLocalisationAdministrative(original.getLocalisationAdministrative());
                        neo.setLocalisationScolaire(original.getLocalisationScolaire());
                        neo.setReferenceJuridique(original.getReferenceJuridique());
                        try {
                                neo.persistAndFlush();
                                cible = neo;
                        } catch (Exception e) {
                                if (isUniqueViolation(e)) {
                                        // Course: quelqu’un l’a créée juste avant -> relire
                                        cible = Etablissement.find(
                                                        "libelle = ?1 and typeEnseignement = ?2 and anneeId = ?3 and sousProvedId = ?4",
                                                        nom, formType, annee, sp).firstResult();
                                } else {
                                        throw e;
                                }
                        }
                }

                LOG.infof("✅ Établissement trouvé: id=%d, libelle=%s, type=%s, anneeId=%d, sousProvedId=%d, provinceId=%s, provedId=%s, territoireId=%s",
                                cible.id,
                                cible.getNomEtablissement(),
                                cible.getTypeEnseignement(),
                                cible.getAnneeId(),
                                cible.getSousProvedId(),
                                String.valueOf(cible.getProvinceId()),
                                String.valueOf(cible.getProvedId()),
                                String.valueOf(cible.getTerritoireId()));


                LOG.debugf("⏱️ Lookup durée = %d ms", (System.nanoTime() - t0) / 1_000_000);

                // === (2) Vérifier l’existence du FORMULAIRE par la même CLÉ BUSINESS ===
                // On JOINT sur Etablissement pour détecter un formulaire existant
                FormSt deja = FormSt.find(
                                "select f from FormSt f join f.etablissement e " +
                                                "where e.libelle = ?1 and f.type = ?2 and f.idannee = ?3 and e.sousProvedId = ?4",
                                nom, formType, annee, sp).firstResult();
                if (deja != null) {
                        // On met à jour le formulaire existant au lieu de renvoyer un 409
                        LOG.infof("⚠️ Formulaire existant trouvé (id=%d), mise à jour en cours...", deja.id);
                        return updateForm(deja.id, payload);
                }
                // if (deja != null) {
                // // Renvoyer 409 mais inclure l’ID de la variante créée/trouvée
                // var data = Map.of(
                // "formulaireId", deja.id,
                // "typeEnseignement", deja.getType(),
                // "etablissement", Map.of(
                // "id", cible.getId(),
                // "nom", cible.getNomEtablissement(),
                // "typeEnseignement", cible.getTypeEnseignement(),
                // "provinceId", cible.getProvinceId(),
                // "provedId", cible.getProvedId(),
                // "sousProvedId", cible.getSousProvedId()),
                // "createdAt", deja.getCreatedAt(),
                // "updatedAt", deja.getUpdatedAt());
                // return Response.status(Response.Status.CONFLICT)
                // .entity(Map.of("success", false,
                // "message",
                // "Le formulaire existe déjà pour cet établissement (clé business) et cette
                // année.",
                // "data", data))
                // .build();
                // }

                // === (3) Créer le FORMULAIRE (rattachement à la variante 'cible') ===
                FormSt form = new FormSt();
                form.setType(formType);
                form.setDate((String) payload.get("date"));
                form.setEtablissement(cible);
                form.setEtablissementId(cible.getId()); // si la colonne existe encore
                form.setNomEtab(cible.getNomEtablissement());
                form.setIdannee(cible.getAnneeId());
                form.setProvinceId(cible.getProvinceId());
                form.setProvedId(cible.getProvedId());
                form.setSousProvedId(cible.getSousProvedId());
                try {
                        form.setResponded(true);
                        form.touch();
                        form.persistAndFlush();

                } catch (Exception e) {
                        if (isUniqueViolation(e)) {
                                // Course: relire et renvoyer 409
                                FormSt f2 = FormSt.find(
                                                "select f from FormSt f join f.etablissement e " +
                                                                "where e.libelle = ?1 and f.type = ?2 and f.idannee = ?3 and e.sousProvedId = ?4",
                                                nom, formType, annee, sp).firstResult();
                                var data = Map.of(
                                                "formulaireId", f2.id,
                                                "typeEnseignement", f2.getType(),
                                                "etablissement", Map.of(
                                                                "id", cible.getId(),
                                                                "nom", cible.getNomEtablissement(),
                                                                "typeEnseignement", cible.getTypeEnseignement(),
                                                                "provinceId", cible.getProvinceId(),
                                                                "provedId", cible.getProvedId(),
                                                                "sousProvedId", cible.getSousProvedId()),
                                                "createdAt", f2.getCreatedAt(),
                                                "updatedAt", f2.getUpdatedAt());
                                return Response.status(Response.Status.CONFLICT)
                                                .entity(Map.of("success", false,
                                                                "message",
                                                                "Le formulaire existe déjà pour cet établissement et cette année.",
                                                                "data", data))
                                                .build();
                        }
                        throw e;
                }

                // Sauvegardes communes + spécifiques
                communService.saveInfosGenerales(form, formulaire);
                communService.saveLocalisationAdministrative(form, formulaire);
                communService.saveLocalisationScolaire(form, formulaire);
                communService.saveReferenceJuridique(form, formulaire);
                communService.saveReglementVigueur(form, formulaire);
                communService.saveSanteSexuelle(form, formulaire);
                communService.saveVihSida(form, formulaire);
                communService.saveViolences(form, formulaire);
                communService.saveStatistiquesEnseignants(form, formulaire);
                communService.saveEducationEnvironnementale(form, formulaire);
                communService.saveSensibilisationAbus(form, formulaire);
                communService.saveInfoPersonnel(form, formulaire);
                communService.saveCelluleOrientation(form, formulaire);
                communService.savePersonnel(form, formulaire);
                communService.saveInventaireBanc(form, formulaire);

                switch (formType) {
                        case "ST1" -> st1Service.saveSt1SpecificFieldspublic(form, formulaire);
                        case "ST2" -> st2Service.saveSt2SpecificFieldspublic(form, formulaire);
                        case "ST3" -> st3Service.saveSt3SpecificFieldspublic(form, formulaire);
                }

                URI location = URI.create("/api/forms/" + form.id);
                var data = Map.of(
                                "formulaireId", form.id,
                                "typeEnseignement", form.getType(),
                                "etablissement", Map.of(
                                                "id", cible.getId(),
                                                "nom", cible.getNomEtablissement(),
                                                "typeEnseignement", cible.getTypeEnseignement(),
                                                "provinceId", cible.getProvinceId(),
                                                "provedId", cible.getProvedId(),
                                                "sousProvedId", cible.getSousProvedId()),
                                "createdAt", form.getCreatedAt(),
                                "updatedAt", form.getUpdatedAt());

                formEventPublisher.publishFormCreated(form);
                return Response.created(location)
                                .entity(Map.of("success", true, "message", "Formulaire créé avec succès.", "data",
                                                data))
                                .build();

        } catch (Exception e) {
                return Response.status(Response.Status.BAD_REQUEST)
                                .entity(Map.of("success", false,
                                                "message", "Erreur lors du traitement du formulaire.",
                                                "errors", List.of(e.getMessage())))
                                .build();
        }
}


// Méthodes utilitaires
private Long getLongValue(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
                System.err.println("Champ manquant ou null : " + key);
                return 0L;
        }
        if (value instanceof Number) {
                return ((Number) value).longValue();
        }
        if (value instanceof String) {
                try {
                        return Long.parseLong((String) value);
                } catch (NumberFormatException e) {
                        System.err.println("Erreur de conversion Long pour : " + key);
                }
        }
        return 0L;
}

@PUT
@Path("/{id}")
@Transactional
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response updateForm(@PathParam("id") Long id, Map<String, Object> payload) {
        try {
                LOG.infof("📍 Endpoint appelé: PUT /updateForm");
                // LOG.infof("📥 Données reçues: %s", new
                // ObjectMapper().writeValueAsString(payload));

                // 📥 Sauvegarde brute dans le dossier uploads

                // String baseDir = System.getProperty("user.dir"); // racine du projet
                // ExcelExportUtil.savePayloadToExcel(payload, baseDir + "/uploads");

                // 📥 Sauvegarde brute dans le dossier uploads
                String baseDir = System.getProperty("user.dir"); // racine du projet
                String uploadsPath = baseDir + "/uploads";
                LOG.infof("📝 Tentative d'enregistrement du payload dans : %s", uploadsPath);

                try {
                        String savedFilePath = ExcelExportUtil.savePayloadToExcel(payload, uploadsPath);
                        LOG.infof("✅ Payload sauvegardé dans le fichier : %s", savedFilePath);
                } catch (Exception e) {
                        LOG.errorf("❌ Erreur lors de la sauvegarde Excel : %s", e.getMessage(), e);
                }

                FormSt form = FormSt.findById(id);
                if (form == null) {
                        return Response.status(Response.Status.NOT_FOUND).build();
                }

                // Optionnel : si le body contient un "id", tu peux vérifier la cohérence
                Object idInPayload = payload.get("id");
                if (idInPayload != null && !id.toString().equals(String.valueOf(idInPayload))) {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("L'id du chemin et l'id du body ne correspondent pas.").build();
                }

                Map<String, Object> formulaire = (Map<String, Object>) payload.get("formulaire");

                // Mettre à jour les champs simples
                if (payload.containsKey("type"))
                        form.setType((String) payload.get("type"));
                if (payload.containsKey("date"))
                        form.setDate((String) payload.get("date"));
                if (payload.containsKey("nomEtab"))
                        form.setNomEtab((String) payload.get("nomEtab"));

                // if (payload.containsKey("idUtilisateur"))
                // form.setIdUtilisateur(getLongValue(payload, "idUtilisateur"));

                        if (payload.containsKey("idannee"))
                                form.setIdannee(getLongValue(payload, "idannee"));

                        if (payload.containsKey("provinceId"))
                                form.setProvinceId(getLongValue(payload, "provinceId"));

                        if (payload.containsKey("provedId"))
                                form.setProvedId(getLongValue(payload, "provedId"));

                        if (payload.containsKey("sousProvedId"))
                                form.setSousProvedId(getLongValue(payload, "sousProvedId"));

                        // ⚠️ Mettre à jour la FK et la relation si etablissement_id change
                        if (payload.containsKey("etablissement_id")) {
                                Long etabId = getLongValue(payload, "etablissement_id");
                                if (etabId == null) {
                                        return Response.status(Response.Status.BAD_REQUEST)
                                                        .entity("etablissement_id ne peut pas être null").build();
                                }
                                Etablissement etab = Etablissement.findById(etabId);
                                if (etab == null) {
                                        return Response.status(Response.Status.BAD_REQUEST)
                                                        .entity("Établissement introuvable: " + etabId).build();
                                }
                                form.setEtablissementId(etabId);
                                // form.setEtablissement(etab); // met à jour la colonne
                                // formulaires.etablissement_id
                        }

                        // Mettre à jour les entités liées (vérifie que 'formulaire' n'est pas null)
                        if (formulaire != null) {
                                communService.updateInfosGenerales(form, formulaire);
                                communService.updateLocalisationAdministrative(form, formulaire);
                                communService.updateLocalisationScolaire(form, formulaire);
                                communService.updateReferenceJuridique(form, formulaire);
                                communService.updateReglementVigueur(form, formulaire);
                                communService.updateSanteSexuelle(form, formulaire);
                                communService.updateVihSida(form, formulaire);
                                communService.updateViolences(form, formulaire);
                                communService.updateStatistiquesEnseignants(form, formulaire);
                                communService.updateEducationEnvironnementale(form, formulaire);
                                communService.updateSensibilisationAbus(form, formulaire);
                                communService.updateInfoPersonnel(form, formulaire);
                                communService.updateCelluleOrientation(form, formulaire);
                                communService.updateInventaireBanc(form, formulaire);
                                communService.updatePersonnel(form, formulaire);

                                // Spécifique au type effectif (nouveau ou existant)
                                String effectiveType = (form.getType() != null) ? form.getType().toLowerCase() : "";
                                switch (effectiveType) {
                                        case "st1" -> st1Service.updateSt1SpecificFieldspublic(form, formulaire);
                                        case "st2" -> st2Service.updateSt2SpecificFieldspublic(form, formulaire);
                                        case "st3" -> st3Service.updateSt3SpecificFieldspublic(form, formulaire);
                                        default -> {
                                                return Response.status(Response.Status.BAD_REQUEST)
                                                                .entity("Type de formulaire invalide : "
                                                                                + effectiveType)
                                                                .build();
                                        }
                                }
                        }

                        // Si tu veux forcer l’écriture maintenant
                        // Panache.getEntityManager().flush();
                        // Sauvegarder explicitement l'entité pour déclencher les callbacks
                        // form.persistAndFlush();
                        form.setResponded(true);
                        form.touch();

                        // Publier l’évènement (si ton observer est @ObservesAsync, il ne bloquera pas)
                        formEventPublisher.publishFormUpdated(form);

                        // ⚠️ renvoie un DTO/Map, pas l'entité (évite LAZY)
                        Map<String, Object> resp = new java.util.HashMap<>();
                        resp.put("id", form.id);
                        resp.put("type", form.getType());
                        resp.put("date", form.getDate());
                        resp.put("nomEtab", form.getNomEtab());
                        resp.put("etablissement_id", form.getEtablissementId());
                        resp.put("idUtilisateur", form.getIdUtilisateur());
                        resp.put("idannee", form.getIdannee());
                        resp.put("provinceId", form.getProvinceId());
                        resp.put("provedId", form.getProvedId());
                        resp.put("sousProvedId", form.getSousProvedId());
                        resp.put("updatedAt", form.getUpdatedAt());

                        return Response.ok(resp).build();

                } catch (Exception e) {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("Erreur lors de la mise à jour du formulaire: " + e.getMessage())
                                        .build();
                }
        }

        @PUT
        @Path("/{id}/partial")
        @Transactional
        public Response partialUpdateForm(
                        @PathParam("id") Long id,
                        @QueryParam("section") String section,
                        Map<String, Object> data) {

                try {
                        FormSt form = FormSt.findById(id);
                        if (form == null) {
                                return Response.status(Response.Status.NOT_FOUND).build();
                        }

                        switch (section.toLowerCase()) {
                                case "infos-generales" ->
                                        communService.updateInfosGenerales(form, data);
                                case "localisation-administrative" ->
                                        communService.updateLocalisationAdministrative(form, data);
                                case "localisation-scolaire" ->
                                        communService.updateLocalisationScolaire(form, data);
                                case "reference-juridique" ->
                                        communService.updateReferenceJuridique(form, data);
                                case "reglement-vigueur" ->
                                        communService.updateReglementVigueur(form, data);
                                case "sante-sexuelle" ->
                                        communService.updateSanteSexuelle(form, data);
                                case "vih-sida" ->
                                        communService.updateVihSida(form, data);
                                case "violences" ->
                                        communService.updateViolences(form, data);
                                case "statistiques-enseignants" ->
                                        communService.updateStatistiquesEnseignants(form, data);
                                case "education-environnementale" ->
                                        communService.updateEducationEnvironnementale(form, data);
                                case "sensibilisation-abus" ->
                                        communService.updateSensibilisationAbus(form, data);
                                case "info-personnel" ->
                                        communService.updateInfoPersonnel(form, data);
                                case "cellule-orientation" ->
                                        communService.updateCelluleOrientation(form, data);
                                case "inventaire-banc" ->
                                        communService.updateInventaireBanc(form, data);
                                case "personnel" ->
                                        communService.updatePersonnel(form, data);
                                case "st1-fields" ->
                                        st1Service.updateSt1SpecificFieldspublic(form, data);
                                case "st2-fields" ->
                                        st2Service.updateSt2SpecificFieldspublic(form, data);
                                case "st3-fields" ->
                                        st3Service.updateSt3SpecificFieldspublic(form, data);
                                default -> {
                                        return Response.status(Response.Status.BAD_REQUEST)
                                                        .entity("Section invalide : " + section)
                                                        .build();
                                }
                        }

                        return Response.ok().build();

                } catch (Exception e) {
                        return Response.status(Response.Status.BAD_REQUEST)
                                        .entity("Erreur lors de la mise à jour partielle: " + e.getMessage())
                                        .build();
                }
        }

        // Endpoint pour valider/invalider un formulaire
        @PUT
        @Path("/{id}/validate")
        @Transactional
        public Response validateForm(
                        @PathParam("id") Long id,
                        @QueryParam("validated") @DefaultValue("true") boolean validated,
                        @QueryParam("supervisorId") Long supervisorId) {

                FormSt form = FormSt.findById(id);
                if (form == null) {
                        return Response.status(Response.Status.NOT_FOUND).build();
                }

                form.setValidated(validated);
                form.setValidatedBy(validated ? supervisorId : null);

                return Response.ok(form).build();
        }

        // Endpoint pour lister les formulaires non validés avec le nom de l'encodeur
        @GET
        @Path("/unvalidated")
        public Response getUnvalidatedForms(
                        @QueryParam("page") @DefaultValue("0") int page,
                        @QueryParam("size") @DefaultValue("10") int size) {

                // Liste des formulaires non validés
                List<FormSt> unvalidatedForms = FormSt.find("validated = false")
                                .page(Page.of(page, size))
                                .list();

                // Pour chaque formulaire, récupérer le nom de l'utilisateur qui l'a créé
                List<Map<String, Object>> response = unvalidatedForms.stream()
                                .map(form -> {
                                        Map<String, Object> item = new HashMap<>();
                                        item.put("form", form);

                                        if (form.getIdUtilisateur() != null) {
                                                User user = User.findById(form.getIdUtilisateur());
                                                if (user != null) {
                                                        item.put("encoderName",
                                                                        user.getName() + " " + user.getFirstName());
                                                } else {
                                                        item.put("encoderName", "Utilisateur inconnu");
                                                }
                                        } else {
                                                item.put("encoderName", "Aucun utilisateur associé");
                                        }

                                        return item;
                                })
                                .collect(Collectors.toList());

                // Pagination info
                long totalCount = FormSt.count("validated = false");
                int totalPages = (int) Math.ceil((double) totalCount / size);

                Map<String, Object> finalResponse = new HashMap<>();
                finalResponse.put("content", response);
                finalResponse.put("page", page);
                finalResponse.put("size", size);
                finalResponse.put("totalElements", totalCount);
                finalResponse.put("totalPages", totalPages);

                return Response.ok(finalResponse).build();
        }

}
