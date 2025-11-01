package org.epstesige.services.st3_service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.epstesige.dto.Form;
import org.epstesige.models.FormSt;
import org.epstesige.models.FormUtils;
import org.epstesige.models.st_2.*;
import org.epstesige.models.st_3.DisponibiliteProgrammeNational;
import org.epstesige.models.st_3.Documentation;
import org.epstesige.models.st_3.DualInputSection;
import org.epstesige.models.st_3.EffectifEleveInscritSexeAnneeEtudeAgeRevolu;
import org.epstesige.models.st_3.EffectifEleveTypeEnseignement;
import org.epstesige.models.st_3.EffectifParAgeEtSexe;
import org.epstesige.models.st_3.EffectifParCategorieParticuliere;
import org.epstesige.models.st_3.Eleve;
import org.epstesige.models.st_3.EnregistrementEquipement;
import org.epstesige.models.st_3.EquipementExistant;
import org.epstesige.models.st_3.Formation;
import org.epstesige.models.st_3.InfrastructureActivites;
import org.epstesige.models.st_3.ManuelDisponibleNiveau;
import org.epstesige.models.st_3.NombreLocauxCaracteristiqueEtatMur;
import org.epstesige.models.st_3.NombreLocauxCaracteristiqueEtatNatureToillette;
import org.epstesige.models.st_3.NoteSection;
import org.epstesige.models.st_3.PersonnelAdministratifFonctionSexe;
import org.epstesige.models.st_3.PersonnelEnseignantSexeQualification;
import org.epstesige.models.st_3.RepartitionTempsFormation;
import org.epstesige.models.st_3.ReseauxEnvironnement;
import org.epstesige.models.st_3.ResultatExamenEtat;
import org.epstesige.models.st_3.ResultatJuryNational;
import org.epstesige.repositories.st2_repo.*;
import org.epstesige.repositories.st3_repo.DisponibiliteProgrammeNationalRepository;
import org.epstesige.repositories.st3_repo.DocumentationRepository;
import org.epstesige.repositories.st3_repo.DualInputSectionRepository;
import org.epstesige.repositories.st3_repo.EffectifEleveInscritSexeAnneeEtudeAgeRevoluRepository;
import org.epstesige.repositories.st3_repo.EffectifEleveTypeEnseignementRepository;
import org.epstesige.repositories.st3_repo.EffectifParAgeEtSexeRepository;
import org.epstesige.repositories.st3_repo.EffectifParCategorieParticuliereRepository;
import org.epstesige.repositories.st3_repo.EleveRepository;
import org.epstesige.repositories.st3_repo.EnregistrementEquipementRepository;
import org.epstesige.repositories.st3_repo.EquipementExistantRepository;
import org.epstesige.repositories.st3_repo.FormationRepository;
import org.epstesige.repositories.st3_repo.InfrastructureActivitesRepository;
import org.epstesige.repositories.st3_repo.ManuelDisponibleNiveauRepository;
import org.epstesige.repositories.st3_repo.NombreLocauxCaracteristiqueEtatMurRepository;
import org.epstesige.repositories.st3_repo.NombreLocauxCaracteristiqueEtatNatureToilletteRepository;
import org.epstesige.repositories.st3_repo.NoteSectionRepository;
import org.epstesige.repositories.st3_repo.PersonnelAdministratifFonctionSexeRepository;
import org.epstesige.repositories.st3_repo.PersonnelEnseignantSexeQualificationRepository;
import org.epstesige.repositories.st3_repo.RepartitionTempsFormationRepository;
import org.epstesige.repositories.st3_repo.ReseauxEnvironnementRepository;
import org.epstesige.repositories.st3_repo.ResultatExamenEtatRepository;
import org.epstesige.repositories.st3_repo.ResultatJuryNationalRepository;
import org.epstesige.repository.FormStRepository;
import org.epstesige.services.AnnuaireUpdateService;
import org.hibernate.Hibernate;
import org.jboss.logging.Logger;

@ApplicationScoped
public class St3FormSaverService {
        private static final Logger LOG = Logger.getLogger(AnnuaireUpdateService.class);
        @Inject
        FormStRepository formStRepository;

    @Inject
    DisponibiliteProgrammeNationalRepository disponibiliteProgrammeNationalRepository;
    @Inject
    DocumentationRepository documentationRepository;
    @Inject
    DualInputSectionRepository dualInputSectionRepository;
    @Inject
    EleveRepository eleveRepository;
    @Inject
    EnregistrementEquipementRepository enregistrementEquipementRepository;
    @Inject
    EquipementExistantRepository equipementExistantRepository;
    @Inject
    FormationRepository formationRepository;
    @Inject
    InfrastructureActivitesRepository infrastructureActivitesRepository;
    @Inject
    ManuelDisponibleNiveauRepository manuelDisponibleNiveauRepository;
    @Inject
    NombreLocauxCaracteristiqueEtatNatureToilletteRepository nombreLocauxCaracteristiqueEtatNatureToilletteRepository;
    @Inject
    NoteSectionRepository noteSectionRepository;
    @Inject
    PersonnelEnseignantSexeQualificationRepository personnelEnseignantSexeQualificationRepository;
    @Inject
    RepartitionTempsFormationRepository repartitionTempsFormationRepository;
    @Inject
    ReseauxEnvironnementRepository reseauxEnvironnementRepository;
    @Inject
    ResultatExamenEtatRepository resultatExamenEtatRepository;
    @Inject
    ResultatJuryNationalRepository resultatJuryNationalRepository;
    @Inject
    EffectifParAgeEtSexeRepository effectifParAgeEtSexeRepository;
    @Inject
    EffectifParCategorieParticuliereRepository effectifParCategorieParticuliereRepository;
    @Inject
    EffectifEleveInscritSexeAnneeEtudeAgeRevoluRepository effectifElevesInscritRepository;
    @Inject
    PersonnelAdministratifFonctionSexeRepository personnelAdministratifFonctionSexeRepository;
    @Inject
    NombreLocauxCaracteristiqueEtatMurRepository nombreLocauxCaracteristiqueEtatMurRepository;
    @Inject
    EffectifEleveTypeEnseignementRepository effectifEleveTypeEnseignementRepository;

    public void saveSt3SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        saveDisponibiliteProgrammeNationalST3(formSt, formulaire);
        saveDocumentationST3(formSt, formulaire);
        saveDualInputSectionST3(formSt, formulaire);
        saveElevesST3(formSt, formulaire);
        saveEnregistrementEquipementsST3(formSt, formulaire);
        saveEquipementsExistantsST3(formSt, formulaire);
        saveFormationST3(formSt, formulaire);
        saveInfrastructureActivitesST3(formSt, formulaire);
        saveManuelDisponibleNiveauST3(formSt, formulaire);
        saveNombreLocauxCaracteristiqueEtatNatureToillette(formSt, formulaire);
        saveNoteSection(formSt, formulaire);
        savePersonnelEnseignantSexeQualification(formSt, formulaire);
        saveRepartitionTempsFormation(formSt, formulaire);
        saveReseauxEnvironnement(formSt, formulaire);
        saveResultatExamenEtat(formSt, formulaire);
        saveResultatJuryNational(formSt, formulaire);
        saveEffectifsElevesST3(formSt, formulaire);
        savePersonnelAdministratifFonctionSexeST3(formSt, formulaire);
        saveNombreLocauxCaracteristiqueEtatMurST3(formSt, formulaire);
        saveEffectifEleveTypeEnseignement(formSt, formulaire);
    }

    @Transactional
    public void initializeSt3SpecificFields(FormSt form) {

            // EffectifEleveInscritSexeAnneeEtudeAgeRevolu
            EffectifEleveInscritSexeAnneeEtudeAgeRevolu effectifEleveInscritSexeAnneeEtudeAgeRevolu = new EffectifEleveInscritSexeAnneeEtudeAgeRevolu();
            effectifEleveInscritSexeAnneeEtudeAgeRevolu.setFormSt(form);
            effectifElevesInscritRepository.persist(effectifEleveInscritSexeAnneeEtudeAgeRevolu);
            form.setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(effectifEleveInscritSexeAnneeEtudeAgeRevolu);

            // EffectifParAgeEtSexe
            EffectifParAgeEtSexe effectifParAgeEtSexe = new EffectifParAgeEtSexe();
            effectifParAgeEtSexe.setFormSt(form);
            effectifParAgeEtSexeRepository.persist(effectifParAgeEtSexe);
            form.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3().setEffectifParAgeEtSexe(effectifParAgeEtSexe);

            // EffectifParCategorieParticuliere
            EffectifParCategorieParticuliere effectifParCategorieParticuliere = new EffectifParCategorieParticuliere();
            effectifParCategorieParticuliere.setFormSt(form);
            effectifParCategorieParticuliereRepository.persist(effectifParCategorieParticuliere);
            form.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3()
                            .setEffectifParCategorieParticuliere(effectifParCategorieParticuliere);

        DisponibiliteProgrammeNational disponibilite = new DisponibiliteProgrammeNational();
        disponibilite.setFormSt(form);
        disponibiliteProgrammeNationalRepository.persist(disponibilite);
        form.setDisponibiliteProgrammeNationalST3(disponibilite);

        // Documentation
        Documentation documentation = new Documentation();
        documentation.setFormSt(form);
        documentationRepository.persist(documentation);
        form.setDocumentationST3(documentation);

        // DualInputSection
        DualInputSection dualInputSection = new DualInputSection();
        dualInputSection.setFormSt(form);
        dualInputSectionRepository.persist(dualInputSection);
        form.setDualInputSectionST3(dualInputSection);

        // // EffectifEleveInscritSexeAnneeEtudeAgeRevolu
        // EffectifEleveInscritSexeAnneeEtudeAgeRevolu
        // effectifEleveInscritSexeAnneeEtudeAgeRevolu = new
        // EffectifEleveInscritSexeAnneeEtudeAgeRevolu();
        // effectifEleveInscritSexeAnneeEtudeAgeRevolu.setFormSt(form);
        // effectifElevesInscritRepository.persist(effectifEleveInscritSexeAnneeEtudeAgeRevolu);
        // form.setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(effectifEleveInscritSexeAnneeEtudeAgeRevolu);

        // // EffectifParAgeEtSexe
        // EffectifParAgeEtSexe effectifParAgeEtSexe = new EffectifParAgeEtSexe();
        // effectifParAgeEtSexe.setFormSt(form);
        // effectifParAgeEtSexeRepository.persist(effectifParAgeEtSexe);
        // form.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3().setEffectifParAgeEtSexe(effectifParAgeEtSexe);

        // // EffectifParCategorieParticuliere
        // EffectifParCategorieParticuliere effectifParCategorieParticuliere = new
        // EffectifParCategorieParticuliere();
        // effectifParCategorieParticuliere.setFormSt(form);
        // effectifParCategorieParticuliereRepository.persist(effectifParCategorieParticuliere);
        // form.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3()
        // .setEffectifParCategorieParticuliere(effectifParCategorieParticuliere);

        // Eleve (liste vide)
        List<Eleve> elevesList = new ArrayList<>();
        form.setElevesST3(elevesList);

        // EnregistrementEquipement (liste vide)
        List<EnregistrementEquipement> enregistrementEquipementList = new ArrayList<>();
        form.setEnregistrementEquipementsST3(enregistrementEquipementList);

        // EquipementExistant (liste vide)
        List<EquipementExistant> equipementExistantList = new ArrayList<>();
        form.setEquipementsExistantsST3(equipementExistantList);

        // Formation
        Formation formation = new Formation();
        formation.setFormSt(form);
        formationRepository.persist(formation);
        form.setFormationST3(formation);

        // InfrastructureActivites
        InfrastructureActivites infrastructureActivites = new InfrastructureActivites();
        infrastructureActivites.setFormSt(form);
        infrastructureActivitesRepository.persist(infrastructureActivites);
        form.setInfrastructureActivitesST3(infrastructureActivites);

        // ManuelDisponibleNiveau
        ManuelDisponibleNiveau manuelDisponibleNiveau = new ManuelDisponibleNiveau();
        manuelDisponibleNiveau.setFormSt(form);
        manuelDisponibleNiveauRepository.persist(manuelDisponibleNiveau);
        form.setManuelDisponibleNiveauST3(manuelDisponibleNiveau);

        // NombreLocauxCaracteristiqueEtatMur
        NombreLocauxCaracteristiqueEtatMur nombreLocauxCaracteristiqueEtatMur = new NombreLocauxCaracteristiqueEtatMur();
        nombreLocauxCaracteristiqueEtatMur.setFormSt(form);
        nombreLocauxCaracteristiqueEtatMurRepository.persist(nombreLocauxCaracteristiqueEtatMur);
        form.setNombreLocauxCaracteristiqueEtatMurST3(nombreLocauxCaracteristiqueEtatMur);

        // NombreLocauxCaracteristiqueEtatNatureToillette
        NombreLocauxCaracteristiqueEtatNatureToillette nombreLocauxCaracteristiqueEtatNatureToillette = new NombreLocauxCaracteristiqueEtatNatureToillette();
        nombreLocauxCaracteristiqueEtatNatureToillette.setFormSt(form);
        nombreLocauxCaracteristiqueEtatNatureToilletteRepository
                .persist(nombreLocauxCaracteristiqueEtatNatureToillette);
        form.setNombreLocauxCaracteristiqueEtatNatureToilletteST3(nombreLocauxCaracteristiqueEtatNatureToillette);

        // NoteSection
        NoteSection noteSection = new NoteSection();
        noteSection.setFormSt(form);
        noteSectionRepository.persist(noteSection);
        form.setNoteSectionST3(noteSection);

        // PersonnelAdministratifFonctionSexe
        PersonnelAdministratifFonctionSexe personnelAdministratifFonctionSexe = new PersonnelAdministratifFonctionSexe();
        personnelAdministratifFonctionSexe.setFormSt(form);
        personnelAdministratifFonctionSexeRepository.persist(personnelAdministratifFonctionSexe);
        form.setPersonnelAdministratifFonctionSexeST3(personnelAdministratifFonctionSexe);

        // PersonnelEnseignantSexeQualification
        PersonnelEnseignantSexeQualification personnelEnseignantSexeQualification = new PersonnelEnseignantSexeQualification();
        personnelEnseignantSexeQualification.setFormSt(form);
        personnelEnseignantSexeQualificationRepository.persist(personnelEnseignantSexeQualification);
        form.setPersonnelEnseignantSexeQualificationST3(personnelEnseignantSexeQualification);

        RepartitionTempsFormation repartition = new RepartitionTempsFormation();
        repartition.setFormSt(form);
        repartitionTempsFormationRepository.persist(repartition);
        form.setRepartitionTempsFormationST3(repartition);


        // ReseauxEnvironnement
        ReseauxEnvironnement reseauxEnvironnement = new ReseauxEnvironnement();
        reseauxEnvironnement.setFormSt(form);
        reseauxEnvironnementRepository.persist(reseauxEnvironnement);
        form.setReseauxEnvironnementST3(reseauxEnvironnement);

        // ResultatExamenEtat (liste vide)
        List<ResultatExamenEtat> resultatExamenEtatList = new ArrayList<>();
        form.setResultatsExamenEtatST3(resultatExamenEtatList);

        // ResultatJuryNational (liste vide)
        List<ResultatJuryNational> resultatJuryNationalList = new ArrayList<>();
        form.setResultatsJuryNationalST3(resultatJuryNationalList);

        EffectifEleveTypeEnseignement effectifEleveTypeEnseignement = new EffectifEleveTypeEnseignement();
        effectifEleveTypeEnseignement.setFormSt(form);
        effectifEleveTypeEnseignementRepository.persist(effectifEleveTypeEnseignement);
        form.setEffectifEleveTypeEnseignementST3(effectifEleveTypeEnseignement);
    }

    @Transactional
    public void updateSt3SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        updateDisponibiliteProgrammeNationalST3(formSt, formulaire);
        updateDocumentationST3(formSt, formulaire);
        updateDualInputSectionST3(formSt, formulaire);
        updateElevesST3(formSt, formulaire);
        updateEnregistrementEquipementsST3(formSt, formulaire);
        updateEquipementsExistantsST3(formSt, formulaire);
        updateFormationST3(formSt, formulaire);
        updateInfrastructureActivitesST3(formSt, formulaire);
        updateManuelDisponibleNiveauST3(formSt, formulaire);
        updateNombreLocauxCaracteristiqueEtatNatureToillette(formSt, formulaire);
        updateNoteSection(formSt, formulaire);
        updatePersonnelEnseignantSexeQualification(formSt, formulaire);
        updateRepartitionTempsFormation(formSt, formulaire);
        updateReseauxEnvironnement(formSt, formulaire);
        updateResultatExamenEtat(formSt, formulaire);
        updateResultatJuryNational(formSt, formulaire);
        updateEffectifsElevesST3(formSt, formulaire);
        updatePersonnelAdministratifFonctionSexeST3(formSt, formulaire);
        updateNombreLocauxCaracteristiqueEtatMurST3(formSt, formulaire);
        updateEffectifEleveTypeEnseignement(formSt, formulaire);
}

public void saveEffectifEleveTypeEnseignement(FormSt formSt, Map<String, Object> formData) {
        EffectifEleveTypeEnseignement entity = new EffectifEleveTypeEnseignement();
        entity.setFormSt(formSt);

        // Général
        entity.setSt_3_EnseignementGeneral1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HNombreClass"));
        entity.setSt_3_EnseignementGeneral1HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HG"));
        entity.setSt_3_EnseignementGeneral1HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HF"));
        entity.setSt_3_EnseignementGeneral1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HNombreClass"));
        entity.setSt_3_EnseignementGeneral2HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HG"));
        entity.setSt_3_EnseignementGeneral2HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HF"));
        entity.setSt_3_EnseignementGeneral2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HNombreClass"));
        entity.setSt_3_EnseignementGeneral3HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HG"));
        entity.setSt_3_EnseignementGeneral3HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HF"));
        entity.setSt_3_EnseignementGeneral3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HNombreClass"));
        entity.setSt_3_EnseignementGeneral4HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HG"));
        entity.setSt_3_EnseignementGeneral4HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HF"));
        entity.setSt_3_EnseignementGeneral4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HF_Redoublant"));

        // Normal
        entity.setSt_3_EnseignementNormal1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HNombreClass"));
        entity.setSt_3_EnseignementNormal1HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal1HG"));
        entity.setSt_3_EnseignementNormal1HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal1HF"));
        entity.setSt_3_EnseignementNormal1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HG_Redoublant"));
        entity.setSt_3_EnseignementNormal1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HF_Redoublant"));
        entity.setSt_3_EnseignementNormal2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HNombreClass"));
        entity.setSt_3_EnseignementNormal2HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal2HG"));
        entity.setSt_3_EnseignementNormal2HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal2HF"));
        entity.setSt_3_EnseignementNormal2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HG_Redoublant"));
        entity.setSt_3_EnseignementNormal2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HF_Redoublant"));
        entity.setSt_3_EnseignementNormal3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HNombreClass"));
        entity.setSt_3_EnseignementNormal3HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal3HG"));
        entity.setSt_3_EnseignementNormal3HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal3HF"));
        entity.setSt_3_EnseignementNormal3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HG_Redoublant"));
        entity.setSt_3_EnseignementNormal3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HF_Redoublant"));
        entity.setSt_3_EnseignementNormal4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HNombreClass"));
        entity.setSt_3_EnseignementNormal4HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal4HG"));
        entity.setSt_3_EnseignementNormal4HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal4HF"));
        entity.setSt_3_EnseignementNormal4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HG_Redoublant"));
        entity.setSt_3_EnseignementNormal4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HF_Redoublant"));

        // Technique
        entity.setSt_3_EnseignementTechnique1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HNombreClass"));
        entity.setSt_3_EnseignementTechnique1HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HG"));
        entity.setSt_3_EnseignementTechnique1HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HF"));
        entity.setSt_3_EnseignementTechnique1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HNombreClass"));
        entity.setSt_3_EnseignementTechnique2HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HG"));
        entity.setSt_3_EnseignementTechnique2HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HF"));
        entity.setSt_3_EnseignementTechnique2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HNombreClass"));
        entity.setSt_3_EnseignementTechnique3HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HG"));
        entity.setSt_3_EnseignementTechnique3HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HF"));
        entity.setSt_3_EnseignementTechnique3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HNombreClass"));
        entity.setSt_3_EnseignementTechnique4HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HG"));
        entity.setSt_3_EnseignementTechnique4HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HF"));
        entity.setSt_3_EnseignementTechnique4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HF_Redoublant"));

        // Arts et Métiers
        entity.setSt_3_EnseignementArtsEtMetiers1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers1HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HG"));
        entity.setSt_3_EnseignementArtsEtMetiers1HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HF"));
        entity.setSt_3_EnseignementArtsEtMetiers1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers2HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HG"));
        entity.setSt_3_EnseignementArtsEtMetiers2HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HF"));
        entity.setSt_3_EnseignementArtsEtMetiers2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers3HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HG"));
        entity.setSt_3_EnseignementArtsEtMetiers3HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HF"));
        entity.setSt_3_EnseignementArtsEtMetiers3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers4HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HG"));
        entity.setSt_3_EnseignementArtsEtMetiers4HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HF"));
        entity.setSt_3_EnseignementArtsEtMetiers4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HF_Redoublant"));

        // 7e et 8e pour tous les types
        entity.setSt_3_EnseignementGeneral7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7NombreClass"));
        entity.setSt_3_EnseignementGeneral7G(FormUtils.getInteger(formData, "st_3_EnseignementGeneral7G"));
        entity.setSt_3_EnseignementGeneral7F(FormUtils.getInteger(formData, "st_3_EnseignementGeneral7F"));
        entity.setSt_3_EnseignementGeneral7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7GRedoublant"));
        entity.setSt_3_EnseignementGeneral7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7FRedoublant"));
        entity.setSt_3_EnseignementGeneral8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8NombreClass"));
        entity.setSt_3_EnseignementGeneral8G(FormUtils.getInteger(formData, "st_3_EnseignementGeneral8G"));
        entity.setSt_3_EnseignementGeneral8F(FormUtils.getInteger(formData, "st_3_EnseignementGeneral8F"));
        entity.setSt_3_EnseignementGeneral8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8GRedoublant"));
        entity.setSt_3_EnseignementGeneral8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8FRedoublant"));

        entity.setSt_3_EnseignementNormal7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7NombreClass"));
        entity.setSt_3_EnseignementNormal7G(FormUtils.getInteger(formData, "st_3_EnseignementNormal7G"));
        entity.setSt_3_EnseignementNormal7F(FormUtils.getInteger(formData, "st_3_EnseignementNormal7F"));
        entity.setSt_3_EnseignementNormal7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7GRedoublant"));
        entity.setSt_3_EnseignementNormal7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7FRedoublant"));
        entity.setSt_3_EnseignementNormal8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8NombreClass"));
        entity.setSt_3_EnseignementNormal8G(FormUtils.getInteger(formData, "st_3_EnseignementNormal8G"));
        entity.setSt_3_EnseignementNormal8F(FormUtils.getInteger(formData, "st_3_EnseignementNormal8F"));
        entity.setSt_3_EnseignementNormal8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8GRedoublant"));
        entity.setSt_3_EnseignementNormal8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8FRedoublant"));

        entity.setSt_3_EnseignementTechnique7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7NombreClass"));
        entity.setSt_3_EnseignementTechnique7G(FormUtils.getInteger(formData, "st_3_EnseignementTechnique7G"));
        entity.setSt_3_EnseignementTechnique7F(FormUtils.getInteger(formData, "st_3_EnseignementTechnique7F"));
        entity.setSt_3_EnseignementTechnique7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7GRedoublant"));
        entity.setSt_3_EnseignementTechnique7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7FRedoublant"));
        entity.setSt_3_EnseignementTechnique8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8NombreClass"));
        entity.setSt_3_EnseignementTechnique8G(FormUtils.getInteger(formData, "st_3_EnseignementTechnique8G"));
        entity.setSt_3_EnseignementTechnique8F(FormUtils.getInteger(formData, "st_3_EnseignementTechnique8F"));
        entity.setSt_3_EnseignementTechnique8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8GRedoublant"));
        entity.setSt_3_EnseignementTechnique8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8FRedoublant"));

        entity.setSt_3_EnseignementArtsEtMetiers7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7NombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers7G(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7G"));
        entity.setSt_3_EnseignementArtsEtMetiers7F(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7F"));
        entity.setSt_3_EnseignementArtsEtMetiers7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7GRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7FRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8NombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers8G(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8G"));
        entity.setSt_3_EnseignementArtsEtMetiers8F(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8F"));
        entity.setSt_3_EnseignementArtsEtMetiers8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8GRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8FRedoublant"));

        effectifEleveTypeEnseignementRepository.persist(entity);
}

public void updateEffectifEleveTypeEnseignement(FormSt formSt, Map<String, Object> formData) {
        EffectifEleveTypeEnseignement entity = effectifEleveTypeEnseignementRepository.findByFormSt(formSt);
        if (entity == null) {
                saveEffectifEleveTypeEnseignement(formSt, formData);
                return;
        }

        // Général
        entity.setSt_3_EnseignementGeneral1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HNombreClass"));
        entity.setSt_3_EnseignementGeneral1HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HG"));
        entity.setSt_3_EnseignementGeneral1HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HF"));
        entity.setSt_3_EnseignementGeneral1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral1HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HNombreClass"));
        entity.setSt_3_EnseignementGeneral2HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HG"));
        entity.setSt_3_EnseignementGeneral2HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HF"));
        entity.setSt_3_EnseignementGeneral2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral2HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HNombreClass"));
        entity.setSt_3_EnseignementGeneral3HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HG"));
        entity.setSt_3_EnseignementGeneral3HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HF"));
        entity.setSt_3_EnseignementGeneral3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral3HF_Redoublant"));
        entity.setSt_3_EnseignementGeneral4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HNombreClass"));
        entity.setSt_3_EnseignementGeneral4HG(FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HG"));
        entity.setSt_3_EnseignementGeneral4HF(FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HF"));
        entity.setSt_3_EnseignementGeneral4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HG_Redoublant"));
        entity.setSt_3_EnseignementGeneral4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral4HF_Redoublant"));

        // Normal
        entity.setSt_3_EnseignementNormal1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HNombreClass"));
        entity.setSt_3_EnseignementNormal1HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal1HG"));
        entity.setSt_3_EnseignementNormal1HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal1HF"));
        entity.setSt_3_EnseignementNormal1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HG_Redoublant"));
        entity.setSt_3_EnseignementNormal1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal1HF_Redoublant"));
        entity.setSt_3_EnseignementNormal2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HNombreClass"));
        entity.setSt_3_EnseignementNormal2HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal2HG"));
        entity.setSt_3_EnseignementNormal2HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal2HF"));
        entity.setSt_3_EnseignementNormal2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HG_Redoublant"));
        entity.setSt_3_EnseignementNormal2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal2HF_Redoublant"));
        entity.setSt_3_EnseignementNormal3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HNombreClass"));
        entity.setSt_3_EnseignementNormal3HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal3HG"));
        entity.setSt_3_EnseignementNormal3HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal3HF"));
        entity.setSt_3_EnseignementNormal3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HG_Redoublant"));
        entity.setSt_3_EnseignementNormal3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal3HF_Redoublant"));
        entity.setSt_3_EnseignementNormal4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HNombreClass"));
        entity.setSt_3_EnseignementNormal4HG(FormUtils.getInteger(formData, "st_3_EnseignementNormal4HG"));
        entity.setSt_3_EnseignementNormal4HF(FormUtils.getInteger(formData, "st_3_EnseignementNormal4HF"));
        entity.setSt_3_EnseignementNormal4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HG_Redoublant"));
        entity.setSt_3_EnseignementNormal4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal4HF_Redoublant"));

        // Technique
        entity.setSt_3_EnseignementTechnique1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HNombreClass"));
        entity.setSt_3_EnseignementTechnique1HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HG"));
        entity.setSt_3_EnseignementTechnique1HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HF"));
        entity.setSt_3_EnseignementTechnique1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique1HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HNombreClass"));
        entity.setSt_3_EnseignementTechnique2HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HG"));
        entity.setSt_3_EnseignementTechnique2HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HF"));
        entity.setSt_3_EnseignementTechnique2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique2HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HNombreClass"));
        entity.setSt_3_EnseignementTechnique3HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HG"));
        entity.setSt_3_EnseignementTechnique3HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HF"));
        entity.setSt_3_EnseignementTechnique3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique3HF_Redoublant"));
        entity.setSt_3_EnseignementTechnique4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HNombreClass"));
        entity.setSt_3_EnseignementTechnique4HG(FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HG"));
        entity.setSt_3_EnseignementTechnique4HF(FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HF"));
        entity.setSt_3_EnseignementTechnique4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HG_Redoublant"));
        entity.setSt_3_EnseignementTechnique4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique4HF_Redoublant"));

        // Arts et Métiers
        entity.setSt_3_EnseignementArtsEtMetiers1HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers1HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HG"));
        entity.setSt_3_EnseignementArtsEtMetiers1HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HF"));
        entity.setSt_3_EnseignementArtsEtMetiers1HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers1HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers1HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers2HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers2HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HG"));
        entity.setSt_3_EnseignementArtsEtMetiers2HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HF"));
        entity.setSt_3_EnseignementArtsEtMetiers2HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers2HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers2HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers3HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers3HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HG"));
        entity.setSt_3_EnseignementArtsEtMetiers3HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HF"));
        entity.setSt_3_EnseignementArtsEtMetiers3HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers3HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers3HF_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers4HNombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HNombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers4HG(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HG"));
        entity.setSt_3_EnseignementArtsEtMetiers4HF(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HF"));
        entity.setSt_3_EnseignementArtsEtMetiers4HG_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HG_Redoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers4HF_Redoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers4HF_Redoublant"));

        // 7e et 8e pour tous les types
        entity.setSt_3_EnseignementGeneral7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7NombreClass"));
        entity.setSt_3_EnseignementGeneral7G(FormUtils.getInteger(formData, "st_3_EnseignementGeneral7G"));
        entity.setSt_3_EnseignementGeneral7F(FormUtils.getInteger(formData, "st_3_EnseignementGeneral7F"));
        entity.setSt_3_EnseignementGeneral7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7GRedoublant"));
        entity.setSt_3_EnseignementGeneral7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral7FRedoublant"));
        entity.setSt_3_EnseignementGeneral8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8NombreClass"));
        entity.setSt_3_EnseignementGeneral8G(FormUtils.getInteger(formData, "st_3_EnseignementGeneral8G"));
        entity.setSt_3_EnseignementGeneral8F(FormUtils.getInteger(formData, "st_3_EnseignementGeneral8F"));
        entity.setSt_3_EnseignementGeneral8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8GRedoublant"));
        entity.setSt_3_EnseignementGeneral8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementGeneral8FRedoublant"));

        entity.setSt_3_EnseignementNormal7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7NombreClass"));
        entity.setSt_3_EnseignementNormal7G(FormUtils.getInteger(formData, "st_3_EnseignementNormal7G"));
        entity.setSt_3_EnseignementNormal7F(FormUtils.getInteger(formData, "st_3_EnseignementNormal7F"));
        entity.setSt_3_EnseignementNormal7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7GRedoublant"));
        entity.setSt_3_EnseignementNormal7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal7FRedoublant"));
        entity.setSt_3_EnseignementNormal8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8NombreClass"));
        entity.setSt_3_EnseignementNormal8G(FormUtils.getInteger(formData, "st_3_EnseignementNormal8G"));
        entity.setSt_3_EnseignementNormal8F(FormUtils.getInteger(formData, "st_3_EnseignementNormal8F"));
        entity.setSt_3_EnseignementNormal8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8GRedoublant"));
        entity.setSt_3_EnseignementNormal8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementNormal8FRedoublant"));

        entity.setSt_3_EnseignementTechnique7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7NombreClass"));
        entity.setSt_3_EnseignementTechnique7G(FormUtils.getInteger(formData, "st_3_EnseignementTechnique7G"));
        entity.setSt_3_EnseignementTechnique7F(FormUtils.getInteger(formData, "st_3_EnseignementTechnique7F"));
        entity.setSt_3_EnseignementTechnique7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7GRedoublant"));
        entity.setSt_3_EnseignementTechnique7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique7FRedoublant"));
        entity.setSt_3_EnseignementTechnique8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8NombreClass"));
        entity.setSt_3_EnseignementTechnique8G(FormUtils.getInteger(formData, "st_3_EnseignementTechnique8G"));
        entity.setSt_3_EnseignementTechnique8F(FormUtils.getInteger(formData, "st_3_EnseignementTechnique8F"));
        entity.setSt_3_EnseignementTechnique8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8GRedoublant"));
        entity.setSt_3_EnseignementTechnique8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementTechnique8FRedoublant"));

        entity.setSt_3_EnseignementArtsEtMetiers7NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7NombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers7G(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7G"));
        entity.setSt_3_EnseignementArtsEtMetiers7F(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7F"));
        entity.setSt_3_EnseignementArtsEtMetiers7GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7GRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers7FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers7FRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers8NombreClass(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8NombreClass"));
        entity.setSt_3_EnseignementArtsEtMetiers8G(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8G"));
        entity.setSt_3_EnseignementArtsEtMetiers8F(FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8F"));
        entity.setSt_3_EnseignementArtsEtMetiers8GRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8GRedoublant"));
        entity.setSt_3_EnseignementArtsEtMetiers8FRedoublant(
                        FormUtils.getInteger(formData, "st_3_EnseignementArtsEtMetiers8FRedoublant"));
}

    public void saveNombreLocauxCaracteristiqueEtatMurST3(FormSt formSt, Map<String, Object> formData) {
        NombreLocauxCaracteristiqueEtatMur entity = new NombreLocauxCaracteristiqueEtatMur();
        entity.setFormSt(formSt);
        // Salles de Cours
        entity.setSt3NombreLocauxSalleCoursEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursEndur_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursPailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCours_dontDetruite_occupees"));

        // Locaux Spécialisés
        entity.setSt3NombreLocauxSpecialiseeEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeEndur_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseeSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseeTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseeEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseeSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseeTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseeDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_specialisee_dontDetruite_occupees"));

        // Bureaux Administratifs
        entity.setSt3NombreLocauxBureauAdministratifEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifEndur_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageBonEtat(
                        FormUtils.getInteger(formData,
                                        "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData,
                                        "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees"));

        // Magasins
        entity.setSt3NombreLocauxMagasinEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinEndur_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_Magasin_dontDetruite_occupees"));

        // Latrines/WC
        entity.setSt3NombreLocauxLatrineWCEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCEndur_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWC_dontDetruite_occupees"));

        // Laboratoires
        entity.setSt3NombreLocauxLaboratoireEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireEndur_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoireSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoireTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoireEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoireSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoireTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoireDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_Laboratoire_dontDetruite_occupees"));

        // Autres Locaux
        entity.setSt3NombreLocauxAutresEndurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresEndur_Bon_Etat"));
        entity.setSt3NombreLocauxAutresSemiDurBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresSemi-dur_Bon_Etat"));
        entity.setSt3NombreLocauxAutresTerreBattuBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresTerre_Battu_Bon_Etat"));
        entity.setSt3NombreLocauxAutresPailleFeuillageBonEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxAutresEndurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresEndur_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresSemiDurMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresSemi-dur_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresTerreMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresTerre_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresPailleFeuillageMauvaisEtat(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresDontDetruiteOccupees(
                        FormUtils.getInteger(formData, "st_3_NombreLocaux_Autres_dontDetruite_occupees"));
        nombreLocauxCaracteristiqueEtatMurRepository.persist(entity);
    }

    public void updateNombreLocauxCaracteristiqueEtatMurST3(FormSt formSt, Map<String, Object> formData) {
            NombreLocauxCaracteristiqueEtatMur entity = nombreLocauxCaracteristiqueEtatMurRepository
                            .find("formSt", formSt)
                            .firstResult();
            if (entity == null) {
                    saveNombreLocauxCaracteristiqueEtatMurST3(formSt, formData);
                    return;
            }

            // Salles de Cours
    entity.setSt3NombreLocauxSalleCoursEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursEndur_Bon_Etat"));
    entity.setSt3NombreLocauxSalleCoursSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxSalleCoursTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxSalleCoursPailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxSalleCoursEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxSalleCoursSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxSalleCoursTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxSalleCoursDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_salleCours_dontDetruite_occupees"));

    // Locaux Spécialisés
    entity.setSt3NombreLocauxSpecialiseeEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeEndur_Bon_Etat"));
    entity.setSt3NombreLocauxSpecialiseeSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxSpecialiseeTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxSpecialiseePailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxSpecialiseeEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxSpecialiseeSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxSpecialiseeTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseeTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxSpecialiseeDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_specialisee_dontDetruite_occupees"));

    // Bureaux Administratifs
    entity.setSt3NombreLocauxBureauAdministratifEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifEndur_Bon_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratifTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData,
                                    "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxBureauAdministratifDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees"));

    // Magasins
    entity.setSt3NombreLocauxMagasinEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinEndur_Bon_Etat"));
    entity.setSt3NombreLocauxMagasinSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxMagasinTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxMagasinPailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxMagasinEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxMagasinSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxMagasinTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxMagasinPailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxMagasinDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_Magasin_dontDetruite_occupees"));

    // Latrines/WC
    entity.setSt3NombreLocauxLatrineWCEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCEndur_Bon_Etat"));
    entity.setSt3NombreLocauxLatrineWCSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxLatrineWCTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxLatrineWCPailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxLatrineWCEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxLatrineWCSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxLatrineWCTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxLatrineWCDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LatrineWC_dontDetruite_occupees"));

    // Laboratoires
    entity.setSt3NombreLocauxLaboratoireEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireEndur_Bon_Etat"));
    entity.setSt3NombreLocauxLaboratoireSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxLaboratoireTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxLaboratoirePailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxLaboratoireEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxLaboratoireSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxLaboratoireTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoireTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxLaboratoireDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_Laboratoire_dontDetruite_occupees"));

    // Autres Locaux
    entity.setSt3NombreLocauxAutresEndurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresEndur_Bon_Etat"));
    entity.setSt3NombreLocauxAutresSemiDurBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresSemi-dur_Bon_Etat"));
    entity.setSt3NombreLocauxAutresTerreBattuBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresTerre_Battu_Bon_Etat"));
    entity.setSt3NombreLocauxAutresPailleFeuillageBonEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat"));
    entity.setSt3NombreLocauxAutresEndurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresEndur_Mauvais_Etat"));
    entity.setSt3NombreLocauxAutresSemiDurMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresSemi-dur_Mauvais_Etat"));
    entity.setSt3NombreLocauxAutresTerreMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresTerre_Mauvais_Etat"));
    entity.setSt3NombreLocauxAutresPailleFeuillageMauvaisEtat(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat"));
    entity.setSt3NombreLocauxAutresDontDetruiteOccupees(
                    FormUtils.getInteger(formData, "st_3_NombreLocaux_Autres_dontDetruite_occupees"));
}

    public void savePersonnelAdministratifFonctionSexeST3(FormSt formSt, Map<String, Object> formData) {
        PersonnelAdministratifFonctionSexe entity = new PersonnelAdministratifFonctionSexe();
        entity.setFormSt(formSt);
        entity.setSt3NombrePrefetEtudesHMoinsD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_MoinsD6"));
        entity.setSt3NombrePrefetEtudesFMoinsD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_MoinsD6"));
        entity.setSt3NombrePrefetEtudesHP6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_P6"));
        entity.setSt3NombrePrefetEtudesFP6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_P6"));
        entity.setSt3NombrePrefetEtudesHD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_D6"));
        entity.setSt3NombrePrefetEtudesFD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_D6"));
        entity.setSt3NombrePrefetEtudesHA1(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_A1"));
        entity.setSt3NombrePrefetEtudesFA1(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_A1"));
        entity.setSt3NombrePrefetEtudesHG3(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_G3"));
        entity.setSt3NombrePrefetEtudesFG3(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_G3"));
        entity.setSt3NombrePrefetEtudesHL2(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_L2"));
        entity.setSt3NombrePrefetEtudesFL2(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_L2"));
        entity.setSt3NombrePrefetEtudesHL2A(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_L2A"));
        entity.setSt3NombrePrefetEtudesFL2A(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_L2A"));
        entity.setSt3NombrePrefetEtudesHLA(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_LA"));
        entity.setSt3NombrePrefetEtudesFLA(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_LA"));
        entity.setSt3NombrePrefetEtudesHIR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_IR"));
        entity.setSt3NombrePrefetEtudesFIR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_IR"));
        entity.setSt3NombrePrefetEtudesHDR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_DR"));
        entity.setSt3NombrePrefetEtudesFDR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_DR"));
        entity.setSt3NombrePrefetEtudesHAutres(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_Autres"));
        entity.setSt3NombrePrefetEtudesFAutres(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_Autres"));
        entity.setSt3NombreDirecteurEtudesHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_MoinsD6"));
        entity.setSt3NombreDirecteurEtudesFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_MoinsD6"));
        entity.setSt3NombreDirecteurEtudesHP6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_P6"));
        entity.setSt3NombreDirecteurEtudesFP6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_P6"));
        entity.setSt3NombreDirecteurEtudesHD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_D6"));
        entity.setSt3NombreDirecteurEtudesFD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_D6"));
        entity.setSt3NombreDirecteurEtudesHA1(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_A1"));
        entity.setSt3NombreDirecteurEtudesFA1(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_A1"));
        entity.setSt3NombreDirecteurEtudesHG3(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_G3"));
        entity.setSt3NombreDirecteurEtudesFG3(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_G3"));
        entity.setSt3NombreDirecteurEtudesHL2(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_L2"));
        entity.setSt3NombreDirecteurEtudesFL2(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_L2"));
        entity.setSt3NombreDirecteurEtudesHL2A(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_L2A"));
        entity.setSt3NombreDirecteurEtudesFL2A(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_L2A"));
        entity.setSt3NombreDirecteurEtudesHLA(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_LA"));
        entity.setSt3NombreDirecteurEtudesFLA(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_LA"));
        entity.setSt3NombreDirecteurEtudesHIR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_IR"));
        entity.setSt3NombreDirecteurEtudesFIR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_IR"));
        entity.setSt3NombreDirecteurEtudesHDR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_DR"));
        entity.setSt3NombreDirecteurEtudesFDR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_DR"));
        entity.setSt3NombreDirecteurEtudesHAutres(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_Autres"));
        entity.setSt3NombreDirecteurEtudesFAutres(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_Autres"));
        entity.setSt3NombreConseillerPedagogiqueHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_MoinsD6"));
        entity.setSt3NombreConseillerPedagogiqueFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_MoinsD6"));
        entity.setSt3NombreConseillerPedagogiqueHP6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_P6"));
        entity.setSt3NombreConseillerPedagogiqueFP6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_P6"));
        entity.setSt3NombreConseillerPedagogiqueHD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_D6"));
        entity.setSt3NombreConseillerPedagogiqueFD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_D6"));
        entity.setSt3NombreConseillerPedagogiqueHA1(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_A1"));
        entity.setSt3NombreConseillerPedagogiqueFA1(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_A1"));
        entity.setSt3NombreConseillerPedagogiqueHG3(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_G3"));
        entity.setSt3NombreConseillerPedagogiqueFG3(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_G3"));
        entity.setSt3NombreConseillerPedagogiqueHL2(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_L2"));
        entity.setSt3NombreConseillerPedagogiqueFL2(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_L2"));
        entity.setSt3NombreConseillerPedagogiqueHL2A(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_L2A"));
        entity.setSt3NombreConseillerPedagogiqueFL2A(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_L2A"));
        entity.setSt3NombreConseillerPedagogiqueHLA(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_LA"));
        entity.setSt3NombreConseillerPedagogiqueFLA(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_LA"));
        entity.setSt3NombreConseillerPedagogiqueHIR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_IR"));
        entity.setSt3NombreConseillerPedagogiqueFIR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_IR"));
        entity.setSt3NombreConseillerPedagogiqueHDR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_DR"));
        entity.setSt3NombreConseillerPedagogiqueFDR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_DR"));
        entity.setSt3NombreConseillerPedagogiqueHAutres(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_Autres"));
        entity.setSt3NombreConseillerPedagogiqueFAutres(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_Autres"));
        entity.setSt3NombreSurveillantHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_MoinsD6"));
        entity.setSt3NombreSurveillantFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_MoinsD6"));
        entity.setSt3NombreSurveillantHP6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_P6"));
        entity.setSt3NombreSurveillantFP6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_P6"));
        entity.setSt3NombreSurveillantHD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_D6"));
        entity.setSt3NombreSurveillantFD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_D6"));
        entity.setSt3NombreSurveillantHA1(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_A1"));
        entity.setSt3NombreSurveillantFA1(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_A1"));
        entity.setSt3NombreSurveillantHG3(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_G3"));
        entity.setSt3NombreSurveillantFG3(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_G3"));
        entity.setSt3NombreSurveillantHL2(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_L2"));
        entity.setSt3NombreSurveillantFL2(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_L2"));
        entity.setSt3NombreSurveillantHL2A(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_L2A"));
        entity.setSt3NombreSurveillantFL2A(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_L2A"));
        entity.setSt3NombreSurveillantHLA(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_LA"));
        entity.setSt3NombreSurveillantFLA(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_LA"));
        entity.setSt3NombreSurveillantHIR(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_IR"));
        entity.setSt3NombreSurveillantFIR(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_IR"));
        entity.setSt3NombreSurveillantHDR(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_DR"));
        entity.setSt3NombreSurveillantFDR(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_DR"));
        entity.setSt3NombreSurveillantHAutres(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_Autres"));
        entity.setSt3NombreSurveillantFAutres(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_Autres"));
        entity.setSt3NombreOuvriersEtAutresHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_MoinsD6"));
        entity.setSt3NombreOuvriersEtAutresFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_MoinsD6"));
        entity.setSt3NombreOuvriersEtAutresHP6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_P6"));
        entity.setSt3NombreOuvriersEtAutresFP6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_P6"));
        entity.setSt3NombreOuvriersEtAutresHD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_D6"));
        entity.setSt3NombreOuvriersEtAutresFD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_D6"));
        entity.setSt3NombreOuvriersEtAutresHA1(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_A1"));
        entity.setSt3NombreOuvriersEtAutresFA1(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_A1"));
        entity.setSt3NombreOuvriersEtAutresHG3(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_G3"));
        entity.setSt3NombreOuvriersEtAutresFG3(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_G3"));
        entity.setSt3NombreOuvriersEtAutresHL2(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_L2"));
        entity.setSt3NombreOuvriersEtAutresFL2(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_L2"));
        entity.setSt3NombreOuvriersEtAutresHL2A(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_L2A"));
        entity.setSt3NombreOuvriersEtAutresFL2A(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_L2A"));
        entity.setSt3NombreOuvriersEtAutresHLA(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_LA"));
        entity.setSt3NombreOuvriersEtAutresFLA(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_LA"));
        entity.setSt3NombreOuvriersEtAutresHIR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_IR"));
        entity.setSt3NombreOuvriersEtAutresFIR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_IR"));
        entity.setSt3NombreOuvriersEtAutresHDR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_DR"));
        entity.setSt3NombreOuvriersEtAutresFDR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_DR"));
        entity.setSt3NombreOuvriersEtAutresHAutres(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_Autres"));
        entity.setSt3NombreOuvriersEtAutresFAutres(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_Autres"));
        personnelAdministratifFonctionSexeRepository.persist(entity);
    }

    public void updatePersonnelAdministratifFonctionSexeST3(FormSt formSt, Map<String, Object> formData) {
        PersonnelAdministratifFonctionSexe entity = personnelAdministratifFonctionSexeRepository.find("formSt", formSt)
                .firstResult();
        if (entity == null) {
            savePersonnelAdministratifFonctionSexeST3(formSt, formData);
            return;
        }

        entity.setSt3NombrePrefetEtudesHMoinsD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_MoinsD6"));
        entity.setSt3NombrePrefetEtudesFMoinsD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_MoinsD6"));
        entity.setSt3NombrePrefetEtudesHP6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_P6"));
        entity.setSt3NombrePrefetEtudesFP6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_P6"));
        entity.setSt3NombrePrefetEtudesHD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_D6"));
        entity.setSt3NombrePrefetEtudesFD6(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_D6"));
        entity.setSt3NombrePrefetEtudesHA1(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_A1"));
        entity.setSt3NombrePrefetEtudesFA1(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_A1"));
        entity.setSt3NombrePrefetEtudesHG3(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_G3"));
        entity.setSt3NombrePrefetEtudesFG3(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_G3"));
        entity.setSt3NombrePrefetEtudesHL2(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_L2"));
        entity.setSt3NombrePrefetEtudesFL2(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_L2"));
        entity.setSt3NombrePrefetEtudesHL2A(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_L2A"));
        entity.setSt3NombrePrefetEtudesFL2A(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_L2A"));
        entity.setSt3NombrePrefetEtudesHLA(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_LA"));
        entity.setSt3NombrePrefetEtudesFLA(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_LA"));
        entity.setSt3NombrePrefetEtudesHIR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_IR"));
        entity.setSt3NombrePrefetEtudesFIR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_IR"));
        entity.setSt3NombrePrefetEtudesHDR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_DR"));
        entity.setSt3NombrePrefetEtudesFDR(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_DR"));
        entity.setSt3NombrePrefetEtudesHAutres(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesH_Autres"));
        entity.setSt3NombrePrefetEtudesFAutres(FormUtils.getInteger(formData, "st_3_NombrePrefetEtudesF_Autres"));

        entity.setSt3NombreDirecteurEtudesHMoinsD6(
                FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_MoinsD6"));
        entity.setSt3NombreDirecteurEtudesFMoinsD6(
                FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_MoinsD6"));
        entity.setSt3NombreDirecteurEtudesHP6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_P6"));
        entity.setSt3NombreDirecteurEtudesFP6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_P6"));
        entity.setSt3NombreDirecteurEtudesHD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_D6"));
        entity.setSt3NombreDirecteurEtudesFD6(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_D6"));
        entity.setSt3NombreDirecteurEtudesHA1(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_A1"));
        entity.setSt3NombreDirecteurEtudesFA1(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_A1"));
        entity.setSt3NombreDirecteurEtudesHG3(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_G3"));
        entity.setSt3NombreDirecteurEtudesFG3(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_G3"));
        entity.setSt3NombreDirecteurEtudesHL2(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_L2"));
        entity.setSt3NombreDirecteurEtudesFL2(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_L2"));
        entity.setSt3NombreDirecteurEtudesHL2A(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_L2A"));
        entity.setSt3NombreDirecteurEtudesFL2A(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_L2A"));
        entity.setSt3NombreDirecteurEtudesHLA(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_LA"));
        entity.setSt3NombreDirecteurEtudesFLA(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_LA"));
        entity.setSt3NombreDirecteurEtudesHIR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_IR"));
        entity.setSt3NombreDirecteurEtudesFIR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_IR"));
        entity.setSt3NombreDirecteurEtudesHDR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_DR"));
        entity.setSt3NombreDirecteurEtudesFDR(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_DR"));
        entity.setSt3NombreDirecteurEtudesHAutres(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesH_Autres"));
        entity.setSt3NombreDirecteurEtudesFAutres(FormUtils.getInteger(formData, "st_3_NombreDirecteurEtudesF_Autres"));

    entity.setSt3NombreConseillerPedagogiqueHMoinsD6(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_MoinsD6"));
    entity.setSt3NombreConseillerPedagogiqueFMoinsD6(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_MoinsD6"));
    entity.setSt3NombreConseillerPedagogiqueHP6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_P6"));
    entity.setSt3NombreConseillerPedagogiqueFP6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_P6"));
    entity.setSt3NombreConseillerPedagogiqueHD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_D6"));
    entity.setSt3NombreConseillerPedagogiqueFD6(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_D6"));
    entity.setSt3NombreConseillerPedagogiqueHA1(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_A1"));
    entity.setSt3NombreConseillerPedagogiqueFA1(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_A1"));
    entity.setSt3NombreConseillerPedagogiqueHG3(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_G3"));
    entity.setSt3NombreConseillerPedagogiqueFG3(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_G3"));
    entity.setSt3NombreConseillerPedagogiqueHL2(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_L2"));
    entity.setSt3NombreConseillerPedagogiqueFL2(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_L2"));
    entity.setSt3NombreConseillerPedagogiqueHL2A(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_L2A"));
    entity.setSt3NombreConseillerPedagogiqueFL2A(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_L2A"));
    entity.setSt3NombreConseillerPedagogiqueHLA(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_LA"));
    entity.setSt3NombreConseillerPedagogiqueFLA(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_LA"));
    entity.setSt3NombreConseillerPedagogiqueHIR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_IR"));
    entity.setSt3NombreConseillerPedagogiqueFIR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_IR"));
    entity.setSt3NombreConseillerPedagogiqueHDR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_DR"));
    entity.setSt3NombreConseillerPedagogiqueFDR(FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_DR"));
    entity.setSt3NombreConseillerPedagogiqueHAutres(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueH_Autres"));
    entity.setSt3NombreConseillerPedagogiqueFAutres(
            FormUtils.getInteger(formData, "st_3_NombreConseillerPedagogiqueF_Autres"));

    entity.setSt3NombreSurveillantHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_MoinsD6"));
    entity.setSt3NombreSurveillantFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_MoinsD6"));
    entity.setSt3NombreSurveillantHP6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_P6"));
    entity.setSt3NombreSurveillantFP6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_P6"));
    entity.setSt3NombreSurveillantHD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_D6"));
    entity.setSt3NombreSurveillantFD6(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_D6"));
    entity.setSt3NombreSurveillantHA1(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_A1"));
    entity.setSt3NombreSurveillantFA1(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_A1"));
    entity.setSt3NombreSurveillantHG3(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_G3"));
    entity.setSt3NombreSurveillantFG3(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_G3"));
    entity.setSt3NombreSurveillantHL2(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_L2"));
    entity.setSt3NombreSurveillantFL2(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_L2"));
    entity.setSt3NombreSurveillantHL2A(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_L2A"));
    entity.setSt3NombreSurveillantFL2A(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_L2A"));
    entity.setSt3NombreSurveillantHLA(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_LA"));
    entity.setSt3NombreSurveillantFLA(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_LA"));
    entity.setSt3NombreSurveillantHIR(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_IR"));
    entity.setSt3NombreSurveillantFIR(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_IR"));
    entity.setSt3NombreSurveillantHDR(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_DR"));
    entity.setSt3NombreSurveillantFDR(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_DR"));
    entity.setSt3NombreSurveillantHAutres(FormUtils.getInteger(formData, "st_3_NombreSurveillantH_Autres"));
    entity.setSt3NombreSurveillantFAutres(FormUtils.getInteger(formData, "st_3_NombreSurveillantF_Autres"));

    entity.setSt3NombreOuvriersEtAutresHMoinsD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_MoinsD6"));
    entity.setSt3NombreOuvriersEtAutresFMoinsD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_MoinsD6"));
    entity.setSt3NombreOuvriersEtAutresHP6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_P6"));
    entity.setSt3NombreOuvriersEtAutresFP6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_P6"));
    entity.setSt3NombreOuvriersEtAutresHD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_D6"));
    entity.setSt3NombreOuvriersEtAutresFD6(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_D6"));
    entity.setSt3NombreOuvriersEtAutresHA1(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_A1"));
    entity.setSt3NombreOuvriersEtAutresFA1(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_A1"));
    entity.setSt3NombreOuvriersEtAutresHG3(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_G3"));
    entity.setSt3NombreOuvriersEtAutresFG3(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_G3"));
    entity.setSt3NombreOuvriersEtAutresHL2(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_L2"));
    entity.setSt3NombreOuvriersEtAutresFL2(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_L2"));
    entity.setSt3NombreOuvriersEtAutresHL2A(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_L2A"));
    entity.setSt3NombreOuvriersEtAutresFL2A(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_L2A"));
    entity.setSt3NombreOuvriersEtAutresHLA(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_LA"));
    entity.setSt3NombreOuvriersEtAutresFLA(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_LA"));
    entity.setSt3NombreOuvriersEtAutresHIR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_IR"));
    entity.setSt3NombreOuvriersEtAutresFIR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_IR"));
    entity.setSt3NombreOuvriersEtAutresHDR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_DR"));
    entity.setSt3NombreOuvriersEtAutresFDR(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_DR"));
    entity.setSt3NombreOuvriersEtAutresHAutres(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresH_Autres"));
    entity.setSt3NombreOuvriersEtAutresFAutres(FormUtils.getInteger(formData, "st_3_NombreOuvriersEtAutresF_Autres"));
}

@Transactional
public void updateEffectifsElevesST3(FormSt formSt, Map<String, Object> rawFormData) {
        Map<String, Object> formData = cleanFormData(rawFormData);

        // Réattacher formSt au contexte de persistance
        if (formSt.getId() != null) {
                formSt = formStRepository.getEntityManager().merge(formSt);
        } else {
                formStRepository.persist(formSt);
    }

    // Récupération ou création de l'objet parent
    EffectifEleveInscritSexeAnneeEtudeAgeRevolu parent = effectifElevesInscritRepository.find("formSt", formSt)
                    .firstResult();
    if (parent == null) {
            saveEffectifsElevesST3(formSt, formData);
            return;
    }

    // Récupération ou création de l'objet EffectifParAgeEtSexe
    EffectifParAgeEtSexe ageSexe = parent.getEffectifParAgeEtSexe();
    if (ageSexe == null) {
            ageSexe = new EffectifParAgeEtSexe();
            ageSexe.setFormSt(formSt);
            parent.setEffectifParAgeEtSexe(ageSexe);
            effectifParAgeEtSexeRepository.persist(ageSexe);
}

// Récupération ou création de l'objet EffectifParCategorieParticuliere
// EffectifParCategorieParticuliere cat =
// parent.getEffectifParCategorieParticuliere();
// if (cat == null) {
// cat = new EffectifParCategorieParticuliere();
// cat.setFormSt(formSt);
// parent.setEffectifParCategorieParticuliere(cat);
// effectifParCategorieParticuliereRepository.persist(cat);
// }

// Mise à jour des effectifs
updateEffectifsParAgeEtSexe(ageSexe, formData);
// updateEffectifsParCategorieParticuliere(cat, formData);
}

public void saveEffectifsElevesST3(FormSt formSt, Map<String, Object> formData) {
if (formSt.getId() == null) {
        formStRepository.persist(formSt);
}

    EffectifParAgeEtSexe ageSexe = new EffectifParAgeEtSexe();
    ageSexe.setFormSt(formSt);
    effectifParAgeEtSexeRepository.persist(ageSexe);

    EffectifParCategorieParticuliere cat = new EffectifParCategorieParticuliere();
    cat.setFormSt(formSt);
    effectifParCategorieParticuliereRepository.persist(cat);

EffectifEleveInscritSexeAnneeEtudeAgeRevolu entity = new EffectifEleveInscritSexeAnneeEtudeAgeRevolu();
entity.setFormSt(formSt);
entity.setEffectifParAgeEtSexe(ageSexe);
entity.setEffectifParCategorieParticuliere(cat);
effectifElevesInscritRepository.persist(entity);
}

private void updateEffectifsParAgeEtSexe(EffectifParAgeEtSexe ageSexe, Map<String, Object> formData) {
        String[] niveaux = { "7", "8", "1H", "2H", "3H", "4H" };
        String[] sexes = { "G", "F" };
        String[] ages = { "Moins12", "12", "13", "14", "15", "16", "17", "Plus17" };

        for (String n : niveaux) {
                for (String s : sexes) {
                        for (String a : ages) {
                                String key = String.format("EffectifEleves%s%s_%s", n, s, a);
                                Integer value = FormUtils.getInteger(formData, key);
                                if (value != null) {
                                        try {
                                                String setterName = "setEffectifEleves" + n + s + a;
                                                java.lang.reflect.Method method = ageSexe.getClass().getMethod(
                                                                setterName,
                                                                Integer.class);
                                                method.invoke(ageSexe, value);
                                        } catch (Exception e) {
                                                LOG.warnf("Pas de setter pour %s", key);
                                        }
                                }
                        }
                }
        }
}

private void updateEffectifsParCategorieParticuliere(EffectifParCategorieParticuliere cat,
                Map<String, Object> formData) {
        String[] niveaux = { "7", "8", "1H", "2H", "3H", "4H" };
        String[] sexes = { "G", "F" };
        String[] categories = {
                        "Redoublons", "Autochtone", "Orphelins", "Internat",
                        "Etrangers", "Refugies", "DeplacesInternes", "DeplacesExternes",
                        "ReIntegrant", "AvecHandicap"
        };

        for (String n : niveaux) {
                for (String s : sexes) {
                for (String c : categories) {
                        String key = String.format("EffectifEleves%s%s_%s", n, s, c);
                        Integer value = FormUtils.getInteger(formData, key);
                        if (value != null) {
                                try {
                                        String setterName = "setEffectifEleves" + n + s + c;
                                        java.lang.reflect.Method method = cat.getClass().getMethod(setterName,
                                                        Integer.class);
                                        method.invoke(cat, value);
                                } catch (Exception e) {
                                        LOG.warnf("Pas de setter pour %s", key);
                                }
                        }
                }
        }
}
}



    public void saveFormationST3(FormSt formSt, Map<String, Object> formulaire) {
        Formation entity = new Formation();
        entity.setFormSt(formSt);
        entity.setSt3EnseignantsFormesGenre(FormUtils.getInteger(formulaire, "st3_enseignants_formes_genre"));
        formationRepository.persist(entity);
    }


    public void saveResultatJuryNational(FormSt formSt, Map<String, Object> formulaire) {
            List<Map<String, Object>> resultats = (List<Map<String, Object>>) formulaire.get("resultatsJuryNational");
            if (resultats == null)
                    return;

            // Vérifier les entrées existantes pour éviter les doublons
            List<ResultatJuryNational> existing = resultatJuryNationalRepository.list("formSt", formSt);
            Map<String, ResultatJuryNational> byNomFiliere = new HashMap<>();

            for (ResultatJuryNational r : existing) {
                    if (r.getNomFiliere() != null) {
                            byNomFiliere.put(r.getNomFiliere(), r);
                    }
            }

            for (Map<String, Object> data : resultats) {
                    String nomFiliere = FormUtils.getString(data, "NomFiliere");

                    // Vérifier si une entrée avec le même nom de filière existe déjà
                    if (nomFiliere != null && byNomFiliere.containsKey(nomFiliere)) {
                            ResultatJuryNational entity = byNomFiliere.get(nomFiliere);
                            // Mettre à jour les champs
                            entity.setNombreParticipantsG(FormUtils.getInteger(data, "NombreParticipantsG"));
                            entity.setNombreParticipantsF(FormUtils.getInteger(data, "NombreParticipantsF"));
                            entity.setNombreReussitesG(FormUtils.getInteger(data, "NombreReussitesG"));
                            entity.setNombreReussitesF(FormUtils.getInteger(data, "NombreReussitesF"));
                            resultatJuryNationalRepository.persist(entity);
                    } else {
                            // Créer une nouvelle entrée
            ResultatJuryNational entity = new ResultatJuryNational();
            entity.setFormSt(formSt);
            entity.setNomFiliere(nomFiliere);
            entity.setNombreParticipantsG(FormUtils.getInteger(data, "NombreParticipantsG"));
            entity.setNombreParticipantsF(FormUtils.getInteger(data, "NombreParticipantsF"));
            entity.setNombreReussitesG(FormUtils.getInteger(data, "NombreReussitesG"));
            entity.setNombreReussitesF(FormUtils.getInteger(data, "NombreReussitesF"));
            resultatJuryNationalRepository.persist(entity);
        }
    }
}

@Transactional
public void updateResultatJuryNational(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = (List<Map<String, Object>>) formulaire.get("resultatsJuryNational");
        if (rows == null) {
                resultatJuryNationalRepository.delete("formSt", formSt);
                return;
        }

        // 1. Supprimer tous les résultats existants pour ce formulaire
        resultatJuryNationalRepository.delete("formSt", formSt);

    // 2. Créer tous les résultats à partir du payload
    for (Map<String, Object> data : rows) {
            ResultatJuryNational entity = new ResultatJuryNational();
            entity.setFormSt(formSt);
        entity.setNomFiliere(FormUtils.getString(data, "NomFiliere"));
        entity.setNombreParticipantsG(FormUtils.getInteger(data, "NombreParticipantsG"));
        entity.setNombreParticipantsF(FormUtils.getInteger(data, "NombreParticipantsF"));
        entity.setNombreReussitesG(FormUtils.getInteger(data, "NombreReussitesG"));
        entity.setNombreReussitesF(FormUtils.getInteger(data, "NombreReussitesF"));
        resultatJuryNationalRepository.persist(entity);
}
}

// ---- st3_resultat_examen_etat : 1 seule ligne par formulaire ----

public void saveResultatExamenEtat(FormSt formSt, Map<String, Object> formulaire) {
    List<Map<String, Object>> list = (List<Map<String, Object>>) formulaire.get("resultatsList");
    if (list == null || list.isEmpty()) {
        return;
    }

    // On ne garde que la première ligne
    Map<String, Object> data = list.get(0);

    // Vérifier si une entrée existe déjà pour ce formulaire
    ResultatExamenEtat entity = resultatExamenEtatRepository.find("formSt", formSt).firstResult();

    if (entity == null) {
            // Créer une nouvelle entrée
        entity = new ResultatExamenEtat();
        entity.setFormSt(formSt);
}

// Mettre à jour les champs
entity.setNomDuFiliere(FormUtils.getString(data, "NomDuFiliere"));
entity.setElevesInscritsG(FormUtils.getInteger(data, "ElevesInscritsG"));
entity.setElevesInscritsF(FormUtils.getInteger(data, "ElevesInscritsF"));
entity.setElevesPresentesG(FormUtils.getInteger(data, "ElevesPresentesG"));
entity.setElevesPresentesF(FormUtils.getInteger(data, "ElevesPresentesF"));
entity.setEquipement(FormUtils.getInteger(formulaire, "equipement"));

resultatExamenEtatRepository.persist(entity);
}

public void updateResultatExamenEtat(FormSt formSt, Map<String, Object> formulaire) {
    List<Map<String, Object>> list = (List<Map<String, Object>>) formulaire.get("resultatsList");

    if (list == null || list.isEmpty()) {
        // payload vide -> supprimer l’unique ligne existante pour ce formulaire
        resultatExamenEtatRepository.delete("formSt", formSt);
        return;
    }

    // On ne garde que la première ligne
    Map<String, Object> data = list.get(0);

    ResultatExamenEtat entity = resultatExamenEtatRepository.find("formSt", formSt).firstResult();
    if (entity == null) {
        entity = new ResultatExamenEtat();
        entity.setFormSt(formSt);
        resultatExamenEtatRepository.persist(entity); // insertion unique
    }

    // mise à jour (pas besoin de persist/merge si l'entité est managée)
    entity.setNomDuFiliere(FormUtils.getString(data, "NomDuFiliere"));
    entity.setElevesInscritsG(FormUtils.getInteger(data, "ElevesInscritsG"));
    entity.setElevesInscritsF(FormUtils.getInteger(data, "ElevesInscritsF"));
    entity.setElevesPresentesG(FormUtils.getInteger(data, "ElevesPresentesG"));
    entity.setElevesPresentesF(FormUtils.getInteger(data, "ElevesPresentesF"));
    entity.setEquipement(FormUtils.getInteger(formulaire, "equipement"));
}


    public void saveReseauxEnvironnement(FormSt formSt, Map<String, Object> formulaire) {
        ReseauxEnvironnement entity = new ReseauxEnvironnement();
        entity.setFormSt(formSt);
        entity.setSt3ParticipationRep(FormUtils.getBoolean(formulaire, "st3_participation_rep"));
        entity.setSt3ReseauxLocauxDirecteurs(FormUtils.getBoolean(formulaire, "st3_reseaux_locaux_directeurs"));
        entity.setSt3ChefParticipeRld(FormUtils.getBoolean(formulaire, "st3_chef_participe_rld"));
        entity.setSt3DisposeArbres(FormUtils.getBoolean(formulaire, "st3_dispose_arbres"));
        entity.setSt3NombreArbresPlantes(FormUtils.getInteger(formulaire, "st3_nombre_arbres_plantes"));
        entity.setSt3NombreEnseignantFormesSurAdministration1Soin(FormUtils.getInteger(formulaire, "st3_nombre_enseignant_formes_sur_administration_1_soin"));
        entity.setSt3CoinsDechets(FormUtils.getBoolean(formulaire, "st3_coins_dechets"));
        reseauxEnvironnementRepository.persist(entity);
    }

    public void saveRepartitionTempsFormation(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> tempsFormationList = (List<Map<String, Object>>) formulaire.get("tempsFormationList");
        if (tempsFormationList == null) return;
        for (Map<String, Object> data : tempsFormationList) {
            RepartitionTempsFormation entity = new RepartitionTempsFormation();
            entity.setFormSt(formSt);
            entity.setNomFiliere(FormUtils.getString(data, "NomFiliere"));
            entity.setNombreHeureFormationTheorique(FormUtils.getInteger(data, "NombreHeureFormationTheorique"));
            entity.setNombreHeureFormationPratique(FormUtils.getInteger(data, "NombreHeureFormationPratique"));
            entity.setNombreHeureFormationStage(FormUtils.getInteger(data, "NombreHeureFormationStage"));
            repartitionTempsFormationRepository.persist(entity);
        }
    }

    @Transactional
    public void updateRepartitionTempsFormation(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = FormUtils.getListOfMap(formulaire, "tempsFormationList");
        if (rows == null) {
                repartitionTempsFormationRepository.delete("formSt", formSt);
                return;
        }

        // 1. Supprimer toutes les répartitions existantes pour ce formulaire
        repartitionTempsFormationRepository.delete("formSt", formSt);

        // 2. Créer toutes les répartitions à partir du payload
    for (Map<String, Object> data : rows) {
            RepartitionTempsFormation entity = new RepartitionTempsFormation();
            entity.setFormSt(formSt);
        entity.setNomFiliere(FormUtils.getString(data, "NomFiliere"));
        entity.setNombreHeureFormationTheorique(FormUtils.getInteger(data, "NombreHeureFormationTheorique"));
        entity.setNombreHeureFormationPratique(FormUtils.getInteger(data, "NombreHeureFormationPratique"));
        entity.setNombreHeureFormationStage(FormUtils.getInteger(data, "NombreHeureFormationStage"));
        repartitionTempsFormationRepository.persist(entity);
    }
}


    public void savePersonnelEnseignantSexeQualification(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelEnseignantSexeQualification entity = new PersonnelEnseignantSexeQualification();
        entity.setFormSt(formSt);
        entity.setSt3NombreEnseigantSecondaireHMoinsD6(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_MoinsD6"));
        entity.setSt3NombreEnseigantSecondaireFMoinsD6(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_MoinsD6"));
        entity.setSt3NombreEnseigantSecondaireHP6(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_P6"));
        entity.setSt3NombreEnseigantSecondaireFP6(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_P6"));
        entity.setSt3NombreEnseigantSecondaireHA1(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_A1"));
        entity.setSt3NombreEnseigantSecondaireFA1(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_A1"));
        entity.setSt3NombreEnseigantSecondaireHG3(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_G3"));
        entity.setSt3NombreEnseigantSecondaireFG3(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_G3"));
        entity.setSt3NombreEnseigantSecondaireHL2(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_L2"));
        entity.setSt3NombreEnseigantSecondaireFL2(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_L2"));
        entity.setSt3NombreEnseigantSecondaireHL2A(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_L2A"));
        entity.setSt3NombreEnseigantSecondaireFL2A(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_L2A"));
        entity.setSt3NombreEnseigantSecondaireHLA(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_LA"));
        entity.setSt3NombreEnseigantSecondaireFLA(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_LA"));
        entity.setSt3NombreEnseigantSecondaireHIR(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_IR"));
        entity.setSt3NombreEnseigantSecondaireFIR(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_IR"));
        entity.setSt3NombreEnseigantSecondaireHDR(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_DR"));
        entity.setSt3NombreEnseigantSecondaireFDR(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_DR"));
        entity.setSt3NombreEnseigantSecondaireHAutres(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_Autres"));
        entity.setSt3NombreEnseigantSecondaireFAutres(FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_Autres"));
        entity.setSt3NombreEnseignantARetraite(FormUtils.getInteger(formulaire, "st_3_NombreEnseignantARetraite"));
        entity.setSt3NombreEnseignantNonPaye(FormUtils.getInteger(formulaire, "st_3_NombreEnseignantNonPaye"));
        personnelEnseignantSexeQualificationRepository.persist(entity);
    }

    public void updatePersonnelEnseignantSexeQualification(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelEnseignantSexeQualification entity = personnelEnseignantSexeQualificationRepository
                .find("formSt", formSt)
                .firstResult();
        if (entity == null) {
            savePersonnelEnseignantSexeQualification(formSt, formulaire);
            return;
        }

        entity.setSt3NombreEnseigantSecondaireHMoinsD6(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_MoinsD6"));
        entity.setSt3NombreEnseigantSecondaireFMoinsD6(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_MoinsD6"));
        entity.setSt3NombreEnseigantSecondaireHP6(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_P6"));
        entity.setSt3NombreEnseigantSecondaireFP6(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_P6"));
        entity.setSt3NombreEnseigantSecondaireHA1(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_A1"));
        entity.setSt3NombreEnseigantSecondaireFA1(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_A1"));
        entity.setSt3NombreEnseigantSecondaireHG3(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_G3"));
        entity.setSt3NombreEnseigantSecondaireFG3(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_G3"));
        entity.setSt3NombreEnseigantSecondaireHL2(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_L2"));
        entity.setSt3NombreEnseigantSecondaireFL2(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_L2"));
        entity.setSt3NombreEnseigantSecondaireHL2A(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_L2A"));
        entity.setSt3NombreEnseigantSecondaireFL2A(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_L2A"));
        entity.setSt3NombreEnseigantSecondaireHLA(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_LA"));
        entity.setSt3NombreEnseigantSecondaireFLA(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_LA"));
        entity.setSt3NombreEnseigantSecondaireHIR(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_IR"));
        entity.setSt3NombreEnseigantSecondaireFIR(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_IR"));
        entity.setSt3NombreEnseigantSecondaireHDR(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_DR"));
        entity.setSt3NombreEnseigantSecondaireFDR(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_DR"));
        entity.setSt3NombreEnseigantSecondaireHAutres(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireH_Autres"));
        entity.setSt3NombreEnseigantSecondaireFAutres(
                FormUtils.getInteger(formulaire, "st_3_NombreEnseigantSecondaireF_Autres"));
        entity.setSt3NombreEnseignantARetraite(FormUtils.getInteger(formulaire, "st_3_NombreEnseignantARetraite"));
        entity.setSt3NombreEnseignantNonPaye(FormUtils.getInteger(formulaire, "st_3_NombreEnseignantNonPaye"));
    }

    public void saveNoteSection(FormSt formSt, Map<String, Object> formulaire) {
        NoteSection entity = new NoteSection();
        entity.setFormSt(formSt);
        entity.setSt3Note(FormUtils.getString(formulaire, "st3_note"));
        entity.setSt3PvReunions(FormUtils.getString(formulaire, "st3_pv_reunions"));
        noteSectionRepository.persist(entity);
    }


    public void saveNombreLocauxCaracteristiqueEtatNatureToillette(FormSt formSt, Map<String, Object> formulaire) {
        NombreLocauxCaracteristiqueEtatNatureToillette entity = new NombreLocauxCaracteristiqueEtatNatureToillette();
        entity.setFormSt(formSt);
        entity.setSt3NombreLocauxSalleCoursPailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCours_dontDetruite_occupees"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseeDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialisee_dontDetruite_occupees"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Magasin_dontDetruite_occupees"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWC_dontDetruite_occupees"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoireDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Laboratoire_dontDetruite_occupees"));
        entity.setSt3NombreLocauxAutresPailleFeuillageBonEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxAutresPailleFeuillageMauvaisEtat(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresDontDetruiteOccupees(FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Autres_dontDetruite_occupees"));
        nombreLocauxCaracteristiqueEtatNatureToilletteRepository.persist(entity);
    }

    public void updateNombreLocauxCaracteristiqueEtatNatureToillette(FormSt formSt, Map<String, Object> formulaire) {
        NombreLocauxCaracteristiqueEtatNatureToillette entity = nombreLocauxCaracteristiqueEtatNatureToilletteRepository
                .find("formSt", formSt).firstResult();
        if (entity == null) {
            saveNombreLocauxCaracteristiqueEtatNatureToillette(formSt, formulaire);
            return;
        }

        entity.setSt3NombreLocauxSalleCoursPailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCoursPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSalleCoursDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_salleCours_dontDetruite_occupees"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialiseePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialiseePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxSpecialiseeDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_specialisee_dontDetruite_occupees"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratifPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxBureauAdministratifDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_MagasinPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxMagasinPailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_MagasinPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxMagasinDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Magasin_dontDetruite_occupees"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWCPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLatrineWCDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LatrineWC_dontDetruite_occupees"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_LaboratoirePaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxLaboratoireDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Laboratoire_dontDetruite_occupees"));
        entity.setSt3NombreLocauxAutresPailleFeuillageBonEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_AutresPaille/Feuillage_Bon_Etat"));
        entity.setSt3NombreLocauxAutresPailleFeuillageMauvaisEtat(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_AutresPaille/Feuillage_Mauvais_Etat"));
        entity.setSt3NombreLocauxAutresDontDetruiteOccupees(
                FormUtils.getInteger(formulaire, "st_3_NombreLocaux_Autres_dontDetruite_occupees"));
    }

    public void saveManuelDisponibleNiveauST3(FormSt formSt, Map<String, Object> formulaire) {
        ManuelDisponibleNiveau entity = new ManuelDisponibleNiveau();
        entity.setFormSt(formSt);
        
        // 7e année
        entity.setSt3ManuelFrancais7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_7eme_annee"));
        entity.setSt3ManuelMathematique7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_7eme_annee"));
        entity.setSt3ManuelSciences7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_7eme_annee"));
        entity.setSt3ManuelThemesTransversaux7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_7eme_annee"));
        entity.setSt3ManuelPourFiliere7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_7eme_annee"));
        entity.setSt3ManuelPourLapaix7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_7eme_annee"));
        entity.setSt3ManuelEducationCiviqueMorale7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_7eme_annee"));
        entity.setSt3ManuelAutre7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_7eme_annee"));
        // 8e année
        entity.setSt3ManuelFrancais8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_8eme_annee"));
        entity.setSt3ManuelMathematique8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_8eme_annee"));
        entity.setSt3ManuelSciences8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_8eme_annee"));
        entity.setSt3ManuelThemesTransversaux8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_8eme_annee"));
        entity.setSt3ManuelPourFiliere8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_8eme_annee"));
        entity.setSt3ManuelPourLapaix8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_8eme_annee"));
        entity.setSt3ManuelEducationCiviqueMorale8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_8eme_annee"));
        entity.setSt3ManuelAutre8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_8eme_annee"));
        // 1ère Humanité
        entity.setSt3ManuelFrancais1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_1eme_H_annee"));
        entity.setSt3ManuelMathematique1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_1eme_H_annee"));
        entity.setSt3ManuelSciences1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_1eme_H_annee"));
        entity.setSt3ManuelThemesTransversaux1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_1eme_H_annee"));
        entity.setSt3ManuelPourFiliere1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_1eme_H_annee"));
        entity.setSt3ManuelPourLapaix1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_1eme_H_annee"));
        entity.setSt3ManuelEducationCiviqueMorale1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_1eme_H_annee"));
        entity.setSt3ManuelAutre1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_1eme_H_annee"));
        // 2e Humanité
        entity.setSt3ManuelFrancais2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_2eme_H_annee"));
        entity.setSt3ManuelMathematique2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_2eme_H_annee"));
        entity.setSt3ManuelSciences2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_2eme_H_annee"));
        entity.setSt3ManuelThemesTransversaux2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_2eme_H_annee"));
        entity.setSt3ManuelPourFiliere2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_2eme_H_annee"));
        entity.setSt3ManuelPourLapaix2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_2eme_H_annee"));
        entity.setSt3ManuelEducationCiviqueMorale2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_2eme_H_annee"));
        entity.setSt3ManuelAutre2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_2eme_H_annee"));
        // 3e Humanité
        entity.setSt3ManuelFrancais3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_3eme_H_annee"));
        entity.setSt3ManuelMathematique3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_3eme_H_annee"));
        entity.setSt3ManuelSciences3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_3eme_H_annee"));
        entity.setSt3ManuelThemesTransversaux3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_3eme_H_annee"));
        entity.setSt3ManuelPourFiliere3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_3eme_H_annee"));
        entity.setSt3ManuelPourLapaix3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_3eme_H_annee"));
        entity.setSt3ManuelEducationCiviqueMorale3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_3eme_H_annee"));
        entity.setSt3ManuelAutre3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_3eme_H_annee"));
        // 4e Humanité
        entity.setSt3ManuelFrancais4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_4eme_H_annee"));
        entity.setSt3ManuelMathematique4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_4eme_H_annee"));
        entity.setSt3ManuelSciences4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_4eme_H_annee"));
        entity.setSt3ManuelThemesTransversaux4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_4eme_H_annee"));
        entity.setSt3ManuelPourFiliere4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_4eme_H_annee"));
        entity.setSt3ManuelPourLapaix4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_4eme_H_annee"));
        entity.setSt3ManuelEducationCiviqueMorale4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_4eme_H_annee"));
        entity.setSt3ManuelAutre4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_4eme_H_annee"));
        manuelDisponibleNiveauRepository.persist(entity);
    }


    public void updateManuelDisponibleNiveauST3(FormSt formSt, Map<String, Object> formulaire) {
        ManuelDisponibleNiveau entity = manuelDisponibleNiveauRepository.find("formSt", formSt).firstResult();
    if (entity == null) {
        saveManuelDisponibleNiveauST3(formSt, formulaire);
        return;
    }

    entity.setSt3ManuelFrancais7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_7eme_annee"));
    entity.setSt3ManuelMathematique7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_7eme_annee"));
    entity.setSt3ManuelSciences7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_7eme_annee"));
    entity.setSt3ManuelThemesTransversaux7emeAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_7eme_annee"));
    entity.setSt3ManuelPourFiliere7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_7eme_annee"));
    entity.setSt3ManuelPourLapaix7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_7eme_annee"));
    entity.setSt3ManuelEducationCiviqueMorale7emeAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_7eme_annee"));
    entity.setSt3ManuelAutre7emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_7eme_annee"));

    entity.setSt3ManuelFrancais8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_8eme_annee"));
    entity.setSt3ManuelMathematique8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_8eme_annee"));
    entity.setSt3ManuelSciences8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_8eme_annee"));
    entity.setSt3ManuelThemesTransversaux8emeAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_8eme_annee"));
    entity.setSt3ManuelPourFiliere8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_8eme_annee"));
    entity.setSt3ManuelPourLapaix8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_8eme_annee"));
    entity.setSt3ManuelEducationCiviqueMorale8emeAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_8eme_annee"));
    entity.setSt3ManuelAutre8emeAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_8eme_annee"));

    entity.setSt3ManuelFrancais1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_1eme_H_annee"));
    entity.setSt3ManuelMathematique1emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_1eme_H_annee"));
    entity.setSt3ManuelSciences1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_1eme_H_annee"));
    entity.setSt3ManuelThemesTransversaux1emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_1eme_H_annee"));
    entity.setSt3ManuelPourFiliere1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_1eme_H_annee"));
    entity.setSt3ManuelPourLapaix1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_1eme_H_annee"));
    entity.setSt3ManuelEducationCiviqueMorale1emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_1eme_H_annee"));
    entity.setSt3ManuelAutre1emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_1eme_H_annee"));

    entity.setSt3ManuelFrancais2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_2eme_H_annee"));
    entity.setSt3ManuelMathematique2emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_2eme_H_annee"));
    entity.setSt3ManuelSciences2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_2eme_H_annee"));
    entity.setSt3ManuelThemesTransversaux2emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_2eme_H_annee"));
    entity.setSt3ManuelPourFiliere2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_2eme_H_annee"));
    entity.setSt3ManuelPourLapaix2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_2eme_H_annee"));
    entity.setSt3ManuelEducationCiviqueMorale2emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_2eme_H_annee"));
    entity.setSt3ManuelAutre2emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_2eme_H_annee"));

    entity.setSt3ManuelFrancais3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_3eme_H_annee"));
    entity.setSt3ManuelMathematique3emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_3eme_H_annee"));
    entity.setSt3ManuelSciences3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_3eme_H_annee"));
    entity.setSt3ManuelThemesTransversaux3emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_3eme_H_annee"));
    entity.setSt3ManuelPourFiliere3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_3eme_H_annee"));
    entity.setSt3ManuelPourLapaix3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_3eme_H_annee"));
    entity.setSt3ManuelEducationCiviqueMorale3emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_3eme_H_annee"));
    entity.setSt3ManuelAutre3emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_3eme_H_annee"));

    entity.setSt3ManuelFrancais4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_francais_4eme_H_annee"));
    entity.setSt3ManuelMathematique4emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_Mathematique_4eme_H_annee"));
    entity.setSt3ManuelSciences4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Sciences_4eme_H_annee"));
    entity.setSt3ManuelThemesTransversaux4emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_ThemesTransversaux_4eme_H_annee"));
    entity.setSt3ManuelPourFiliere4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourFieliere_4eme_H_annee"));
    entity.setSt3ManuelPourLapaix4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_PourLapaix_4eme_H_annee"));
    entity.setSt3ManuelEducationCiviqueMorale4emeHAnnee(
            FormUtils.getInteger(formulaire, "st_3_manuel_EducationCiviqueMorale_4eme_H_annee"));
    entity.setSt3ManuelAutre4emeHAnnee(FormUtils.getInteger(formulaire, "st_3_manuel_Autre_4eme_H_annee"));
}


    public void saveInfrastructureActivitesST3(FormSt formSt, Map<String, Object> formulaire) {
        InfrastructureActivites entity = new InfrastructureActivites();
        entity.setFormSt(formSt);
        entity.setSt3ActivitesParascolaires(FormUtils.getBoolean(formulaire, "st3_activites_parascolaires"));
        entity.setSt3UnitePedagogique(FormUtils.getBoolean(formulaire, "st3_unite_pedagogique"));
        entity.setSt3GouvernementEleves(FormUtils.getBoolean(formulaire, "st3_gouvernement_eleves"));
        entity.setSt3PvReunions(FormUtils.getString(formulaire, "st3_pv_reunions"));
        infrastructureActivitesRepository.persist(entity);
    }


    public void saveEquipementsExistantsST3(FormSt formSt, Map<String, Object> formulaire) {
            List<Map<String, Object>> equipements = FormUtils.getListOfMap(formulaire, "equipementsExistantList");
            if (equipements == null)
                    return;

            // Vérifier les entrées existantes pour éviter les doublons
            List<EquipementExistant> existing = equipementExistantRepository.list("formSt", formSt);
            Map<String, EquipementExistant> byNomEquipement = new HashMap<>();

            for (EquipementExistant r : existing) {
                    if (r.getNomEquipement() != null) {
                            byNomEquipement.put(r.getNomEquipement(), r);
                    }
            }

            for (Map<String, Object> e : equipements) {
                    String nomEquipement = FormUtils.getString(e, "NomEquipement");

                    // Vérifier si une entrée avec le même nom d'équipement existe déjà
                    if (nomEquipement != null && byNomEquipement.containsKey(nomEquipement)) {
                            EquipementExistant entity = byNomEquipement.get(nomEquipement);
                            // Mettre à jour les champs
                            entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
                            Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
                            if (mauvais == null) {
                                    mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
                            }
                            entity.setNombreEquipementsMauvais(mauvais);
                            equipementExistantRepository.persist(entity);
                    } else {
                            // Créer une nouvelle entrée
            EquipementExistant entity = new EquipementExistant();
            entity.setFormSt(formSt);
            entity.setNomEquipement(nomEquipement);
            entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
            Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
            if (mauvais == null) {
                    mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
            }
            entity.setNombreEquipementsMauvais(mauvais);
            equipementExistantRepository.persist(entity);
        }
    }
}

@Transactional
public void updateEquipementsExistantsST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = FormUtils.getListOfMap(formulaire, "equipementsExistantList");
        if (rows == null) {
                equipementExistantRepository.delete("formSt", formSt);
                return;
        }

        // 1. Supprimer tous les équipements existants pour ce formulaire
        equipementExistantRepository.delete("formSt", formSt);

        // 2. Créer tous les équipements à partir du payload
        for (Map<String, Object> e : rows) {
            EquipementExistant entity = new EquipementExistant();
            entity.setFormSt(formSt);
        entity.setNomEquipement(FormUtils.getString(e, "NomEquipement"));
        entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
        Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
        if (mauvais == null) {
                mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
        }
        entity.setNombreEquipementsMauvais(mauvais);
        equipementExistantRepository.persist(entity);
}
}


public void saveEnregistrementEquipementsST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> equipements = FormUtils.getListOfMap(formulaire, "equipementsList");
        if (equipements == null)
                return;

        // Vérifier les entrées existantes pour éviter les doublons
        List<EnregistrementEquipement> existing = enregistrementEquipementRepository.list("formSt", formSt);
        Map<String, EnregistrementEquipement> byNomEquipement = new HashMap<>();

        for (EnregistrementEquipement r : existing) {
                if (r.getNomEquipement() != null) {
                        String key = r.getTypeAtelierOuLabo() + "_" + r.getNomEquipement();
                        byNomEquipement.put(key, r);
                }
        }

        for (Map<String, Object> e : equipements) {
            String typeAtelierOuLabo = FormUtils.getString(e, "TypeAtelierOuLabo");
            String nomEquipement = FormUtils.getString(e, "NomEquipement");
            String key = typeAtelierOuLabo + "_" + nomEquipement;

            // Vérifier si une entrée avec le même type et nom d'équipement existe déjà
            if (nomEquipement != null && byNomEquipement.containsKey(key)) {
                    EnregistrementEquipement entity = byNomEquipement.get(key);
                    // Mettre à jour les champs
                    entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
                    Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
                    if (mauvais == null) {
                            mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
                    }
                    entity.setNombreEquipementsMauvais(mauvais);
                    enregistrementEquipementRepository.persist(entity);
            } else {
                    // Créer une nouvelle entrée
                    EnregistrementEquipement entity = new EnregistrementEquipement();
                    entity.setFormSt(formSt);
                    entity.setTypeAtelierOuLabo(typeAtelierOuLabo);
                    entity.setNomEquipement(nomEquipement);
                    entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
                    Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
                    if (mauvais == null) {
                            mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
                    }
                    entity.setNombreEquipementsMauvais(mauvais);
                    enregistrementEquipementRepository.persist(entity);
            }
    }
}

@Transactional
public void updateEnregistrementEquipementsST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = FormUtils.getListOfMap(formulaire, "equipementsList");
    if (rows == null) {
        enregistrementEquipementRepository.delete("formSt", formSt);
        return;
    }

    // 1. Supprimer tous les équipements existants pour ce formulaire
    enregistrementEquipementRepository.delete("formSt", formSt);

    // 2. Créer tous les équipements à partir du payload
    for (Map<String, Object> e : rows) {
            EnregistrementEquipement entity = new EnregistrementEquipement();
            entity.setFormSt(formSt);
        entity.setTypeAtelierOuLabo(FormUtils.getString(e, "TypeAtelierOuLabo"));
        entity.setNomEquipement(FormUtils.getString(e, "NomEquipement"));
        entity.setNombreEquipementsBon(FormUtils.getInteger(e, "NombreEquipementsBon"));
        Integer mauvais = FormUtils.getInteger(e, "NombreEquipementsMauvais");
        if (mauvais == null) {
            mauvais = FormUtils.getInteger(e, "NombreEquipemenstMauvais");
    }
        entity.setNombreEquipementsMauvais(mauvais);
        enregistrementEquipementRepository.persist(entity);
    }
}

    //  A verifier

    public void saveElevesST3(FormSt formSt, Map<String, Object> formulaire) {
            List<Map<String, Object>> eleves = FormUtils.getListOfMap(formulaire, "elevesSortantsList");
            if (eleves == null)
                    return;

    // Vérifier les entrées existantes pour éviter les doublons
    List<Eleve> existing = eleveRepository.list("formSt", formSt);
    Map<String, Eleve> byNom = new HashMap<>();

    for (Eleve r : existing) {
            if (r.getNom() != null) {
                    byNom.put(r.getNom(), r);
            }
    }

    for (Map<String, Object> e : eleves) {
            String nom = FormUtils.getString(e, "Nom");

            // Vérifier si une entrée avec le même nom existe déjà
            if (nom != null && byNom.containsKey(nom)) {
                    Eleve entity = byNom.get(nom);
                    // Mettre à jour les champs
                    entity.setSexe(FormUtils.getString(e, "Sexe"));
                    entity.setAdresse(FormUtils.getString(e, "Adresse"));
                    entity.setTelephone(FormUtils.getString(e, "Telephone"));
                    entity.setTelephoneParent(FormUtils.getString(e, "TelephoneParent"));
                    entity.setDateNaissance(FormUtils.getString(e, "DateNaissance"));
                    entity.setFiliere(FormUtils.getString(e, "Filiere"));
                    entity.setEdition(FormUtils.getString(e, "Edition"));
                    entity.setObservation(FormUtils.getString(e, "Observation"));
                    eleveRepository.persist(entity);
            } else {
                    // Créer une nouvelle entrée
                    Eleve entity = new Eleve();
                    entity.setFormSt(formSt);
                    entity.setNom(nom);
                    entity.setSexe(FormUtils.getString(e, "Sexe"));
                    entity.setAdresse(FormUtils.getString(e, "Adresse"));
                    entity.setTelephone(FormUtils.getString(e, "Telephone"));
                    entity.setTelephoneParent(FormUtils.getString(e, "TelephoneParent"));
                    entity.setDateNaissance(FormUtils.getString(e, "DateNaissance"));
                    entity.setFiliere(FormUtils.getString(e, "Filiere"));
                    entity.setEdition(FormUtils.getString(e, "Edition"));
                    entity.setObservation(FormUtils.getString(e, "Observation"));
                    eleveRepository.persist(entity);
        }
    }
}

@Transactional
public void updateElevesST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = FormUtils.getListOfMap(formulaire, "elevesSortantsList");
        if (rows == null) {
                eleveRepository.delete("formSt", formSt);
                return;
        }

        // 1. Supprimer tous les élèves existants pour ce formulaire
        eleveRepository.delete("formSt", formSt);

        // 2. Créer tous les élèves à partir du payload
    for (Map<String, Object> data : rows) {
            Eleve entity = new Eleve();
            entity.setFormSt(formSt);
        entity.setNom(FormUtils.getString(data, "Nom"));
        entity.setSexe(FormUtils.getString(data, "Sexe"));
        entity.setAdresse(FormUtils.getString(data, "Adresse"));
        entity.setTelephone(FormUtils.getString(data, "Telephone"));
        entity.setTelephoneParent(FormUtils.getString(data, "TelephoneParent"));
        entity.setDateNaissance(FormUtils.getString(data, "DateNaissance"));
        entity.setFiliere(FormUtils.getString(data, "Filiere"));
        entity.setEdition(FormUtils.getString(data, "Edition"));
        entity.setObservation(FormUtils.getString(data, "Observation"));
        eleveRepository.persist(entity);
    }
}


public void saveDisponibiliteProgrammeNationalST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> programmes = FormUtils.getListOfMap(formulaire, "programmesList");
        if (programmes == null)
                return;

        // Vérifier les entrées existantes pour éviter les doublons
        List<DisponibiliteProgrammeNational> existing = disponibiliteProgrammeNationalRepository.list("formSt", formSt);
        Map<String, DisponibiliteProgrammeNational> byNomFiliere = new HashMap<>();

        for (DisponibiliteProgrammeNational r : existing) {
                if (r.getNomDuFiliere() != null) {
                        byNomFiliere.put(r.getNomDuFiliere(), r);
                }
        }

        for (Map<String, Object> p : programmes) {
                String nomFiliere = FormUtils.getString(p, "NomDuFiliere");

                // Vérifier si une entrée avec le même nom de filière existe déjà
                if (nomFiliere != null && byNomFiliere.containsKey(nomFiliere)) {
                        DisponibiliteProgrammeNational entity = byNomFiliere.get(nomFiliere);
                        // Mettre à jour les champs
                        entity.setEstDisponibiliteDansLeProgrammeNational(
                                        FormUtils.getBoolean(p, "EstDisponibiliteDansLeProgrammeNational"));
                        entity.setTypeDeProgrammeNational(FormUtils.getString(p, "TypeDeProgrammeNational"));
                        disponibiliteProgrammeNationalRepository.persist(entity);
                } else {
                        // Créer une nouvelle entrée
            DisponibiliteProgrammeNational entity = new DisponibiliteProgrammeNational();
            entity.setFormSt(formSt);
            entity.setNomDuFiliere(nomFiliere);
            entity.setEstDisponibiliteDansLeProgrammeNational(FormUtils.getBoolean(p, "EstDisponibiliteDansLeProgrammeNational"));
            entity.setTypeDeProgrammeNational(FormUtils.getString(p, "TypeDeProgrammeNational"));
            disponibiliteProgrammeNationalRepository.persist(entity);
        }
    }
}

@Transactional
public void updateDisponibiliteProgrammeNationalST3(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> rows = FormUtils.getListOfMap(formulaire, "programmesList");
        if (rows == null) {
                disponibiliteProgrammeNationalRepository.delete("formSt", formSt);
                return;
        }

    // 1. Supprimer toutes les disponibilités existantes pour ce formulaire
    disponibiliteProgrammeNationalRepository.delete("formSt", formSt);

    // 2. Créer toutes les disponibilités à partir du payload
    for (Map<String, Object> p : rows) {
            DisponibiliteProgrammeNational entity = new DisponibiliteProgrammeNational();
            entity.setFormSt(formSt);
        entity.setNomDuFiliere(FormUtils.getString(p, "NomDuFiliere"));
        entity.setEstDisponibiliteDansLeProgrammeNational(
                        FormUtils.getBoolean(p, "EstDisponibiliteDansLeProgrammeNational"));
        entity.setTypeDeProgrammeNational(FormUtils.getString(p, "TypeDeProgrammeNational"));
        disponibiliteProgrammeNationalRepository.persist(entity);
}
}

    public void saveDocumentationST3(FormSt formSt, Map<String, Object> formulaire) {
        Documentation entity = new Documentation();
        entity.setFormSt(formSt);
        entity.setSt3ManuelProcedure(FormUtils.getBoolean(formulaire, "st3_manuel_procedure"));
        entity.setSt3PlanCommunication(FormUtils.getBoolean(formulaire, "st3_plan_communication"));
        documentationRepository.persist(entity);
    }

    public void saveDualInputSectionST3(FormSt formSt, Map<String, Object> formulaire) {
        DualInputSection entity = new DualInputSection();
        entity.setFormSt(formSt);
        entity.setSt3FemmesEnseignantesRecrutees(FormUtils.getInteger(formulaire, "st3_femmes_enseignantes_recrutees"));
        entity.setSt3EnseignantsFormesGenre(FormUtils.getInteger(formulaire, "st3_enseignants_formes_genre"));
        dualInputSectionRepository.persist(entity);
    }

    public void updateFormationST3(FormSt formSt, Map<String, Object> formulaire) {
        Formation entity = formationRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveFormationST3(formSt, formulaire);
            return;
        }
        entity.setSt3EnseignantsFormesGenre(FormUtils.getInteger(formulaire, "st3_enseignants_formes_genre"));
    }

    public void updateReseauxEnvironnement(FormSt formSt, Map<String, Object> formulaire) {
        ReseauxEnvironnement entity = reseauxEnvironnementRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveReseauxEnvironnement(formSt, formulaire);
            return;
        }
        entity.setSt3ParticipationRep(FormUtils.getBoolean(formulaire, "st3_participation_rep"));
        entity.setSt3ReseauxLocauxDirecteurs(FormUtils.getBoolean(formulaire, "st3_reseaux_locaux_directeurs"));
        entity.setSt3ChefParticipeRld(FormUtils.getBoolean(formulaire, "st3_chef_participe_rld"));
        entity.setSt3DisposeArbres(FormUtils.getBoolean(formulaire, "st3_dispose_arbres"));
        entity.setSt3NombreArbresPlantes(FormUtils.getInteger(formulaire, "st3_nombre_arbres_plantes"));
        entity.setSt3NombreEnseignantFormesSurAdministration1Soin(
                FormUtils.getInteger(formulaire, "st3_nombre_enseignant_formes_sur_administration_1_soin"));
        entity.setSt3CoinsDechets(FormUtils.getBoolean(formulaire, "st3_coins_dechets"));
    }

    public void updateNoteSection(FormSt formSt, Map<String, Object> formulaire) {
        NoteSection entity = noteSectionRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveNoteSection(formSt, formulaire);
            return;
        }
        entity.setSt3Note(FormUtils.getString(formulaire, "st3_note"));
        entity.setSt3PvReunions(FormUtils.getString(formulaire, "st3_pv_reunions"));
    }

    public void updateInfrastructureActivitesST3(FormSt formSt, Map<String, Object> formulaire) {
        InfrastructureActivites entity = infrastructureActivitesRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveInfrastructureActivitesST3(formSt, formulaire);
            return;
        }
        entity.setSt3ActivitesParascolaires(FormUtils.getBoolean(formulaire, "st3_activites_parascolaires"));
        entity.setSt3UnitePedagogique(FormUtils.getBoolean(formulaire, "st3_unite_pedagogique"));
        entity.setSt3GouvernementEleves(FormUtils.getBoolean(formulaire, "st3_gouvernement_eleves"));
        entity.setSt3PvReunions(FormUtils.getString(formulaire, "st3_pv_reunions"));
    }

    public void updateDocumentationST3(FormSt formSt, Map<String, Object> formulaire) {
        Documentation entity = documentationRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveDocumentationST3(formSt, formulaire);
            return;
        }
        entity.setSt3ManuelProcedure(FormUtils.getBoolean(formulaire, "st3_manuel_procedure"));
        entity.setSt3PlanCommunication(FormUtils.getBoolean(formulaire, "st3_plan_communication"));
    }

    public void updateDualInputSectionST3(FormSt formSt, Map<String, Object> formulaire) {
        DualInputSection entity = dualInputSectionRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveDualInputSectionST3(formSt, formulaire);
            return;
        }
        entity.setSt3FemmesEnseignantesRecrutees(FormUtils.getInteger(formulaire, "st3_femmes_enseignantes_recrutees"));
        entity.setSt3EnseignantsFormesGenre(FormUtils.getInteger(formulaire, "st3_enseignants_formes_genre"));
    }

    private Map<String, Object> cleanFormData(Map<String, Object> raw) {
            Map<String, Object> cleaned = new HashMap<>();
            for (Map.Entry<String, Object> e : raw.entrySet()) {
                    String key = e.getKey();
                    if (key == null)
                            continue;

                    // 1. Trim des espaces
                    key = key.trim();

                    // 2. Remplacer les "/" par "_"
                    key = key.replace("/", "_");

                    // 3. Normaliser les tirets "Semi-dur" → "Semi_dur"
                    key = key.replace("-", "_");

                    // 4. Retirer doubles underscores éventuels
                    key = key.replaceAll("__+", "_");

                    cleaned.put(key, e.getValue());
            }
            return cleaned;
    }


}
