package org.epstesige.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import org.epstesige.models.*;
import org.epstesige.models.commun.*;
import org.epstesige.models.st_1.*;
import org.epstesige.models.st_2.*;
import org.epstesige.models.st_3.*;
import org.epstesige.repository.FormStRepository;
import org.jboss.logging.Logger;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;

@ApplicationScoped
public class FormEnsureService {
    private static final Logger LOG = Logger.getLogger(FormEnsureService.class);

    @Inject
    FormStRepository repo;


    /**
     * Récupère les informations de localisation et le nom de l'établissement à
     * partir de son ID.
     * 
     * @param etablissement_id ID de l'établissement
     * @return Map contenant provinceId, provedId, sousProvedId et nomEtab
     */
    public Map<String, Object> getEtablissementInfos(Long etablissement_id) {
        if (etablissement_id == null) {
            LOG.warn("getEtablissementInfos: etablissement_id est null");
            return Map.of(
                    "provinceId", null,
                    "provedId", null,
                    "sousProvedId", null,
                    "nomEtab", null);
        }

        // Récupérer l'établissement depuis la base de données
        // (suppose que vous avez un repository ou une méthode pour faire cela)
        Etablissement etablissement = Etablissement.findById(etablissement_id);

        if (etablissement == null) {
            LOG.warnf("getEtablissementInfos: Aucun établissement trouvé pour id=%s", etablissement_id);
            return Map.of(
                    "provinceId", null,
                    "provedId", null,
                    "sousProvedId", null,
                    "nomEtab", null);
        }

        // Retourner les informations souhaitées
        return Map.of(
                "provinceId", etablissement.getProvinceId(),
                "provedId", etablissement.getProvedId(),
                "sousProvedId", etablissement.getSousProvedId(),
                "nomEtab", etablissement.getNomEtablissement());
    }

    // @Transactional(Transactional.TxType.REQUIRES_NEW)
    @Transactional
    public FormSt ensureFormTx(
            String type,
                    Long idannee,
            Long sousProvedId,
            Long provedId,
            Long provinceId,
            Long etablissement_id) {

        String normalizedType = type.toUpperCase(Locale.ROOT);
        LOG.infof("ensureFormTx: type=%s, idannee=%s, sousProvedId=%s, provedId=%s, provinceId=%s, etablissement_id=%s",
                normalizedType, idannee, sousProvedId, provedId, provinceId, etablissement_id);
        // Récupérer les infos de l'établissement si etablissement_id est fourni
        Map<String, Object> etablissementInfos = getEtablissementInfos(etablissement_id);
        if (provinceId == null)
            provinceId = (Long) etablissementInfos.get("provinceId");
        if (provedId == null)
            provedId = (Long) etablissementInfos.get("provedId");
        String nomEtab = (String) etablissementInfos.get("nomEtab");

        // Idempotent: relit si déjà présent

                // repo.find("upper(type) = ?1 and idannee = ?2 and sousProvedId = ?3 and
        // etablissement_id = ?4",
        // normalizedType, idannee, sousProvedId,
        // etablissement_id).firstResultOptional();
        var existing = repo.find("upper(type) = ?1 and idannee = ?2 and sousProvedId = ?3 and etablissement.id = ?4",
                normalizedType, idannee, sousProvedId, etablissement_id).firstResultOptional();


        if (existing.isPresent()) {
            LOG.infof("Formulaire existant trouvé: id=%s, etablissement_id=%s", existing.get().getId(),
                    existing.get().getEtablissementId());
            return existing.get();
        }

        try {
            FormSt f = new FormSt();
            f.setType(normalizedType);
            f.setIdannee(idannee);
            f.setSousProvedId(sousProvedId);
            f.setProvedId(provedId);
            f.setProvinceId(provinceId);
            f.setEtablissementId(etablissement_id);
    f.setNomEtab(nomEtab);
    LOG.infof("Avant persistance: etablissement_id=%s", f.getEtablissementId());

            // OneToOne communs (toujours présents)
            initCommonOneToOnes(f);

            switch (normalizedType) {
                case "ST1" -> initST1(f);
                case "ST2" -> initST2(f);
                case "ST3" -> initST3(f);
                default -> throw new IllegalArgumentException("Type inconnu: " + type);
            }

            repo.persist(f);
            repo.flush(); // Force l'écriture en base de données
            LOG.infof("Après persistance: id=%s, etablissement_id=%s", f.getId(), f.getEtablissementId());
            return f;
        } catch (PersistenceException e) {
            LOG.errorf("Erreur lors de la persistance du formulaire: %s", e.getMessage());
            var foundAfterError = repo
                    .find("upper(type) = ?1 and idannee = ?2 and sousProvedId = ?3 and etablissement_id = ?4",
                            normalizedType, idannee, sousProvedId, etablissement_id)
                    .firstResultOptional();
            if (foundAfterError.isPresent()) {
                LOG.infof("Formulaire trouvé après erreur: id=%s, etablissement_id=%s", foundAfterError.get().getId(),
                        foundAfterError.get().getEtablissementId());
            } else {
                LOG.infof("Aucun formulaire trouvé après erreur.");
            }
            return foundAfterError.orElse(null);
        }
    }

    public FormSt reloadForm(Long id) {
        LOG.infof("Rechargement du formulaire avec id=%s", id);
        return repo.findFullByIdWithRelations(id)
                .orElseThrow(() -> new IllegalStateException("Formulaire introuvable après persistance"));
    }


    private void initCommonOneToOnes(FormSt f) {
        if (f.getInformationsGenerale() == null) {
            InformationsGenerale v = new InformationsGenerale();
            v.setFormSt(f); f.setInformationsGenerale(v);
        }
        if (f.getLocalisationAdministrative() == null) {
            LocalisationAdministrative v = new LocalisationAdministrative();
            v.setFormSt(f); f.setLocalisationAdministrative(v);
        }
        if (f.getLocalisationScolaire() == null) {
            LocalisationScolaire v = new LocalisationScolaire();
            v.setFormSt(f); f.setLocalisationScolaire(v);
        }
        if (f.getReferenceJuridique() == null) {
            ReferenceJuridique v = new ReferenceJuridique();
            v.setFormSt(f); f.setReferenceJuridique(v);
        }
        if (f.getReglementVigueur() == null) {
            ReglementVigueur v = new ReglementVigueur();
            v.setFormSt(f); f.setReglementVigueur(v);
        }
        if (f.getSanteSexuelle() == null) {
            SanteSexuelleReproductive v = new SanteSexuelleReproductive();
            v.setFormSt(f); f.setSanteSexuelle(v);
        }
        if (f.getVihSida() == null) {
            VihSida v = new VihSida();
            v.setFormSt(f); f.setVihSida(v);
        }
        if (f.getViolences() == null) {
            Violences v = new Violences();
            v.setFormSt(f); f.setViolences(v);
        }
        if (f.getStatistiquesEnseignants() == null) {
            StatistiqueEnseignantsForme v = new StatistiqueEnseignantsForme();
            v.setFormSt(f); f.setStatistiquesEnseignants(v);
        }
        if (f.getEducationEnvironnementale() == null) {
            EducationEnvironnementale v = new EducationEnvironnementale();
            v.setFormSt(f); f.setEducationEnvironnementale(v);
        }
        if (f.getSensibilisationAbus() == null) {
            SensibilisationContreAbus v = new SensibilisationContreAbus();
            v.setFormSt(f); f.setSensibilisationAbus(v);
        }
        if (f.getInfoPersonnel() == null) {
            InformationRelativePersonnel v = new InformationRelativePersonnel();
            v.setFormSt(f); f.setInfoPersonnel(v);
        }
        if (f.getCelluleOrientation() == null) {
            CelluleOrientationFormation v = new CelluleOrientationFormation();
            v.setFormSt(f); f.setCelluleOrientation(v);
        }
        if (f.getPersonnel() == null) {
            PersonnelEnseignant v = new PersonnelEnseignant();
            v.setFormSt(f); f.setPersonnel(v);
        }
        if (f.getInventaireBanc() == null) {
            InventaireBanc v = new InventaireBanc();
            v.setFormSt(f); f.setInventaireBanc(v);
        }
    }

    private void initST1(FormSt f) {
        if (f.getEnseignantST1() == null) { var v = new Enseignant(); v.setFormSt(f); f.setEnseignantST1(v); }
        if (f.getInfrastructureST1() == null) { var v = new Infrastructure(); v.setFormSt(f); f.setInfrastructureST1(v); }
        if (f.getEffectifsParAgeST1() == null) { var v = new EffectifsParAge(); v.setFormSt(f); f.setEffectifsParAgeST1(v); }
        if (f.getGroupesSpecifiquesST1() == null) { var v = new GroupesSpecifiques(); v.setFormSt(f); f.setGroupesSpecifiquesST1(v); }
        if (f.getLocauxST1() == null) { var v = new Locaux(); v.setFormSt(f); f.setLocauxST1(v); }
        if (f.getManuelsEnfantsST1() == null) { var v = new ManuelsEnfants(); v.setFormSt(f); f.setManuelsEnfantsST1(v); }
        if (f.getPersonnelAdministratifST1() == null) { var v = new PersonnelAdministratif(); v.setFormSt(f); f.setPersonnelAdministratifST1(v); }
        if (f.getGuidesEducateursST1() == null) { var v = new GuidesEducateurs(); v.setFormSt(f); f.setGuidesEducateursST1(v); }
    }

    private void initST2(FormSt f) {
        if (f.getClassesAutoriseesEtOrganiseesST2() == null) { var v = new ClassesAutoriseesEtOrganisees(); v.setFormSt(f); f.setClassesAutoriseesEtOrganiseesST2(v); }
        if (f.getManuelsDisponiblesST2() == null) { var v = new ManuelsDisponibles(); v.setFormSt(f); f.setManuelsDisponiblesST2(v); }
        if (f.getGuidesPedagogiquesDisponiblesST2() == null) { var v = new GuidesPedagogiquesDisponibles(); v.setFormSt(f); f.setGuidesPedagogiquesDisponiblesST2(v); }
        if (f.getPersonnelAdministratifEtOuvrierST2() == null) { var v = new PersonnelAdministratifEtOuvrier(); v.setFormSt(f); f.setPersonnelAdministratifEtOuvrierST2(v); }
        if (f.getEtatDesLocauxST2() == null) { var v = new EtatDesLocaux(); v.setFormSt(f); f.setEtatDesLocauxST2(v); }
        if (f.getEtatDesLocauxSpecifiquesST2() == null) { var v = new EtatDesLocauxSpecifiques(); v.setFormSt(f); f.setEtatDesLocauxSpecifiquesST2(v); }
        if (f.getEnvironnementEtDeveloppementST2() == null) { var v = new EnvironnementEtDeveloppement(); v.setFormSt(f); f.setEnvironnementEtDeveloppementST2(v); }
        if (f.getResultatsENAFEPSanteST2() == null) { var v = new ResultatsENAFEPSante(); v.setFormSt(f); f.setResultatsENAFEPSanteST2(v); }
        if (f.getRepartitionReleveST2() == null) { var v = new RepartitionReleve(); v.setFormSt(f); f.setRepartitionReleveST2(v); }
        if (f.getRepartitionEnseignantsEligiblesST2() == null) { var v = new RepartitionEnseignantsEligibles(); v.setFormSt(f); f.setRepartitionEnseignantsEligiblesST2(v); }
        if (f.getEffectifsPreprimaireST2() == null) { var v = new EffectifsPreprimaire(); v.setFormSt(f); f.setEffectifsPreprimaireST2(v); }
        if (f.getEffectifsPremiereST2() == null) { var v = new EffectifsPremiere(); v.setFormSt(f); f.setEffectifsPremiereST2(v); }
        if (f.getEffectifsDeuxiemeST2() == null) { var v = new EffectifsDeuxieme(); v.setFormSt(f); f.setEffectifsDeuxiemeST2(v); }
        if (f.getEffectifsTroisiemeST2() == null) { var v = new EffectifsTroisieme(); v.setFormSt(f); f.setEffectifsTroisiemeST2(v); }
        if (f.getEffectifsQuatriemeST2() == null) { var v = new EffectifsQuatrieme(); v.setFormSt(f); f.setEffectifsQuatriemeST2(v); }
        if (f.getEffectifsCinquiemeST2() == null) { var v = new EffectifsCinquieme(); v.setFormSt(f); f.setEffectifsCinquiemeST2(v); }
        if (f.getEffectifsSixiemeST2() == null) { var v = new EffectifsSixieme(); v.setFormSt(f); f.setEffectifsSixiemeST2(v); }
        if (f.getEquipementsAteliersOuLaboratoiresST2() == null) f.setEquipementsAteliersOuLaboratoiresST2(new ArrayList<>());
        if (f.getRepartitionAffectationNiveauST2() == null)       f.setRepartitionAffectationNiveauST2(new ArrayList<>());
    }

    private void initST3(FormSt f) {
        if (f.getDisponibiliteProgrammeNationalST3() == null) { var v = new DisponibiliteProgrammeNational(); v.setFormSt(f); f.setDisponibiliteProgrammeNationalST3(v); }
        if (f.getDocumentationST3() == null) { var v = new Documentation(); v.setFormSt(f); f.setDocumentationST3(v); }
        if (f.getDualInputSectionST3() == null) { var v = new DualInputSection(); v.setFormSt(f); f.setDualInputSectionST3(v); }
        if (f.getFormationST3() == null) { var v = new Formation(); v.setFormSt(f); f.setFormationST3(v); }
        if (f.getInfrastructureActivitesST3() == null) { var v = new InfrastructureActivites(); v.setFormSt(f); f.setInfrastructureActivitesST3(v); }
        if (f.getManuelDisponibleNiveauST3() == null) { var v = new ManuelDisponibleNiveau(); v.setFormSt(f); f.setManuelDisponibleNiveauST3(v); }
        if (f.getNombreLocauxCaracteristiqueEtatMurST3() == null) { var v = new NombreLocauxCaracteristiqueEtatMur(); v.setFormSt(f); f.setNombreLocauxCaracteristiqueEtatMurST3(v); }
        if (f.getNombreLocauxCaracteristiqueEtatNatureToilletteST3() == null) { var v = new NombreLocauxCaracteristiqueEtatNatureToillette(); v.setFormSt(f); f.setNombreLocauxCaracteristiqueEtatNatureToilletteST3(v); }
        if (f.getNoteSectionST3() == null) { var v = new NoteSection(); v.setFormSt(f); f.setNoteSectionST3(v); }
        if (f.getPersonnelEnseignantSexeQualificationST3() == null) { var v = new PersonnelEnseignantSexeQualification(); v.setFormSt(f); f.setPersonnelEnseignantSexeQualificationST3(v); }
        if (f.getRepartitionTempsFormationST3() == null) { var v = new RepartitionTempsFormation(); v.setFormSt(f); f.setRepartitionTempsFormationST3(v); }
        if (f.getReseauxEnvironnementST3() == null) { var v = new ReseauxEnvironnement(); v.setFormSt(f); f.setReseauxEnvironnementST3(v); }
        if (f.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3() == null) { var v = new EffectifEleveInscritSexeAnneeEtudeAgeRevolu(); v.setFormSt(f); f.setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(v); }
        if (f.getPersonnelAdministratifFonctionSexeST3() == null) { var v = new PersonnelAdministratifFonctionSexe(); v.setFormSt(f); f.setPersonnelAdministratifFonctionSexeST3(v); }

        if (f.getElevesST3() == null)                      f.setElevesST3(new ArrayList<>());
        if (f.getEnregistrementEquipementsST3() == null)   f.setEnregistrementEquipementsST3(new ArrayList<>());
        if (f.getEquipementsExistantsST3() == null)        f.setEquipementsExistantsST3(new ArrayList<>());
        if (f.getResultatsExamenEtatST3() == null)         f.setResultatsExamenEtatST3(new ArrayList<>());
        if (f.getResultatsJuryNationalST3() == null)       f.setResultatsJuryNationalST3(new ArrayList<>());
    }
}
