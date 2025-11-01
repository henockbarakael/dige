package org.epstesige.services.st2_service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.epstesige.dto.Form;
import org.epstesige.models.FormSt;
import org.epstesige.models.FormUtils;
import org.epstesige.models.st_2.*;
import org.epstesige.repositories.st2_repo.*;

@ApplicationScoped
public class St2FormSaverService {

    @Inject
    ClassesAutoriseesEtOrganiseesRepository classesAutoriseesEtOrganiseesRepository;
    @Inject
    ManuelsDisponiblesRepository manuelsDisponiblesRepository;
    @Inject
    GuidesPedagogiquesDisponiblesRepository guidesPedagogiquesDisponiblesRepository;
    @Inject
    PersonnelAdministratifEtOuvrierRepository personnelAdministratifEtOuvrierRepository;
    @Inject
    EtatDesLocauxRepository etatDesLocauxRepository;
    @Inject
    EtatDesLocauxSpecifiquesRepository etatDesLocauxSpecifiquesRepository;
    @Inject
    EquipementsAteliersOuLaboratoiresRepository equipementsRepository;
    @Inject
    EnvironnementEtDeveloppementRepository environnementRepository;
    @Inject
    ResultatsENAFEPSanteRepository resultatsENAFEPSanteRepository;
    @Inject
    EffectifsPreprimaireRepository effectifsPreprimaireRepository;
    @Inject
    EffectifsPremiereRepository effectifsPremiereRepository;
    @Inject
    EffectifsDeuxiemeRepository effectifsDeuxiemeRepository;
    @Inject
    EffectifsTroisiemeRepository effectifsTroisiemeRepository;
    @Inject
    EffectifsQuatriemeRepository effectifsQuatriemeRepository;
    @Inject
    EffectifsCinquiemeRepository effectifsCinquiemeRepository;
    @Inject
    EffectifsSixiemeRepository effectifsSixiemeRepository;

    @Inject
    RepartitionReleveRepository repartitionReleveRepository;

    @Inject
    RepartitionAffectationNiveauRepository repartitionAffectationNiveauRepository;

    @Inject
    RepartitionEnseignantsEligiblesRepository repartitionEnseignantsEligiblesRepository;



    public void saveSt2SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        saveClassesAutoriseesEtOrganiseesST2(formSt, formulaire);
        saveEffectifsPreprimaire(formSt, formulaire);
        saveEffectifsPremiere(formSt, formulaire);
        saveEffectifsDeuxieme(formSt, formulaire);
        saveEffectifsTroisieme(formSt, formulaire);
        saveEffectifsQuatrieme(formSt, formulaire);
        saveEffectifsCinquieme(formSt, formulaire);
        saveEffectifsSixieme(formSt, formulaire);
        saveManuelsST2(formSt, formulaire);
        saveGuidesST2(formSt, formulaire);
        savePersonnelAdministratifST2(formSt, formulaire);
        saveEtatDesLocauxST2(formSt, formulaire);
        saveEtatDesLocauxSpecifiquesST2(formSt, formulaire);
        saveEquipementsAteliersST2(formSt, formulaire);
        saveEnvironnementST2(formSt, formulaire);
        saveResultatsENAFEPST2(formSt, formulaire);
        saveRepartitionReleve(formSt, formulaire);
        saveRepartitionAffectationNiveau(formSt, formulaire);
        saveRepartitionEnseignantsEligibles(formSt, formulaire);
    }

    public void updateSt2SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        updateClassesAutoriseesEtOrganiseesST2(formSt, formulaire);
        updateEffectifsPreprimaire(formSt, formulaire);
        updateEffectifsPremiere(formSt, formulaire);
        updateEffectifsDeuxieme(formSt, formulaire);
        updateEffectifsTroisieme(formSt, formulaire);
        updateEffectifsQuatrieme(formSt, formulaire);
        updateEffectifsCinquieme(formSt, formulaire);
        updateEffectifsSixieme(formSt, formulaire);
        updateManuelsST2(formSt, formulaire);
        updateGuidesST2(formSt, formulaire);
        updatePersonnelAdministratifST2(formSt, formulaire);
        updateEtatDesLocauxST2(formSt, formulaire);
        updateEtatDesLocauxSpecifiquesST2(formSt, formulaire);
        updateEquipementsAteliersST2(formSt, formulaire);
        updateEnvironnementST2(formSt, formulaire);
        updateResultatsENAFEPST2(formSt, formulaire);
        updateRepartitionReleve(formSt, formulaire);
        updateRepartitionAffectationNiveau(formSt, formulaire);
        updateRepartitionEnseignantsEligibles(formSt, formulaire);
    }

    @Transactional
    public void initializeSt2SpecificFields(FormSt form) {
        // ClassesAutoriseesEtOrganisees
        ClassesAutoriseesEtOrganisees classesAutoriseesEtOrganisees = new ClassesAutoriseesEtOrganisees();
        classesAutoriseesEtOrganisees.setFormSt(form);
        classesAutoriseesEtOrganiseesRepository.persist(classesAutoriseesEtOrganisees);
        form.setClassesAutoriseesEtOrganiseesST2(classesAutoriseesEtOrganisees);

        // EffectifsPreprimaire
        EffectifsPreprimaire effectifsPreprimaire = new EffectifsPreprimaire();
        effectifsPreprimaire.setFormSt(form);
        effectifsPreprimaireRepository.persist(effectifsPreprimaire);
        form.setEffectifsPreprimaireST2(effectifsPreprimaire);

        // EffectifsPremiere
        EffectifsPremiere effectifsPremiere = new EffectifsPremiere();
        effectifsPremiere.setFormSt(form);
        effectifsPremiereRepository.persist(effectifsPremiere);
        form.setEffectifsPremiereST2(effectifsPremiere);

        // EffectifsDeuxieme
        EffectifsDeuxieme effectifsDeuxieme = new EffectifsDeuxieme();
        effectifsDeuxieme.setFormSt(form);
        effectifsDeuxiemeRepository.persist(effectifsDeuxieme);
        form.setEffectifsDeuxiemeST2(effectifsDeuxieme);

        // EffectifsTroisieme
        EffectifsTroisieme effectifsTroisieme = new EffectifsTroisieme();
        effectifsTroisieme.setFormSt(form);
        effectifsTroisiemeRepository.persist(effectifsTroisieme);
        form.setEffectifsTroisiemeST2(effectifsTroisieme);

        // EffectifsQuatrieme
        EffectifsQuatrieme effectifsQuatrieme = new EffectifsQuatrieme();
        effectifsQuatrieme.setFormSt(form);
        effectifsQuatriemeRepository.persist(effectifsQuatrieme);
        form.setEffectifsQuatriemeST2(effectifsQuatrieme);

        // EffectifsCinquieme
        EffectifsCinquieme effectifsCinquieme = new EffectifsCinquieme();
        effectifsCinquieme.setFormSt(form);
        effectifsCinquiemeRepository.persist(effectifsCinquieme);
        form.setEffectifsCinquiemeST2(effectifsCinquieme);

        // EffectifsSixieme
        EffectifsSixieme effectifsSixieme = new EffectifsSixieme();
        effectifsSixieme.setFormSt(form);
        effectifsSixiemeRepository.persist(effectifsSixieme);
        form.setEffectifsSixiemeST2(effectifsSixieme);

        // ManuelsDisponibles
        ManuelsDisponibles manuelsDisponibles = new ManuelsDisponibles();
        manuelsDisponibles.setFormSt(form);
        manuelsDisponiblesRepository.persist(manuelsDisponibles);
        form.setManuelsDisponiblesST2(manuelsDisponibles);

        // GuidesPedagogiquesDisponibles
        GuidesPedagogiquesDisponibles guidesPedagogiquesDisponibles = new GuidesPedagogiquesDisponibles();
        guidesPedagogiquesDisponibles.setFormSt(form);
        guidesPedagogiquesDisponiblesRepository.persist(guidesPedagogiquesDisponibles);
        form.setGuidesPedagogiquesDisponiblesST2(guidesPedagogiquesDisponibles);

        // PersonnelAdministratifEtOuvrier
        PersonnelAdministratifEtOuvrier personnelAdministratifEtOuvrier = new PersonnelAdministratifEtOuvrier();
        personnelAdministratifEtOuvrier.setFormSt(form);
        personnelAdministratifEtOuvrierRepository.persist(personnelAdministratifEtOuvrier);
        form.setPersonnelAdministratifEtOuvrierST2(personnelAdministratifEtOuvrier);

        // EtatDesLocaux
        EtatDesLocaux etatDesLocaux = new EtatDesLocaux();
        etatDesLocaux.setFormSt(form);
        etatDesLocauxRepository.persist(etatDesLocaux);
        form.setEtatDesLocauxST2(etatDesLocaux);

        // EtatDesLocauxSpecifiques
        EtatDesLocauxSpecifiques etatDesLocauxSpecifiques = new EtatDesLocauxSpecifiques();
        etatDesLocauxSpecifiques.setFormSt(form);
        etatDesLocauxSpecifiquesRepository.persist(etatDesLocauxSpecifiques);
        form.setEtatDesLocauxSpecifiquesST2(etatDesLocauxSpecifiques);

        // EquipementsAteliersOuLaboratoires
        List<EquipementsAteliersOuLaboratoires> equipementsList = new ArrayList<>();
        form.setEquipementsAteliersOuLaboratoiresST2(equipementsList);

        // EnvironnementEtDeveloppement
        EnvironnementEtDeveloppement environnementEtDeveloppement = new EnvironnementEtDeveloppement();
        environnementEtDeveloppement.setFormSt(form);
        environnementRepository.persist(environnementEtDeveloppement);
        form.setEnvironnementEtDeveloppementST2(environnementEtDeveloppement);

        // ResultatsENAFEPSante
        ResultatsENAFEPSante resultatsENAFEPSante = new ResultatsENAFEPSante();
        resultatsENAFEPSante.setFormSt(form);
        resultatsENAFEPSanteRepository.persist(resultatsENAFEPSante);
        form.setResultatsENAFEPSanteST2(resultatsENAFEPSante);

        // RepartitionReleve
        RepartitionReleve repartitionReleve = new RepartitionReleve();
        repartitionReleve.setFormSt(form);
        repartitionReleveRepository.persist(repartitionReleve);
        form.setRepartitionReleveST2(repartitionReleve);

        // RepartitionAffectationNiveau
        List<RepartitionAffectationNiveau> repartitionAffectationNiveauList = new ArrayList<>();
        for (int niveau = 1; niveau <= 6; niveau++) {
            RepartitionAffectationNiveau repartitionAffectationNiveau = new RepartitionAffectationNiveau();
            repartitionAffectationNiveau.setFormSt(form);
            repartitionAffectationNiveau.setNiveau(niveau); // Maintenant, cela fonctionnera
            repartitionAffectationNiveauRepository.persist(repartitionAffectationNiveau);
            repartitionAffectationNiveauList.add(repartitionAffectationNiveau);
        }
        form.setRepartitionAffectationNiveauST2(repartitionAffectationNiveauList);

        // RepartitionEnseignantsEligibles
        RepartitionEnseignantsEligibles repartitionEnseignantsEligibles = new RepartitionEnseignantsEligibles();
        repartitionEnseignantsEligibles.setFormSt(form);
        repartitionEnseignantsEligiblesRepository.persist(repartitionEnseignantsEligibles);
        form.setRepartitionEnseignantsEligiblesST2(repartitionEnseignantsEligibles);
    }

    public void saveRepartitionReleve(FormSt formSt, Map<String, Object> formulaire) {
        RepartitionReleve entity = new RepartitionReleve();
        entity.setFormSt(formSt);
        entity.setRelevePred4F(FormUtils.getString(formulaire, "releve_pred4_f"));
        entity.setRelevePred4H(FormUtils.getString(formulaire, "releve_pred4_h"));
        entity.setReleveD4F(FormUtils.getString(formulaire, "releve_d4_f"));
        entity.setReleveD4H(FormUtils.getString(formulaire, "releve_d4_h"));
        entity.setReleveD6F(FormUtils.getString(formulaire, "releve_d6_f"));
        entity.setReleveD6H(FormUtils.getString(formulaire, "releve_d6_h"));
        entity.setReleveP6F(FormUtils.getString(formulaire, "releve_p6_f"));
        entity.setReleveP6H(FormUtils.getString(formulaire, "releve_p6_h"));
        entity.setReleveAutresF(FormUtils.getString(formulaire, "releve_autres_f"));
        entity.setReleveAutresH(FormUtils.getString(formulaire, "releve_autres_h"));
        repartitionReleveRepository.persist(entity);
    }

    public void updateRepartitionReleve(FormSt formSt, Map<String, Object> formulaire) {
        RepartitionReleve entity = repartitionReleveRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveRepartitionReleve(formSt, formulaire);
            return;
        }

        entity.setRelevePred4F(FormUtils.getString(formulaire, "releve_pred4_f"));
        entity.setRelevePred4H(FormUtils.getString(formulaire, "releve_pred4_h"));
        entity.setReleveD4F(FormUtils.getString(formulaire, "releve_d4_f"));
        entity.setReleveD4H(FormUtils.getString(formulaire, "releve_d4_h"));
        entity.setReleveD6F(FormUtils.getString(formulaire, "releve_d6_f"));
        entity.setReleveD6H(FormUtils.getString(formulaire, "releve_d6_h"));
        entity.setReleveP6F(FormUtils.getString(formulaire, "releve_p6_f"));
        entity.setReleveP6H(FormUtils.getString(formulaire, "releve_p6_h"));
        entity.setReleveAutresF(FormUtils.getString(formulaire, "releve_autres_f"));
        entity.setReleveAutresH(FormUtils.getString(formulaire, "releve_autres_h"));
    }

    public void saveRepartitionAffectationNiveau(FormSt formSt, Map<String, Object> formulaire) {
        for (int niveau = 1; niveau <= 6; niveau++) {
            RepartitionAffectationNiveau entity = new RepartitionAffectationNiveau();
            entity.setFormSt(formSt);
            entity.setNiveau(niveau);

            String[] sexes = {"f", "h"};
            String[] niveauxOrigine = {"autres", "d4", "d6", "p6", "pred4"};

            for (String sexe : sexes) {
                for (String origine : niveauxOrigine) {
                    String key = String.format("st2_class_affectation_%d%s_%s", niveau, sexe, origine);
                    String value = FormUtils.getString(formulaire, key);
                    entity.setValue(sexe, origine, value);
                }
            }

            repartitionAffectationNiveauRepository.persist(entity);
        }
    }

    public void updateRepartitionAffectationNiveau(FormSt formSt, Map<String, Object> formulaire) {
        // Récupérer les entités existantes pour ce formulaire
        List<RepartitionAffectationNiveau> existingEntities = 
            repartitionAffectationNiveauRepository.list("formSt", formSt);
        
        // Si aucune entité existante, créer toutes les entrées
        if (existingEntities.isEmpty()) {
            saveRepartitionAffectationNiveau(formSt, formulaire);
            return;
        }

        // Mettre à jour chaque niveau (1 à 6)
        for (int niveau = 1; niveau <= 6; niveau++) {
            RepartitionAffectationNiveau entity = repartitionAffectationNiveauRepository
                    .find("formSt = ?1 and niveau = ?2", formSt, niveau)
                    .firstResult();

            if (entity == null) {
                entity = new RepartitionAffectationNiveau();
                entity.setFormSt(formSt);
                entity.setNiveau(niveau);
                repartitionAffectationNiveauRepository.persist(entity);
            }

            String[] sexes = {"f", "h"};
            String[] niveauxOrigine = { "autres", "d4", "d6", "p6", "pred4" };
            for (String sexe : sexes) {
                for (String origine : niveauxOrigine) {
                    String key = String.format("st2_class_affectation_%d%s_%s", niveau, sexe, origine);
                    String value = FormUtils.getString(formulaire, key);
                    entity.setValue(sexe, origine, value);
                }
            }
        }

        // for (int niveau = 1; niveau <= 6; niveau++) {
        // RepartitionAffectationNiveau entity;

        // // Trouver l'entité existante pour ce niveau
        // if (niveau <= existingEntities.size()) {
        // entity = existingEntities.get(niveau - 1);
        // } else {
        // // Créer une nouvelle entité si elle n'existe pas
        // entity = new RepartitionAffectationNiveau();
        // entity.setFormSt(formSt);
        // entity.setNiveau(niveau);
        // }

        // String[] sexes = {"f", "h"};
        // String[] niveauxOrigine = {"autres", "d4", "d6", "p6", "pred4"};

        // // Mettre à jour toutes les valeurs
        // for (String sexe : sexes) {
        // for (String origine : niveauxOrigine) {
        // String key = String.format("st2_class_affectation_%d%s_%s", niveau, sexe,
        // origine);
        // String value = FormUtils.getString(formulaire, key);
        // entity.setValue(sexe, origine, value);
        // }
        // }

        // // Persister si nouvelle entité
        // if (niveau > existingEntities.size()) {
        // repartitionAffectationNiveauRepository.persist(entity);
        // }
        // }
    }
    
    public void saveRepartitionEnseignantsEligibles(FormSt formSt, Map<String, Object> formulaire) {
        RepartitionEnseignantsEligibles entity = new RepartitionEnseignantsEligibles();
        entity.setFormSt(formSt);
        entity.setNbEnseignantsEligiblesRetraite(FormUtils.getString(formulaire, "st2_nb_enseignants_eligibles_retraite"));
        repartitionEnseignantsEligiblesRepository.persist(entity);
    }

    public void updateRepartitionEnseignantsEligibles(FormSt formSt, Map<String, Object> formulaire) {
        // Récupérer l'entité existante
        RepartitionEnseignantsEligibles entity = 
            repartitionEnseignantsEligiblesRepository.find("formSt", formSt).firstResult();
        
        if (entity == null) {
            // Si aucune entité existante, en créer une nouvelle
            saveRepartitionEnseignantsEligibles(formSt, formulaire);
        } else {
            // Mettre à jour la valeur existante
            entity.setNbEnseignantsEligiblesRetraite(
                FormUtils.getString(formulaire, "st2_nb_enseignants_eligibles_retraite")
            );
        }
    }





        public void saveClassesAutoriseesEtOrganiseesST2(FormSt formSt, Map<String, Object> formulaire) {
            ClassesAutoriseesEtOrganisees entity = new ClassesAutoriseesEtOrganisees();
            entity.setFormSt(formSt);

            entity.setNombreClassesOrganise0(FormUtils.getString(formulaire, "st2_nombre_classes_organise_0"));
            entity.setNombreClassesAutorise0(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_0"));

            entity.setNombreClassesOrganise1(FormUtils.getString(formulaire, "st2_nombre_classes_organise_1"));
            entity.setNombreClassesAutorise1(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_1"));

            entity.setNombreClassesOrganise2(FormUtils.getString(formulaire, "st2_nombre_classes_organise_2"));
            entity.setNombreClassesAutorise2(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_2"));

            entity.setNombreClassesOrganise3(FormUtils.getString(formulaire, "st2_nombre_classes_organise_3"));
            entity.setNombreClassesAutorise3(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_3"));

            entity.setNombreClassesOrganise4(FormUtils.getString(formulaire, "st2_nombre_classes_organise_4"));
            entity.setNombreClassesAutorise4(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_4"));

            entity.setNombreClassesOrganise5(FormUtils.getString(formulaire, "st2_nombre_classes_organise_5"));
            entity.setNombreClassesAutorise5(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_5"));

            entity.setNombreClassesOrganise6(FormUtils.getString(formulaire, "st2_nombre_classes_organise_6"));
            entity.setNombreClassesAutorise6(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_6"));

            classesAutoriseesEtOrganiseesRepository.persist(entity);
        }

        public void updateClassesAutoriseesEtOrganiseesST2(FormSt formSt, Map<String, Object> formulaire) {
            ClassesAutoriseesEtOrganisees entity = classesAutoriseesEtOrganiseesRepository.find("formSt", formSt).firstResult();
            if (entity == null) {
                saveClassesAutoriseesEtOrganiseesST2(formSt, formulaire);
                return;
            }

            entity.setNombreClassesOrganise0(FormUtils.getString(formulaire, "st2_nombre_classes_organise_0"));
            entity.setNombreClassesAutorise0(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_0"));

            entity.setNombreClassesOrganise1(FormUtils.getString(formulaire, "st2_nombre_classes_organise_1"));
            entity.setNombreClassesAutorise1(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_1"));

            entity.setNombreClassesOrganise2(FormUtils.getString(formulaire, "st2_nombre_classes_organise_2"));
            entity.setNombreClassesAutorise2(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_2"));

            entity.setNombreClassesOrganise3(FormUtils.getString(formulaire, "st2_nombre_classes_organise_3"));
            entity.setNombreClassesAutorise3(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_3"));

            entity.setNombreClassesOrganise4(FormUtils.getString(formulaire, "st2_nombre_classes_organise_4"));
            entity.setNombreClassesAutorise4(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_4"));

            entity.setNombreClassesOrganise5(FormUtils.getString(formulaire, "st2_nombre_classes_organise_5"));
            entity.setNombreClassesAutorise5(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_5"));

            entity.setNombreClassesOrganise6(FormUtils.getString(formulaire, "st2_nombre_classes_organise_6"));
            entity.setNombreClassesAutorise6(FormUtils.getString(formulaire, "st2_nombre_classes_autorise_6"));
            classesAutoriseesEtOrganiseesRepository.persist(entity);

        }

    public void saveEffectifsPreprimaire(FormSt formSt, Map<String, Object> formulaire) {
            EffectifsPreprimaire entity = new EffectifsPreprimaire();
            entity.setFormSt(formSt);

            entity.setNombrePreprimaireGMoins6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_moins6"));
            entity.setNombrePreprimaireFMoins6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_moins6"));
            entity.setNombrePreprimaireG6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_6"));
            entity.setNombrePreprimaireF6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_6"));
            entity.setNombrePreprimaireG7(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_7"));
            entity.setNombrePreprimaireF7(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_7"));
            entity.setNombrePreprimaireG8(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_8"));
            entity.setNombrePreprimaireF8(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_8"));
            entity.setNombrePreprimaireG9(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_9"));
            entity.setNombrePreprimaireF9(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_9"));
            entity.setNombrePreprimaireG10(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_10"));
            entity.setNombrePreprimaireF10(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_10"));
            entity.setNombrePreprimaireG11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_11"));
            entity.setNombrePreprimaireF11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_11"));
            entity.setNombrePreprimaireGPlus11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_plus11"));
            entity.setNombrePreprimaireFPlus11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_plus11"));

            entity.setNombrePreprimaireGRedoublons(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_redoublons"));
            entity.setNombrePreprimaireFRedoublons(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_redoublons"));
            entity.setNombrePreprimaireGInternants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_internants"));
            entity.setNombrePreprimaireFInternants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_internants"));
            entity.setNombrePreprimaireGOrphelins(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_orphelins"));
            entity.setNombrePreprimaireFOrphelins(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_orphelins"));
            entity.setNombrePreprimaireGAutochtone(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_autochtone"));
            entity.setNombrePreprimaireFAutochtone(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_autochtone"));
            entity.setNombrePreprimaireGEtrangers(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_etrangers"));
            entity.setNombrePreprimaireFEtrangers(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_etrangers"));
            entity.setNombrePreprimaireGRefugies(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_refugies"));
            entity.setNombrePreprimaireFRefugies(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_refugies"));
            entity.setNombrePreprimaireGDeplaces(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_deplaces"));
            entity.setNombrePreprimaireFDeplaces(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_deplaces"));
            entity.setNombrePreprimaireGReintegrants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_reintegrants"));
            entity.setNombrePreprimaireFReintegrants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_reintegrants"));
            entity.setNombrePreprimaireGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_avec_handicap"));
            entity.setNombrePreprimaireFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_avec_handicap"));

            effectifsPreprimaireRepository.persist(entity);
        }

    public void updateEffectifsPreprimaire(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsPreprimaire entity = effectifsPreprimaireRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsPreprimaire(formSt, formulaire);
            return;
        }
    
        entity.setNombrePreprimaireGMoins6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_moins6"));
        entity.setNombrePreprimaireFMoins6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_moins6"));
        entity.setNombrePreprimaireG6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_6"));
        entity.setNombrePreprimaireF6(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_6"));
        entity.setNombrePreprimaireG7(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_7"));
        entity.setNombrePreprimaireF7(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_7"));
        entity.setNombrePreprimaireG8(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_8"));
        entity.setNombrePreprimaireF8(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_8"));
        entity.setNombrePreprimaireG9(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_9"));
        entity.setNombrePreprimaireF9(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_9"));
        entity.setNombrePreprimaireG10(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_10"));
        entity.setNombrePreprimaireF10(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_10"));
        entity.setNombrePreprimaireG11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_11"));
        entity.setNombrePreprimaireF11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_11"));
        entity.setNombrePreprimaireGPlus11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_plus11"));
        entity.setNombrePreprimaireFPlus11(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_plus11"));

        entity.setNombrePreprimaireGRedoublons(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_redoublons"));
        entity.setNombrePreprimaireFRedoublons(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_redoublons"));
        entity.setNombrePreprimaireGInternants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_internants"));
        entity.setNombrePreprimaireFInternants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_internants"));
        entity.setNombrePreprimaireGOrphelins(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_orphelins"));
        entity.setNombrePreprimaireFOrphelins(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_orphelins"));
        entity.setNombrePreprimaireGAutochtone(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_autochtone"));
        entity.setNombrePreprimaireFAutochtone(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_autochtone"));
        entity.setNombrePreprimaireGEtrangers(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_etrangers"));
        entity.setNombrePreprimaireFEtrangers(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_etrangers"));
        entity.setNombrePreprimaireGRefugies(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_refugies"));
        entity.setNombrePreprimaireFRefugies(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_refugies"));
        entity.setNombrePreprimaireGDeplaces(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_deplaces"));
        entity.setNombrePreprimaireFDeplaces(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_deplaces"));
        entity.setNombrePreprimaireGReintegrants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_reintegrants"));
        entity.setNombrePreprimaireFReintegrants(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_reintegrants"));
        entity.setNombrePreprimaireGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_preprimaire_g_dont_avec_handicap"));
        entity.setNombrePreprimaireFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_preprimaire_f_dont_avec_handicap"));
        effectifsPreprimaireRepository.persist(entity);
        
    }


        public void saveEffectifsPremiere(FormSt formSt, Map<String, Object> formulaire) {
            EffectifsPremiere entity = new EffectifsPremiere();
            entity.setFormSt(formSt);

            entity.setNombrePremiereGMoins6(FormUtils.getString(formulaire, "st2_nombre_premiere_g_moins6"));
            entity.setNombrePremiereFMoins6(FormUtils.getString(formulaire, "st2_nombre_premiere_f_moins6"));
            entity.setNombrePremiereG6(FormUtils.getString(formulaire, "st2_nombre_premiere_g_6"));
            entity.setNombrePremiereF6(FormUtils.getString(formulaire, "st2_nombre_premiere_f_6"));
            entity.setNombrePremiereG7(FormUtils.getString(formulaire, "st2_nombre_premiere_g_7"));
            entity.setNombrePremiereF7(FormUtils.getString(formulaire, "st2_nombre_premiere_f_7"));
            entity.setNombrePremiereG8(FormUtils.getString(formulaire, "st2_nombre_premiere_g_8"));
            entity.setNombrePremiereF8(FormUtils.getString(formulaire, "st2_nombre_premiere_f_8"));
            entity.setNombrePremiereG9(FormUtils.getString(formulaire, "st2_nombre_premiere_g_9"));
            entity.setNombrePremiereF9(FormUtils.getString(formulaire, "st2_nombre_premiere_f_9"));
            entity.setNombrePremiereG10(FormUtils.getString(formulaire, "st2_nombre_premiere_g_10"));
            entity.setNombrePremiereF10(FormUtils.getString(formulaire, "st2_nombre_premiere_f_10"));
            entity.setNombrePremiereG11(FormUtils.getString(formulaire, "st2_nombre_premiere_g_11"));
            entity.setNombrePremiereF11(FormUtils.getString(formulaire, "st2_nombre_premiere_f_11"));
            entity.setNombrePremiereGPlus11(FormUtils.getString(formulaire, "st2_nombre_premiere_g_plus11"));
            entity.setNombrePremiereFPlus11(FormUtils.getString(formulaire, "st2_nombre_premiere_f_plus11"));

            entity.setNombrePremiereGRedoublons(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_redoublons"));
            entity.setNombrePremiereFRedoublons(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_redoublons"));
            entity.setNombrePremiereGInternants(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_internants"));
            entity.setNombrePremiereFInternants(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_internants"));
            entity.setNombrePremiereGOrphelins(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_orphelins"));
            entity.setNombrePremiereFOrphelins(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_orphelins"));
            entity.setNombrePremiereGAutochtone(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_autochtone"));
            entity.setNombrePremiereFAutochtone(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_autochtone"));
            entity.setNombrePremiereGEtrangers(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_etrangers"));
            entity.setNombrePremiereFEtrangers(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_etrangers"));
            entity.setNombrePremiereGRefugies(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_refugies"));
            entity.setNombrePremiereFRefugies(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_refugies"));
            entity.setNombrePremiereGDeplaces(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_deplaces"));
            entity.setNombrePremiereFDeplaces(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_deplaces"));
            entity.setNombrePremiereGReintegrants(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_reintegrants"));
            entity.setNombrePremiereFReintegrants(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_reintegrants"));
            entity.setNombrePremiereGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_avec_handicap"));
            entity.setNombrePremiereFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_avec_handicap"));

            effectifsPremiereRepository.persist(entity);
        }

        public void updateEffectifsPremiere(FormSt formSt, Map<String, Object> formulaire) {
            EffectifsPremiere entity = effectifsPremiereRepository.find("formSt", formSt).firstResult();
            if (entity == null) {
                saveEffectifsPremiere(formSt, formulaire);
                return;
            }
         
            entity.setNombrePremiereGMoins6(FormUtils.getString(formulaire, "st2_nombre_premiere_g_moins6"));
            entity.setNombrePremiereFMoins6(FormUtils.getString(formulaire, "st2_nombre_premiere_f_moins6"));
            entity.setNombrePremiereG6(FormUtils.getString(formulaire, "st2_nombre_premiere_g_6"));
            entity.setNombrePremiereF6(FormUtils.getString(formulaire, "st2_nombre_premiere_f_6"));
            entity.setNombrePremiereG7(FormUtils.getString(formulaire, "st2_nombre_premiere_g_7"));
            entity.setNombrePremiereF7(FormUtils.getString(formulaire, "st2_nombre_premiere_f_7"));
            entity.setNombrePremiereG8(FormUtils.getString(formulaire, "st2_nombre_premiere_g_8"));
            entity.setNombrePremiereF8(FormUtils.getString(formulaire, "st2_nombre_premiere_f_8"));
            entity.setNombrePremiereG9(FormUtils.getString(formulaire, "st2_nombre_premiere_g_9"));
            entity.setNombrePremiereF9(FormUtils.getString(formulaire, "st2_nombre_premiere_f_9"));
            entity.setNombrePremiereG10(FormUtils.getString(formulaire, "st2_nombre_premiere_g_10"));
            entity.setNombrePremiereF10(FormUtils.getString(formulaire, "st2_nombre_premiere_f_10"));
            entity.setNombrePremiereG11(FormUtils.getString(formulaire, "st2_nombre_premiere_g_11"));
            entity.setNombrePremiereF11(FormUtils.getString(formulaire, "st2_nombre_premiere_f_11"));
            entity.setNombrePremiereGPlus11(FormUtils.getString(formulaire, "st2_nombre_premiere_g_plus11"));
            entity.setNombrePremiereFPlus11(FormUtils.getString(formulaire, "st2_nombre_premiere_f_plus11"));

            entity.setNombrePremiereGRedoublons(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_redoublons"));
            entity.setNombrePremiereFRedoublons(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_redoublons"));
            entity.setNombrePremiereGInternants(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_internants"));
            entity.setNombrePremiereFInternants(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_internants"));
            entity.setNombrePremiereGOrphelins(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_orphelins"));
            entity.setNombrePremiereFOrphelins(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_orphelins"));
            entity.setNombrePremiereGAutochtone(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_autochtone"));
            entity.setNombrePremiereFAutochtone(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_autochtone"));
            entity.setNombrePremiereGEtrangers(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_etrangers"));
            entity.setNombrePremiereFEtrangers(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_etrangers"));
            entity.setNombrePremiereGRefugies(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_refugies"));
            entity.setNombrePremiereFRefugies(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_refugies"));
            entity.setNombrePremiereGDeplaces(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_deplaces"));
            entity.setNombrePremiereFDeplaces(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_deplaces"));
            entity.setNombrePremiereGReintegrants(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_reintegrants"));
            entity.setNombrePremiereFReintegrants(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_reintegrants"));
            entity.setNombrePremiereGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_premiere_g_dont_avec_handicap"));
            entity.setNombrePremiereFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_premiere_f_dont_avec_handicap"));
            effectifsPremiereRepository.persist(entity);
            
        }




    public void saveEffectifsDeuxieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsDeuxieme entity = new EffectifsDeuxieme();
        entity.setFormSt(formSt);

        entity.setNombreDeuxiemeGMoins6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_moins6"));
        entity.setNombreDeuxiemeFMoins6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_moins6"));
        entity.setNombreDeuxiemeG6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_6"));
        entity.setNombreDeuxiemeF6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_6"));
        entity.setNombreDeuxiemeG7(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_7"));
        entity.setNombreDeuxiemeF7(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_7"));
        entity.setNombreDeuxiemeG8(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_8"));
        entity.setNombreDeuxiemeF8(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_8"));
        entity.setNombreDeuxiemeG9(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_9"));
        entity.setNombreDeuxiemeF9(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_9"));
        entity.setNombreDeuxiemeG10(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_10"));
        entity.setNombreDeuxiemeF10(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_10"));
        entity.setNombreDeuxiemeG11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_11"));
        entity.setNombreDeuxiemeF11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_11"));
        entity.setNombreDeuxiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_plus11"));
        entity.setNombreDeuxiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_plus11"));

        entity.setNombreDeuxiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_redoublons"));
        entity.setNombreDeuxiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_redoublons"));
        entity.setNombreDeuxiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_internants"));
        entity.setNombreDeuxiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_internants"));
        entity.setNombreDeuxiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_orphelins"));
        entity.setNombreDeuxiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_orphelins"));
        entity.setNombreDeuxiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_autochtone"));
        entity.setNombreDeuxiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_autochtone"));
        entity.setNombreDeuxiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_etrangers"));
        entity.setNombreDeuxiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_etrangers"));
        entity.setNombreDeuxiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_refugies"));
        entity.setNombreDeuxiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_refugies"));
        entity.setNombreDeuxiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_deplaces"));
        entity.setNombreDeuxiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_deplaces"));
        entity.setNombreDeuxiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_reintegrants"));
        entity.setNombreDeuxiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_reintegrants"));
        entity.setNombreDeuxiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_avec_handicap"));
        entity.setNombreDeuxiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_avec_handicap"));


        effectifsDeuxiemeRepository.persist(entity);
    }

    public void updateEffectifsDeuxieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsDeuxieme entity = effectifsDeuxiemeRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsDeuxieme(formSt, formulaire);
            return;
        }
     
        entity.setNombreDeuxiemeGMoins6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_moins6"));
        entity.setNombreDeuxiemeFMoins6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_moins6"));
        entity.setNombreDeuxiemeG6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_6"));
        entity.setNombreDeuxiemeF6(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_6"));
        entity.setNombreDeuxiemeG7(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_7"));
        entity.setNombreDeuxiemeF7(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_7"));
        entity.setNombreDeuxiemeG8(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_8"));
        entity.setNombreDeuxiemeF8(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_8"));
        entity.setNombreDeuxiemeG9(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_9"));
        entity.setNombreDeuxiemeF9(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_9"));
        entity.setNombreDeuxiemeG10(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_10"));
        entity.setNombreDeuxiemeF10(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_10"));
        entity.setNombreDeuxiemeG11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_11"));
        entity.setNombreDeuxiemeF11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_11"));
        entity.setNombreDeuxiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_plus11"));
        entity.setNombreDeuxiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_plus11"));

        entity.setNombreDeuxiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_redoublons"));
        entity.setNombreDeuxiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_redoublons"));
        entity.setNombreDeuxiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_internants"));
        entity.setNombreDeuxiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_internants"));
        entity.setNombreDeuxiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_orphelins"));
        entity.setNombreDeuxiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_orphelins"));
        entity.setNombreDeuxiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_autochtone"));
        entity.setNombreDeuxiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_autochtone"));
        entity.setNombreDeuxiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_etrangers"));
        entity.setNombreDeuxiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_etrangers"));
        entity.setNombreDeuxiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_refugies"));
        entity.setNombreDeuxiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_refugies"));
        entity.setNombreDeuxiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_deplaces"));
        entity.setNombreDeuxiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_deplaces"));
        entity.setNombreDeuxiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_reintegrants"));
        entity.setNombreDeuxiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_reintegrants"));
        entity.setNombreDeuxiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_deuxieme_g_dont_avec_handicap"));
        entity.setNombreDeuxiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_deuxieme_f_dont_avec_handicap"));
        effectifsDeuxiemeRepository.persist(entity);
        
    }


    public void saveEffectifsTroisieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsTroisieme entity = new EffectifsTroisieme();
        entity.setFormSt(formSt);

        entity.setNombreTroisiemeGMoins6(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_moins6"));
        entity.setNombreTroisiemeFMoins6(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_moins6"));
        entity.setNombreTroisiemeG6(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_6"));
        entity.setNombreTroisiemeF6(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_6"));
        entity.setNombreTroisiemeG7(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_7"));
        entity.setNombreTroisiemeF7(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_7"));
        entity.setNombreTroisiemeG8(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_8"));
        entity.setNombreTroisiemeF8(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_8"));
        entity.setNombreTroisiemeG9(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_9"));
        entity.setNombreTroisiemeF9(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_9"));
        entity.setNombreTroisiemeG10(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_10"));
        entity.setNombreTroisiemeF10(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_10"));
        entity.setNombreTroisiemeG11(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_11"));
        entity.setNombreTroisiemeF11(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_11"));
        entity.setNombreTroisiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_plus11"));
        entity.setNombreTroisiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_plus11"));

        entity.setNombreTroisiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_redoublons"));
        entity.setNombreTroisiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_redoublons"));
        entity.setNombreTroisiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_internants"));
        entity.setNombreTroisiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_internants"));
        entity.setNombreTroisiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_orphelins"));
        entity.setNombreTroisiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_orphelins"));
        entity.setNombreTroisiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_autochtone"));
        entity.setNombreTroisiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_autochtone"));
        entity.setNombreTroisiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_etrangers"));
        entity.setNombreTroisiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_etrangers"));
        entity.setNombreTroisiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_refugies"));
        entity.setNombreTroisiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_refugies"));
        entity.setNombreTroisiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_deplaces"));
        entity.setNombreTroisiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_deplaces"));
        entity.setNombreTroisiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_reintegrants"));
        entity.setNombreTroisiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_reintegrants"));
        entity.setNombreTroisiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_avec_handicap"));
        entity.setNombreTroisiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_avec_handicap"));

        effectifsTroisiemeRepository.persist(entity);
    }

    public void updateEffectifsTroisieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsTroisieme entity = effectifsTroisiemeRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsTroisieme(formSt, formulaire);
            return;
        }
       
        entity.setNombreTroisiemeGMoins6(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_moins6"));
        entity.setNombreTroisiemeFMoins6(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_moins6"));
        entity.setNombreTroisiemeG6(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_6"));
        entity.setNombreTroisiemeF6(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_6"));
        entity.setNombreTroisiemeG7(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_7"));
        entity.setNombreTroisiemeF7(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_7"));
        entity.setNombreTroisiemeG8(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_8"));
        entity.setNombreTroisiemeF8(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_8"));
        entity.setNombreTroisiemeG9(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_9"));
        entity.setNombreTroisiemeF9(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_9"));
        entity.setNombreTroisiemeG10(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_10"));
        entity.setNombreTroisiemeF10(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_10"));
        entity.setNombreTroisiemeG11(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_11"));
        entity.setNombreTroisiemeF11(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_11"));
        entity.setNombreTroisiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_plus11"));
        entity.setNombreTroisiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_plus11"));

        entity.setNombreTroisiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_redoublons"));
        entity.setNombreTroisiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_redoublons"));
        entity.setNombreTroisiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_internants"));
        entity.setNombreTroisiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_internants"));
        entity.setNombreTroisiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_orphelins"));
        entity.setNombreTroisiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_orphelins"));
        entity.setNombreTroisiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_autochtone"));
        entity.setNombreTroisiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_autochtone"));
        entity.setNombreTroisiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_etrangers"));
        entity.setNombreTroisiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_etrangers"));
        entity.setNombreTroisiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_refugies"));
        entity.setNombreTroisiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_refugies"));
        entity.setNombreTroisiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_deplaces"));
        entity.setNombreTroisiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_deplaces"));
        entity.setNombreTroisiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_reintegrants"));
        entity.setNombreTroisiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_reintegrants"));
        entity.setNombreTroisiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_troisieme_g_dont_avec_handicap"));
        entity.setNombreTroisiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_troisieme_f_dont_avec_handicap"));
        effectifsTroisiemeRepository.persist(entity);
        
    }


    public void saveEffectifsQuatrieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsQuatrieme entity = new EffectifsQuatrieme();
        entity.setFormSt(formSt);

        entity.setNombreQuatriemeG7(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_7"));
        entity.setNombreQuatriemeF7(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_7"));
        entity.setNombreQuatriemeG8(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_8"));
        entity.setNombreQuatriemeF8(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_8"));
        entity.setNombreQuatriemeG9(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_9"));
        entity.setNombreQuatriemeF9(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_9"));
        entity.setNombreQuatriemeG10(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_10"));
        entity.setNombreQuatriemeF10(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_10"));
        entity.setNombreQuatriemeG11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_11"));
        entity.setNombreQuatriemeF11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_11"));
        entity.setNombreQuatriemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_plus11"));
        entity.setNombreQuatriemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_plus11"));

        entity.setNombreQuatriemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_redoublons"));
        entity.setNombreQuatriemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_redoublons"));
        entity.setNombreQuatriemeGInternants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_internants"));
        entity.setNombreQuatriemeFInternants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_internants"));
        entity.setNombreQuatriemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_orphelins"));
        entity.setNombreQuatriemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_orphelins"));
        entity.setNombreQuatriemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_autochtone"));
        entity.setNombreQuatriemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_autochtone"));
        entity.setNombreQuatriemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_etrangers"));
        entity.setNombreQuatriemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_etrangers"));
        entity.setNombreQuatriemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_refugies"));
        entity.setNombreQuatriemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_refugies"));
        entity.setNombreQuatriemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_deplaces"));
        entity.setNombreQuatriemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_deplaces"));
        entity.setNombreQuatriemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_reintegrants"));
        entity.setNombreQuatriemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_reintegrants"));
        entity.setNombreQuatriemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_avec_handicap"));
        entity.setNombreQuatriemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_avec_handicap"));

        effectifsQuatriemeRepository.persist(entity);
    }

    public void updateEffectifsQuatrieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsQuatrieme entity = effectifsQuatriemeRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsQuatrieme(formSt, formulaire);
            return;
        }
        if (entity != null) {
            entity.setNombreQuatriemeG7(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_7"));
            entity.setNombreQuatriemeF7(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_7"));
            entity.setNombreQuatriemeG8(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_8"));
            entity.setNombreQuatriemeF8(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_8"));
            entity.setNombreQuatriemeG9(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_9"));
            entity.setNombreQuatriemeF9(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_9"));
            entity.setNombreQuatriemeG10(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_10"));
            entity.setNombreQuatriemeF10(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_10"));
            entity.setNombreQuatriemeG11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_11"));
            entity.setNombreQuatriemeF11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_11"));
            entity.setNombreQuatriemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_plus11"));
            entity.setNombreQuatriemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_plus11"));

            entity.setNombreQuatriemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_redoublons"));
            entity.setNombreQuatriemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_redoublons"));
            entity.setNombreQuatriemeGInternants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_internants"));
            entity.setNombreQuatriemeFInternants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_internants"));
            entity.setNombreQuatriemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_orphelins"));
            entity.setNombreQuatriemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_orphelins"));
            entity.setNombreQuatriemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_autochtone"));
            entity.setNombreQuatriemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_autochtone"));
            entity.setNombreQuatriemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_etrangers"));
            entity.setNombreQuatriemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_etrangers"));
            entity.setNombreQuatriemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_refugies"));
            entity.setNombreQuatriemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_refugies"));
            entity.setNombreQuatriemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_deplaces"));
            entity.setNombreQuatriemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_deplaces"));
            entity.setNombreQuatriemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_reintegrants"));
            entity.setNombreQuatriemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_reintegrants"));
            entity.setNombreQuatriemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_quatrieme_g_dont_avec_handicap"));
            entity.setNombreQuatriemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_quatrieme_f_dont_avec_handicap"));
            effectifsQuatriemeRepository.persist(entity);
        }
    }

    public void saveEffectifsCinquieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsCinquieme entity = new EffectifsCinquieme();
        entity.setFormSt(formSt);

        entity.setNombreCinquiemeG8(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_8"));
        entity.setNombreCinquiemeF8(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_8"));
        entity.setNombreCinquiemeG9(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_9"));
        entity.setNombreCinquiemeF9(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_9"));
        entity.setNombreCinquiemeG10(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_10"));
        entity.setNombreCinquiemeF10(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_10"));
        entity.setNombreCinquiemeG11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_11"));
        entity.setNombreCinquiemeF11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_11"));
        entity.setNombreCinquiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_plus11"));
        entity.setNombreCinquiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_plus11"));

        entity.setNombreCinquiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_redoublons"));
        entity.setNombreCinquiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_redoublons"));
        entity.setNombreCinquiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_internants"));
        entity.setNombreCinquiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_internants"));
        entity.setNombreCinquiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_orphelins"));
        entity.setNombreCinquiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_orphelins"));
        entity.setNombreCinquiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_autochtone"));
        entity.setNombreCinquiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_autochtone"));
        entity.setNombreCinquiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_etrangers"));
        entity.setNombreCinquiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_etrangers"));
        entity.setNombreCinquiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_refugies"));
        entity.setNombreCinquiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_refugies"));
        entity.setNombreCinquiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_deplaces"));
        entity.setNombreCinquiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_deplaces"));
        entity.setNombreCinquiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_reintegrants"));
        entity.setNombreCinquiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_reintegrants"));
        entity.setNombreCinquiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_avec_handicap"));
        entity.setNombreCinquiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_avec_handicap"));

        effectifsCinquiemeRepository.persist(entity);
    }

    public void updateEffectifsCinquieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsCinquieme entity = effectifsCinquiemeRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsCinquieme(formSt, formulaire);
            return;
        }
        
        entity.setNombreCinquiemeG8(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_8"));
        entity.setNombreCinquiemeF8(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_8"));
        entity.setNombreCinquiemeG9(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_9"));
        entity.setNombreCinquiemeF9(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_9"));
        entity.setNombreCinquiemeG10(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_10"));
        entity.setNombreCinquiemeF10(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_10"));
        entity.setNombreCinquiemeG11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_11"));
        entity.setNombreCinquiemeF11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_11"));
        entity.setNombreCinquiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_plus11"));
        entity.setNombreCinquiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_plus11"));

        entity.setNombreCinquiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_redoublons"));
        entity.setNombreCinquiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_redoublons"));
        entity.setNombreCinquiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_internants"));
        entity.setNombreCinquiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_internants"));
        entity.setNombreCinquiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_orphelins"));
        entity.setNombreCinquiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_orphelins"));
        entity.setNombreCinquiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_autochtone"));
        entity.setNombreCinquiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_autochtone"));
        entity.setNombreCinquiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_etrangers"));
        entity.setNombreCinquiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_etrangers"));
        entity.setNombreCinquiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_refugies"));
        entity.setNombreCinquiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_refugies"));
        entity.setNombreCinquiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_deplaces"));
        entity.setNombreCinquiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_deplaces"));
        entity.setNombreCinquiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_reintegrants"));
        entity.setNombreCinquiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_reintegrants"));
        entity.setNombreCinquiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_cinquieme_g_dont_avec_handicap"));
        entity.setNombreCinquiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_cinquieme_f_dont_avec_handicap"));
        effectifsCinquiemeRepository.persist(entity);
        
    }

    public void saveEffectifsSixieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsSixieme entity = new EffectifsSixieme();
        entity.setFormSt(formSt);

        entity.setNombreSixiemeG9(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_9"));
        entity.setNombreSixiemeF9(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_9"));
        entity.setNombreSixiemeG10(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_10"));
        entity.setNombreSixiemeF10(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_10"));
        entity.setNombreSixiemeG11(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_11"));
        entity.setNombreSixiemeF11(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_11"));
        entity.setNombreSixiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_plus11"));
        entity.setNombreSixiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_plus11"));

        entity.setNombreSixiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_redoublons"));
        entity.setNombreSixiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_redoublons"));
        entity.setNombreSixiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_internants"));
        entity.setNombreSixiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_internants"));
        entity.setNombreSixiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_orphelins"));
        entity.setNombreSixiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_orphelins"));
        entity.setNombreSixiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_autochtone"));
        entity.setNombreSixiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_autochtone"));
        entity.setNombreSixiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_etrangers"));
        entity.setNombreSixiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_etrangers"));
        entity.setNombreSixiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_refugies"));
        entity.setNombreSixiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_refugies"));
        entity.setNombreSixiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_deplaces"));
        entity.setNombreSixiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_deplaces"));
        entity.setNombreSixiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_reintegrants"));
        entity.setNombreSixiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_reintegrants"));
        entity.setNombreSixiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_avec_handicap"));
        entity.setNombreSixiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_avec_handicap"));

        effectifsSixiemeRepository.persist(entity);
    }


    public void updateEffectifsSixieme(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsSixieme entity = effectifsSixiemeRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEffectifsSixieme(formSt, formulaire);
            return;
        }
        
        entity.setNombreSixiemeG9(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_9"));
        entity.setNombreSixiemeF9(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_9"));
        entity.setNombreSixiemeG10(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_10"));
        entity.setNombreSixiemeF10(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_10"));
        entity.setNombreSixiemeG11(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_11"));
        entity.setNombreSixiemeF11(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_11"));
        entity.setNombreSixiemeGPlus11(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_plus11"));
        entity.setNombreSixiemeFPlus11(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_plus11"));

        entity.setNombreSixiemeGRedoublons(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_redoublons"));
        entity.setNombreSixiemeFRedoublons(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_redoublons"));
        entity.setNombreSixiemeGInternants(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_internants"));
        entity.setNombreSixiemeFInternants(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_internants"));
        entity.setNombreSixiemeGOrphelins(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_orphelins"));
        entity.setNombreSixiemeFOrphelins(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_orphelins"));
        entity.setNombreSixiemeGAutochtone(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_autochtone"));
        entity.setNombreSixiemeFAutochtone(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_autochtone"));
        entity.setNombreSixiemeGEtrangers(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_etrangers"));
        entity.setNombreSixiemeFEtrangers(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_etrangers"));
        entity.setNombreSixiemeGRefugies(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_refugies"));
        entity.setNombreSixiemeFRefugies(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_refugies"));
        entity.setNombreSixiemeGDeplaces(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_deplaces"));
        entity.setNombreSixiemeFDeplaces(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_deplaces"));
        entity.setNombreSixiemeGReintegrants(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_reintegrants"));
        entity.setNombreSixiemeFReintegrants(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_reintegrants"));
        entity.setNombreSixiemeGAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_sixieme_g_dont_avec_handicap"));
        entity.setNombreSixiemeFAvecHandicap(FormUtils.getString(formulaire, "st2_nombre_sixieme_f_dont_avec_handicap"));
        effectifsSixiemeRepository.persist(entity);
    
    }

public void saveManuelsST2(FormSt formSt, Map<String, Object> formulaire) {
    ManuelsDisponibles manuels = new ManuelsDisponibles();
    manuels.setFormSt(formSt);

    // Map: {prefixe dans le PAYLOAD, prefixe attendu par l’ENTITÉ}
    String[][] prefixMap = {
            { "francais", "francais" },
            { "mathematique", "mathematique" },
            { "Eveil", "eveil" }, // payload : 'E' majuscule → entité : 'e' minuscule
            { "education_civique_morale", "education_civique_morale" },
            { "manuel_themes_tranversaux", "themes_tranversaux" }, // retirer 'manuel_'
            { "manuel_education_pour_la_paix", "education_pour_la_paix" }, // retirer 'manuel_'
            { "manuel_autres_manuel", "autres_manuel" } // retirer 'manuel_'
    };

    String[] niveaux = { "pre_primaire", "1ere", "2eme", "3eme", "4eme", "5eme", "6eme" };

    for (String[] map : prefixMap) {
        String payloadPrefix = map[0];
        String entityPrefix = map[1];

        for (String niveau : niveaux) {
            String payloadKey = "manuels_" + payloadPrefix + "_" + niveau; // clé telle qu’elle arrive du JSON
            String entityKey = "manuels_" + entityPrefix + "_" + niveau; // clé correspondant aux setters de l’entité
            String value = FormUtils.getString(formulaire, payloadKey);
            FormUtils.setIfPresent(manuels, entityKey, value);
        }
    }

    manuelsDisponiblesRepository.persist(manuels);
}


public void updateManuelsST2(FormSt formSt, Map<String, Object> formulaire) {
    ManuelsDisponibles manuels = manuelsDisponiblesRepository.find("formSt", formSt).firstResult();
    if (manuels == null) {
        saveManuelsST2(formSt, formulaire);
        return;
    }

    String[][] prefixMap = {
            { "francais", "francais" },
            { "mathematique", "mathematique" },
            { "Eveil", "eveil" },
            { "education_civique_morale", "education_civique_morale" },
            { "manuel_themes_tranversaux", "themes_tranversaux" },
            { "manuel_education_pour_la_paix", "education_pour_la_paix" },
            { "manuel_autres_manuel", "autres_manuel" }
    };

    String[] niveaux = { "pre_primaire", "1ere", "2eme", "3eme", "4eme", "5eme", "6eme" };

    for (String[] map : prefixMap) {
        String payloadPrefix = map[0];
        String entityPrefix = map[1];

        for (String niveau : niveaux) {
            String payloadKey = "manuels_" + payloadPrefix + "_" + niveau; // JSON
            String entityKey = "manuels_" + entityPrefix + "_" + niveau; // Entité
            String value = FormUtils.getString(formulaire, payloadKey);
            FormUtils.setIfPresent(manuels, entityKey, value);
        }
    }
}


    public void saveGuidesST2(FormSt formSt, Map<String, Object> formulaire) {
        GuidesPedagogiquesDisponibles guides = new GuidesPedagogiquesDisponibles();
        guides.setFormSt(formSt);

        guides.setGuideFrancaisPrePrimaire(FormUtils.getString(formulaire, "guide_francais_pre_primaire"));
        guides.setGuideFrancais1ere(FormUtils.getString(formulaire, "guide_francais_1ere"));
        guides.setGuideFrancais2eme(FormUtils.getString(formulaire, "guide_francais_2eme"));
        guides.setGuideFrancais3eme(FormUtils.getString(formulaire, "guide_francais_3eme"));
        guides.setGuideFrancais4eme(FormUtils.getString(formulaire, "guide_francais_4eme"));
        guides.setGuideFrancais5eme(FormUtils.getString(formulaire, "guide_francais_5eme"));
        guides.setGuideFrancais6eme(FormUtils.getString(formulaire, "guide_francais_6eme"));

        guides.setGuideMathematiquePrePrimaire(FormUtils.getString(formulaire, "guide_mathematique_pre_primaire"));
        guides.setGuideMathematique1ere(FormUtils.getString(formulaire, "guide_mathematique_1ere"));
        guides.setGuideMathematique2eme(FormUtils.getString(formulaire, "guide_mathematique_2eme"));
        guides.setGuideMathematique3eme(FormUtils.getString(formulaire, "guide_mathematique_3eme"));
        guides.setGuideMathematique4eme(FormUtils.getString(formulaire, "guide_mathematique_4eme"));
        guides.setGuideMathematique5eme(FormUtils.getString(formulaire, "guide_mathematique_5eme"));
        guides.setGuideMathematique6eme(FormUtils.getString(formulaire, "guide_mathematique_6eme"));

        guides.setGuideEveilPrePrimaire(FormUtils.getString(formulaire, "guide_eveil_pre_primaire"));
        guides.setGuideEveil1ere(FormUtils.getString(formulaire, "guide_eveil_1ere"));
        guides.setGuideEveil2eme(FormUtils.getString(formulaire, "guide_eveil_2eme"));
        guides.setGuideEveil3eme(FormUtils.getString(formulaire, "guide_eveil_3eme"));
        guides.setGuideEveil4eme(FormUtils.getString(formulaire, "guide_eveil_4eme"));
        guides.setGuideEveil5eme(FormUtils.getString(formulaire, "guide_eveil_5eme"));
        guides.setGuideEveil6eme(FormUtils.getString(formulaire, "guide_eveil_6eme"));

        guides.setGuideEducationCiviqueMoralePrePrimaire(FormUtils.getString(formulaire, "guide_education_civique_morale_pre_primaire"));
        guides.setGuideEducationCiviqueMorale1ere(FormUtils.getString(formulaire, "guide_education_civique_morale_1ere"));
        guides.setGuideEducationCiviqueMorale2eme(FormUtils.getString(formulaire, "guide_education_civique_morale_2eme"));
        guides.setGuideEducationCiviqueMorale3eme(FormUtils.getString(formulaire, "guide_education_civique_morale_3eme"));
        guides.setGuideEducationCiviqueMorale4eme(FormUtils.getString(formulaire, "guide_education_civique_morale_4eme"));
        guides.setGuideEducationCiviqueMorale5eme(FormUtils.getString(formulaire, "guide_education_civique_morale_5eme"));
        guides.setGuideEducationCiviqueMorale6eme(FormUtils.getString(formulaire, "guide_education_civique_morale_6eme"));

        guides.setGuideThemesTranversauxPrePrimaire(FormUtils.getString(formulaire, "guide_themes_tranversaux_pre_primaire"));
        guides.setGuideThemesTranversaux1ere(FormUtils.getString(formulaire, "guide_themes_tranversaux_1ere"));
        guides.setGuideThemesTranversaux2eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_2eme"));
        guides.setGuideThemesTranversaux3eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_3eme"));
        guides.setGuideThemesTranversaux4eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_4eme"));
        guides.setGuideThemesTranversaux5eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_5eme"));
        guides.setGuideThemesTranversaux6eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_6eme"));

        guides.setGuideEducationPourLaPaixPrePrimaire(FormUtils.getString(formulaire, "guide_education_pour_la_paix_pre_primaire"));
        guides.setGuideEducationPourLaPaix1ere(FormUtils.getString(formulaire, "guide_education_pour_la_paix_1ere"));
        guides.setGuideEducationPourLaPaix2eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_2eme"));
        guides.setGuideEducationPourLaPaix3eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_3eme"));
        guides.setGuideEducationPourLaPaix4eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_4eme"));
        guides.setGuideEducationPourLaPaix5eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_5eme"));
        guides.setGuideEducationPourLaPaix6eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_6eme"));

        guides.setGuideAutresManuelPrePrimaire(FormUtils.getString(formulaire, "guide_autres_manuel_pre_primaire"));
        guides.setGuideAutresManuel1ere(FormUtils.getString(formulaire, "guide_autres_manuel_1ere"));
        guides.setGuideAutresManuel2eme(FormUtils.getString(formulaire, "guide_autres_manuel_2eme"));
        guides.setGuideAutresManuel3eme(FormUtils.getString(formulaire, "guide_autres_manuel_3eme"));
        guides.setGuideAutresManuel4eme(FormUtils.getString(formulaire, "guide_autres_manuel_4eme"));
        guides.setGuideAutresManuel5eme(FormUtils.getString(formulaire, "guide_autres_manuel_5eme"));
        guides.setGuideAutresManuel6eme(FormUtils.getString(formulaire, "guide_autres_manuel_6eme"));

        guidesPedagogiquesDisponiblesRepository.persist(guides);
    }

    public void updateGuidesST2(FormSt formSt, Map<String, Object> formulaire) {
        GuidesPedagogiquesDisponibles guides = guidesPedagogiquesDisponiblesRepository.find("formSt", formSt).firstResult();
        if (guides == null) {
            saveGuidesST2(formSt, formulaire);
            return;
        }
   
        guides.setGuideFrancaisPrePrimaire(FormUtils.getString(formulaire, "guide_francais_pre_primaire"));
        guides.setGuideFrancais1ere(FormUtils.getString(formulaire, "guide_francais_1ere"));
        guides.setGuideFrancais2eme(FormUtils.getString(formulaire, "guide_francais_2eme"));
        guides.setGuideFrancais3eme(FormUtils.getString(formulaire, "guide_francais_3eme"));
        guides.setGuideFrancais4eme(FormUtils.getString(formulaire, "guide_francais_4eme"));
        guides.setGuideFrancais5eme(FormUtils.getString(formulaire, "guide_francais_5eme"));
        guides.setGuideFrancais6eme(FormUtils.getString(formulaire, "guide_francais_6eme"));

        guides.setGuideMathematiquePrePrimaire(FormUtils.getString(formulaire, "guide_mathematique_pre_primaire"));
        guides.setGuideMathematique1ere(FormUtils.getString(formulaire, "guide_mathematique_1ere"));
        guides.setGuideMathematique2eme(FormUtils.getString(formulaire, "guide_mathematique_2eme"));
        guides.setGuideMathematique3eme(FormUtils.getString(formulaire, "guide_mathematique_3eme"));
        guides.setGuideMathematique4eme(FormUtils.getString(formulaire, "guide_mathematique_4eme"));
        guides.setGuideMathematique5eme(FormUtils.getString(formulaire, "guide_mathematique_5eme"));
        guides.setGuideMathematique6eme(FormUtils.getString(formulaire, "guide_mathematique_6eme"));

        guides.setGuideEveilPrePrimaire(FormUtils.getString(formulaire, "guide_eveil_pre_primaire"));
        guides.setGuideEveil1ere(FormUtils.getString(formulaire, "guide_eveil_1ere"));
        guides.setGuideEveil2eme(FormUtils.getString(formulaire, "guide_eveil_2eme"));
        guides.setGuideEveil3eme(FormUtils.getString(formulaire, "guide_eveil_3eme"));
        guides.setGuideEveil4eme(FormUtils.getString(formulaire, "guide_eveil_4eme"));
        guides.setGuideEveil5eme(FormUtils.getString(formulaire, "guide_eveil_5eme"));
        guides.setGuideEveil6eme(FormUtils.getString(formulaire, "guide_eveil_6eme"));

        guides.setGuideEducationCiviqueMoralePrePrimaire(FormUtils.getString(formulaire, "guide_education_civique_morale_pre_primaire"));
        guides.setGuideEducationCiviqueMorale1ere(FormUtils.getString(formulaire, "guide_education_civique_morale_1ere"));
        guides.setGuideEducationCiviqueMorale2eme(FormUtils.getString(formulaire, "guide_education_civique_morale_2eme"));
        guides.setGuideEducationCiviqueMorale3eme(FormUtils.getString(formulaire, "guide_education_civique_morale_3eme"));
        guides.setGuideEducationCiviqueMorale4eme(FormUtils.getString(formulaire, "guide_education_civique_morale_4eme"));
        guides.setGuideEducationCiviqueMorale5eme(FormUtils.getString(formulaire, "guide_education_civique_morale_5eme"));
        guides.setGuideEducationCiviqueMorale6eme(FormUtils.getString(formulaire, "guide_education_civique_morale_6eme"));

        guides.setGuideThemesTranversauxPrePrimaire(FormUtils.getString(formulaire, "guide_themes_tranversaux_pre_primaire"));
        guides.setGuideThemesTranversaux1ere(FormUtils.getString(formulaire, "guide_themes_tranversaux_1ere"));
        guides.setGuideThemesTranversaux2eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_2eme"));
        guides.setGuideThemesTranversaux3eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_3eme"));
        guides.setGuideThemesTranversaux4eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_4eme"));
        guides.setGuideThemesTranversaux5eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_5eme"));
        guides.setGuideThemesTranversaux6eme(FormUtils.getString(formulaire, "guide_themes_tranversaux_6eme"));

        guides.setGuideEducationPourLaPaixPrePrimaire(FormUtils.getString(formulaire, "guide_education_pour_la_paix_pre_primaire"));
        guides.setGuideEducationPourLaPaix1ere(FormUtils.getString(formulaire, "guide_education_pour_la_paix_1ere"));
        guides.setGuideEducationPourLaPaix2eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_2eme"));
        guides.setGuideEducationPourLaPaix3eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_3eme"));
        guides.setGuideEducationPourLaPaix4eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_4eme"));
        guides.setGuideEducationPourLaPaix5eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_5eme"));
        guides.setGuideEducationPourLaPaix6eme(FormUtils.getString(formulaire, "guide_education_pour_la_paix_6eme"));

        guides.setGuideAutresManuelPrePrimaire(FormUtils.getString(formulaire, "guide_autres_manuel_pre_primaire"));
        guides.setGuideAutresManuel1ere(FormUtils.getString(formulaire, "guide_autres_manuel_1ere"));
        guides.setGuideAutresManuel2eme(FormUtils.getString(formulaire, "guide_autres_manuel_2eme"));
        guides.setGuideAutresManuel3eme(FormUtils.getString(formulaire, "guide_autres_manuel_3eme"));
        guides.setGuideAutresManuel4eme(FormUtils.getString(formulaire, "guide_autres_manuel_4eme"));
        guides.setGuideAutresManuel5eme(FormUtils.getString(formulaire, "guide_autres_manuel_5eme"));
        guides.setGuideAutresManuel6eme(FormUtils.getString(formulaire, "guide_autres_manuel_6eme"));
        guidesPedagogiquesDisponiblesRepository.persist(guides);
        
    }


    public void savePersonnelAdministratifST2(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelAdministratifEtOuvrier entity = new PersonnelAdministratifEtOuvrier();
        entity.setFormSt(formSt);

        entity.setAdminMoinD4DirecteurH(FormUtils.getString(formulaire, "admin_moin_d4_directeur_h"));
        entity.setAdminMoinD4DirecteurF(FormUtils.getString(formulaire, "admin_moin_d4_directeur_f"));
        entity.setAdminMoinD4DirecteurAdjointH(FormUtils.getString(formulaire, "admin_moin_d4_directeur_adjoint_h"));
        entity.setAdminMoinD4DirecteurAdjointF(FormUtils.getString(formulaire, "admin_moin_d4_directeur_adjoint_f"));
        entity.setAdminMoinD4SurnumeraireH(FormUtils.getString(formulaire, "admin_moin_d4_surnumeraire_h"));
        entity.setAdminMoinD4SurnumeraireF(FormUtils.getString(formulaire, "admin_moin_d4_surnumeraire_f"));
        entity.setAdminMoinD4SurveillantH(FormUtils.getString(formulaire, "admin_moin_d4_surveillant_h"));
        entity.setAdminMoinD4SurveillantF(FormUtils.getString(formulaire, "admin_moin_d4_surveillant_f"));
        entity.setAdminMoinD4OuvrierAutreH(FormUtils.getString(formulaire, "admin_moin_d4_ouvrier_autre_h"));
        entity.setAdminMoinD4OuvrierAutreF(FormUtils.getString(formulaire, "admin_moin_d4_ouvrier_autre_f"));

        entity.setAdminD4DirecteurH(FormUtils.getString(formulaire, "admin_d4_directeur_h"));
        entity.setAdminD4DirecteurF(FormUtils.getString(formulaire, "admin_d4_directeur_f"));
        entity.setAdminD4DirecteurAdjointH(FormUtils.getString(formulaire, "admin_d4_directeur_adjoint_h"));
        entity.setAdminD4DirecteurAdjointF(FormUtils.getString(formulaire, "admin_d4_directeur_adjoint_f"));
        entity.setAdminD4SurnumeraireH(FormUtils.getString(formulaire, "admin_d4_surnumeraire_h"));
        entity.setAdminD4SurnumeraireF(FormUtils.getString(formulaire, "admin_d4_surnumeraire_f"));
        entity.setAdminD4SurveillantH(FormUtils.getString(formulaire, "admin_d4_surveillant_h"));
        entity.setAdminD4SurveillantF(FormUtils.getString(formulaire, "admin_d4_surveillant_f"));
        entity.setAdminD4OuvrierAutreH(FormUtils.getString(formulaire, "admin_d4_ouvrier_autre_h"));
        entity.setAdminD4OuvrierAutreF(FormUtils.getString(formulaire, "admin_d4_ouvrier_autre_f"));

        entity.setAdminP6DirecteurH(FormUtils.getString(formulaire, "admin_p6_directeur_h"));
        entity.setAdminP6DirecteurF(FormUtils.getString(formulaire, "admin_p6_directeur_f"));
        entity.setAdminP6DirecteurAdjointH(FormUtils.getString(formulaire, "admin_p6_directeur_adjoint_h"));
        entity.setAdminP6DirecteurAdjointF(FormUtils.getString(formulaire, "admin_p6_directeur_adjoint_f"));
        entity.setAdminP6SurnumeraireH(FormUtils.getString(formulaire, "admin_p6_surnumeraire_h"));
        entity.setAdminP6SurnumeraireF(FormUtils.getString(formulaire, "admin_p6_surnumeraire_f"));
        entity.setAdminP6SurveillantH(FormUtils.getString(formulaire, "admin_p6_surveillant_h"));
        entity.setAdminP6SurveillantF(FormUtils.getString(formulaire, "admin_p6_surveillant_f"));
        entity.setAdminP6OuvrierAutreH(FormUtils.getString(formulaire, "admin_p6_ouvrier_autre_h"));
        entity.setAdminP6OuvrierAutreF(FormUtils.getString(formulaire, "admin_p6_ouvrier_autre_f"));

        entity.setAdminD6DirecteurH(FormUtils.getString(formulaire, "admin_d6_directeur_h"));
        entity.setAdminD6DirecteurF(FormUtils.getString(formulaire, "admin_d6_directeur_f"));
        entity.setAdminD6DirecteurAdjointH(FormUtils.getString(formulaire, "admin_d6_directeur_adjoint_h"));
        entity.setAdminD6DirecteurAdjointF(FormUtils.getString(formulaire, "admin_d6_directeur_adjoint_f"));
        entity.setAdminD6SurnumeraireH(FormUtils.getString(formulaire, "admin_d6_surnumeraire_h"));
        entity.setAdminD6SurnumeraireF(FormUtils.getString(formulaire, "admin_d6_surnumeraire_f"));
        entity.setAdminD6SurveillantH(FormUtils.getString(formulaire, "admin_d6_surveillant_h"));
        entity.setAdminD6SurveillantF(FormUtils.getString(formulaire, "admin_d6_surveillant_f"));
        entity.setAdminD6OuvrierAutreH(FormUtils.getString(formulaire, "admin_d6_ouvrier_autre_h"));
        entity.setAdminD6OuvrierAutreF(FormUtils.getString(formulaire, "admin_d6_ouvrier_autre_f"));

        entity.setAdminAutresDirecteurH(FormUtils.getString(formulaire, "admin_autres_directeur_h"));
        entity.setAdminAutresDirecteurF(FormUtils.getString(formulaire, "admin_autres_directeur_f"));
        entity.setAdminAutresDirecteurAdjointH(FormUtils.getString(formulaire, "admin_autres_directeur_adjoint_h"));
        entity.setAdminAutresDirecteurAdjointF(FormUtils.getString(formulaire, "admin_autres_directeur_adjoint_f"));
        entity.setAdminAutresSurnumeraireH(FormUtils.getString(formulaire, "admin_autres_surnumeraire_h"));
        entity.setAdminAutresSurnumeraireF(FormUtils.getString(formulaire, "admin_autres_surnumeraire_f"));
        entity.setAdminAutresSurveillantH(FormUtils.getString(formulaire, "admin_autres_surveillant_h"));
        entity.setAdminAutresSurveillantF(FormUtils.getString(formulaire, "admin_autres_surveillant_f"));
        entity.setAdminAutresOuvrierAutreH(FormUtils.getString(formulaire, "admin_autres_ouvrier_autre_h"));
        entity.setAdminAutresOuvrierAutreF(FormUtils.getString(formulaire, "admin_autres_ouvrier_autre_f"));

        // entity.setNombreTotal(FormUtils.getString(formulaire, "nombre_personnel_total"));

        personnelAdministratifEtOuvrierRepository.persist(entity);
    }


    public void updatePersonnelAdministratifST2(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelAdministratifEtOuvrier entity = personnelAdministratifEtOuvrierRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            savePersonnelAdministratifST2(formSt, formulaire);
            return;
        }
        
        entity.setAdminMoinD4DirecteurH(FormUtils.getString(formulaire, "admin_moin_d4_directeur_h"));
        entity.setAdminMoinD4DirecteurF(FormUtils.getString(formulaire, "admin_moin_d4_directeur_f"));
        entity.setAdminMoinD4DirecteurAdjointH(FormUtils.getString(formulaire, "admin_moin_d4_directeur_adjoint_h"));
        entity.setAdminMoinD4DirecteurAdjointF(FormUtils.getString(formulaire, "admin_moin_d4_directeur_adjoint_f"));
        entity.setAdminMoinD4SurnumeraireH(FormUtils.getString(formulaire, "admin_moin_d4_surnumeraire_h"));
        entity.setAdminMoinD4SurnumeraireF(FormUtils.getString(formulaire, "admin_moin_d4_surnumeraire_f"));
        entity.setAdminMoinD4SurveillantH(FormUtils.getString(formulaire, "admin_moin_d4_surveillant_h"));
        entity.setAdminMoinD4SurveillantF(FormUtils.getString(formulaire, "admin_moin_d4_surveillant_f"));
        entity.setAdminMoinD4OuvrierAutreH(FormUtils.getString(formulaire, "admin_moin_d4_ouvrier_autre_h"));
        entity.setAdminMoinD4OuvrierAutreF(FormUtils.getString(formulaire, "admin_moin_d4_ouvrier_autre_f"));

        entity.setAdminD4DirecteurH(FormUtils.getString(formulaire, "admin_d4_directeur_h"));
        entity.setAdminD4DirecteurF(FormUtils.getString(formulaire, "admin_d4_directeur_f"));
        entity.setAdminD4DirecteurAdjointH(FormUtils.getString(formulaire, "admin_d4_directeur_adjoint_h"));
        entity.setAdminD4DirecteurAdjointF(FormUtils.getString(formulaire, "admin_d4_directeur_adjoint_f"));
        entity.setAdminD4SurnumeraireH(FormUtils.getString(formulaire, "admin_d4_surnumeraire_h"));
        entity.setAdminD4SurnumeraireF(FormUtils.getString(formulaire, "admin_d4_surnumeraire_f"));
        entity.setAdminD4SurveillantH(FormUtils.getString(formulaire, "admin_d4_surveillant_h"));
        entity.setAdminD4SurveillantF(FormUtils.getString(formulaire, "admin_d4_surveillant_f"));
        entity.setAdminD4OuvrierAutreH(FormUtils.getString(formulaire, "admin_d4_ouvrier_autre_h"));
        entity.setAdminD4OuvrierAutreF(FormUtils.getString(formulaire, "admin_d4_ouvrier_autre_f"));

        entity.setAdminP6DirecteurH(FormUtils.getString(formulaire, "admin_p6_directeur_h"));
        entity.setAdminP6DirecteurF(FormUtils.getString(formulaire, "admin_p6_directeur_f"));
        entity.setAdminP6DirecteurAdjointH(FormUtils.getString(formulaire, "admin_p6_directeur_adjoint_h"));
        entity.setAdminP6DirecteurAdjointF(FormUtils.getString(formulaire, "admin_p6_directeur_adjoint_f"));
        entity.setAdminP6SurnumeraireH(FormUtils.getString(formulaire, "admin_p6_surnumeraire_h"));
        entity.setAdminP6SurnumeraireF(FormUtils.getString(formulaire, "admin_p6_surnumeraire_f"));
        entity.setAdminP6SurveillantH(FormUtils.getString(formulaire, "admin_p6_surveillant_h"));
        entity.setAdminP6SurveillantF(FormUtils.getString(formulaire, "admin_p6_surveillant_f"));
        entity.setAdminP6OuvrierAutreH(FormUtils.getString(formulaire, "admin_p6_ouvrier_autre_h"));
        entity.setAdminP6OuvrierAutreF(FormUtils.getString(formulaire, "admin_p6_ouvrier_autre_f"));

        entity.setAdminD6DirecteurH(FormUtils.getString(formulaire, "admin_d6_directeur_h"));
        entity.setAdminD6DirecteurF(FormUtils.getString(formulaire, "admin_d6_directeur_f"));
        entity.setAdminD6DirecteurAdjointH(FormUtils.getString(formulaire, "admin_d6_directeur_adjoint_h"));
        entity.setAdminD6DirecteurAdjointF(FormUtils.getString(formulaire, "admin_d6_directeur_adjoint_f"));
        entity.setAdminD6SurnumeraireH(FormUtils.getString(formulaire, "admin_d6_surnumeraire_h"));
        entity.setAdminD6SurnumeraireF(FormUtils.getString(formulaire, "admin_d6_surnumeraire_f"));
        entity.setAdminD6SurveillantH(FormUtils.getString(formulaire, "admin_d6_surveillant_h"));
        entity.setAdminD6SurveillantF(FormUtils.getString(formulaire, "admin_d6_surveillant_f"));
        entity.setAdminD6OuvrierAutreH(FormUtils.getString(formulaire, "admin_d6_ouvrier_autre_h"));
        entity.setAdminD6OuvrierAutreF(FormUtils.getString(formulaire, "admin_d6_ouvrier_autre_f"));

        entity.setAdminAutresDirecteurH(FormUtils.getString(formulaire, "admin_autres_directeur_h"));
        entity.setAdminAutresDirecteurF(FormUtils.getString(formulaire, "admin_autres_directeur_f"));
        entity.setAdminAutresDirecteurAdjointH(FormUtils.getString(formulaire, "admin_autres_directeur_adjoint_h"));
        entity.setAdminAutresDirecteurAdjointF(FormUtils.getString(formulaire, "admin_autres_directeur_adjoint_f"));
        entity.setAdminAutresSurnumeraireH(FormUtils.getString(formulaire, "admin_autres_surnumeraire_h"));
        entity.setAdminAutresSurnumeraireF(FormUtils.getString(formulaire, "admin_autres_surnumeraire_f"));
        entity.setAdminAutresSurveillantH(FormUtils.getString(formulaire, "admin_autres_surveillant_h"));
        entity.setAdminAutresSurveillantF(FormUtils.getString(formulaire, "admin_autres_surveillant_f"));
        entity.setAdminAutresOuvrierAutreH(FormUtils.getString(formulaire, "admin_autres_ouvrier_autre_h"));
        entity.setAdminAutresOuvrierAutreF(FormUtils.getString(formulaire, "admin_autres_ouvrier_autre_f"));
        personnelAdministratifEtOuvrierRepository.persist(entity);
        
    }


    public void saveEtatDesLocauxST2(FormSt formSt, Map<String, Object> formulaire) {
        EtatDesLocaux entity = new EtatDesLocaux();
        entity.setFormSt(formSt);

    // Salles de cours
    entity.setLocauxSalleDeCoursDurBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_dur_bon"));
    entity.setLocauxSalleDeCoursDurMauvais(FormUtils.getString(formulaire, "locaux_salle_de_cours_dur_mauvais"));
    entity.setLocauxSalleDeCoursSemidurBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_semidur_bon"));
    entity.setLocauxSalleDeCoursSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_de_cours_semidur_mauvais"));
    entity.setLocauxSalleDeCoursTerreBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_terre_bon"));
    entity.setLocauxSalleDeCoursTerreMauvais(FormUtils.getString(formulaire, "locaux_salle_de_cours_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleDeCoursPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_paille_bon"));
    entity.setLocauxSalleDeCoursPailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_de_cours_paille_mauvais"));

    // Salles spécialisées
    entity.setLocauxSalleSpecialiseeDurBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_dur_bon"));
    entity.setLocauxSalleSpecialiseeDurMauvais(FormUtils.getString(formulaire, "locaux_salle_specialisee_dur_mauvais"));
    entity.setLocauxSalleSpecialiseeSemidurBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_semidur_bon"));
    entity.setLocauxSalleSpecialiseeSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_semidur_mauvais"));
    entity.setLocauxSalleSpecialiseeTerreBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_terre_bon"));
    entity.setLocauxSalleSpecialiseeTerreMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleSpecialiseePailleFeuillageBon(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_paille_bon"));
    entity.setLocauxSalleSpecialiseePailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_paille_mauvais"));

    // Bureaux administratifs
    entity.setLocauxSalleBureauAdministratifDurBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_dur_bon"));
    entity.setLocauxSalleBureauAdministratifDurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_dur_mauvais"));
    entity.setLocauxSalleBureauAdministratifSemidurBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_semidur_bon"));
    entity.setLocauxSalleBureauAdministratifSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_semidur_mauvais"));
    entity.setLocauxSalleBureauAdministratifTerreBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_terre_bon"));
    entity.setLocauxSalleBureauAdministratifTerreMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleBureauAdministratifPailleFeuillageBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_paille_bon"));
    entity.setLocauxSalleBureauAdministratifPailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_paille_mauvais"));

    // Magasins
    entity.setLocauxMagasinDurBon(FormUtils.getString(formulaire, "locaux_magasin_dur_bon"));
    entity.setLocauxMagasinDurMauvais(FormUtils.getString(formulaire, "locaux_magasin_dur_mauvais"));
    entity.setLocauxMagasinSemidurBon(FormUtils.getString(formulaire, "locaux_magasin_semidur_bon"));
    entity.setLocauxMagasinSemidurMauvais(FormUtils.getString(formulaire, "locaux_magasin_semidur_mauvais"));
    entity.setLocauxMagasinTerreBon(FormUtils.getString(formulaire, "locaux_magasin_terre_bon"));
    entity.setLocauxMagasinTerreMauvais(FormUtils.getString(formulaire, "locaux_magasin_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxMagasinPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_magasin_paille_bon"));
    entity.setLocauxMagasinPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_magasin_paille_mauvais"));

    // Latrines (inchangé)
    entity.setLocauxLatrineDurBon(FormUtils.getString(formulaire, "locaux_latrine_dur_bon"));
    entity.setLocauxLatrineDurMauvais(FormUtils.getString(formulaire, "locaux_latrine_dur_mauvais"));
    entity.setLocauxLatrineSemidurBon(FormUtils.getString(formulaire, "locaux_latrine_semidur_bon"));
    entity.setLocauxLatrineSemidurMauvais(FormUtils.getString(formulaire, "locaux_latrine_semidur_mauvais"));
    entity.setLocauxLatrineTerreBon(FormUtils.getString(formulaire, "locaux_latrine_terre_bon"));
    entity.setLocauxLatrineTerreMauvais(FormUtils.getString(formulaire, "locaux_latrine_terre_mauvais"));
    entity.setLocauxLatrinePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_latrine_paille_feuillage_bon"));
    entity.setLocauxLatrinePailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_latrine_paille_feuillage_mauvais"));

    etatDesLocauxRepository.persist(entity);
}

public void updateEtatDesLocauxST2(FormSt formSt, Map<String, Object> formulaire) {
    EtatDesLocaux entity = etatDesLocauxRepository.find("formSt", formSt).firstResult();
    if (entity == null) {
        saveEtatDesLocauxST2(formSt, formulaire);
        return;
    }

    // Salles de cours
    entity.setLocauxSalleDeCoursDurBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_dur_bon"));
    entity.setLocauxSalleDeCoursDurMauvais(FormUtils.getString(formulaire, "locaux_salle_de_cours_dur_mauvais"));
    entity.setLocauxSalleDeCoursSemidurBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_semidur_bon"));
    entity.setLocauxSalleDeCoursSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_de_cours_semidur_mauvais"));
    entity.setLocauxSalleDeCoursTerreBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_terre_bon"));
    entity.setLocauxSalleDeCoursTerreMauvais(FormUtils.getString(formulaire, "locaux_salle_de_cours_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleDeCoursPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_de_cours_paille_bon"));
    entity.setLocauxSalleDeCoursPailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_de_cours_paille_mauvais"));

    // Salles spécialisées
    entity.setLocauxSalleSpecialiseeDurBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_dur_bon"));
    entity.setLocauxSalleSpecialiseeDurMauvais(FormUtils.getString(formulaire, "locaux_salle_specialisee_dur_mauvais"));
    entity.setLocauxSalleSpecialiseeSemidurBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_semidur_bon"));
    entity.setLocauxSalleSpecialiseeSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_semidur_mauvais"));
    entity.setLocauxSalleSpecialiseeTerreBon(FormUtils.getString(formulaire, "locaux_salle_specialisee_terre_bon"));
    entity.setLocauxSalleSpecialiseeTerreMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleSpecialiseePailleFeuillageBon(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_paille_bon"));
    entity.setLocauxSalleSpecialiseePailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_specialisee_paille_mauvais"));

    // Bureaux administratifs
    entity.setLocauxSalleBureauAdministratifDurBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_dur_bon"));
    entity.setLocauxSalleBureauAdministratifDurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_dur_mauvais"));
    entity.setLocauxSalleBureauAdministratifSemidurBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_semidur_bon"));
    entity.setLocauxSalleBureauAdministratifSemidurMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_semidur_mauvais"));
    entity.setLocauxSalleBureauAdministratifTerreBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_terre_bon"));
    entity.setLocauxSalleBureauAdministratifTerreMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxSalleBureauAdministratifPailleFeuillageBon(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_paille_bon"));
    entity.setLocauxSalleBureauAdministratifPailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_salle_bureau_administratif_paille_mauvais"));

    // Magasins
    entity.setLocauxMagasinDurBon(FormUtils.getString(formulaire, "locaux_magasin_dur_bon"));
    entity.setLocauxMagasinDurMauvais(FormUtils.getString(formulaire, "locaux_magasin_dur_mauvais"));
    entity.setLocauxMagasinSemidurBon(FormUtils.getString(formulaire, "locaux_magasin_semidur_bon"));
    entity.setLocauxMagasinSemidurMauvais(FormUtils.getString(formulaire, "locaux_magasin_semidur_mauvais"));
    entity.setLocauxMagasinTerreBon(FormUtils.getString(formulaire, "locaux_magasin_terre_bon"));
    entity.setLocauxMagasinTerreMauvais(FormUtils.getString(formulaire, "locaux_magasin_terre_mauvais"));
    // CLÉS CORRIGÉES
    entity.setLocauxMagasinPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_magasin_paille_bon"));
    entity.setLocauxMagasinPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_magasin_paille_mauvais"));

    // Latrines (inchangé)
    entity.setLocauxLatrineDurBon(FormUtils.getString(formulaire, "locaux_latrine_dur_bon"));
    entity.setLocauxLatrineDurMauvais(FormUtils.getString(formulaire, "locaux_latrine_dur_mauvais"));
    entity.setLocauxLatrineSemidurBon(FormUtils.getString(formulaire, "locaux_latrine_semidur_bon"));
    entity.setLocauxLatrineSemidurMauvais(FormUtils.getString(formulaire, "locaux_latrine_semidur_mauvais"));
    entity.setLocauxLatrineTerreBon(FormUtils.getString(formulaire, "locaux_latrine_terre_bon"));
    entity.setLocauxLatrineTerreMauvais(FormUtils.getString(formulaire, "locaux_latrine_terre_mauvais"));
    entity.setLocauxLatrinePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_latrine_paille_feuillage_bon"));
    entity.setLocauxLatrinePailleFeuillageMauvais(
            FormUtils.getString(formulaire, "locaux_latrine_paille_feuillage_mauvais"));

    etatDesLocauxRepository.persist(entity);
}


    public void saveEtatDesLocauxSpecifiquesST2(FormSt formSt, Map<String, Object> formulaire) {
        EtatDesLocauxSpecifiques entity = new EtatDesLocauxSpecifiques();
        entity.setFormSt(formSt);

        // Salles d'activités
        entity.setLocauxActivitePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_activite_paille_feuillage_bon"));
        entity.setLocauxActivitePailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_activite_paille_feuillage_mauvais"));
        entity.setLocauxActiviteEntoleBon(FormUtils.getString(formulaire, "locaux_activite_entole_bon"));
        entity.setLocauxActiviteEntoleMauvais(FormUtils.getString(formulaire, "locaux_activite_entole_mauvais"));

        // Salles de jeux/sport
        entity.setLocauxSalleJeuxSportPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_paille_feuillage_bon"));
        entity.setLocauxSalleJeuxSportPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_paille_feuillage_mauvais"));
        entity.setLocauxSalleJeuxSportEntoleBon(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_entole_bon"));
        entity.setLocauxSalleJeuxSportEntoleMauvais(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_entole_mauvais"));

        // Salles de repos
        entity.setLocauxSalleReposPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_repos_paille_feuillage_bon"));
        entity.setLocauxSalleReposPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_repos_paille_feuillage_mauvais"));
        entity.setLocauxSalleReposEntoleBon(FormUtils.getString(formulaire, "locaux_salle_repos_entole_bon"));
        entity.setLocauxSalleReposEntoleMauvais(FormUtils.getString(formulaire, "locaux_salle_repos_entole_mauvais"));

        // Salles d’attente
        entity.setLocauxSalleAttentePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_attente_paille_feuillage_bon"));
        entity.setLocauxSalleAttentePailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_attente_paille_feuillage_mauvais"));

        // Bureaux
        entity.setLocauxBureauPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_bureau_paille_feuillage_bon"));
        entity.setLocauxBureauPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_bureau_paille_feuillage_mauvais"));
        entity.setLocauxBureauEntoleBon(FormUtils.getString(formulaire, "locaux_bureau_entole_bon"));
        entity.setLocauxBureauEntoleMauvais(FormUtils.getString(formulaire, "locaux_bureau_entole_mauvais"));

        // Magasins
        entity.setLocauxMagasinPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_magasin_paille_feuillage_bon"));
        entity.setLocauxMagasinPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_magasin_paille_feuillage_mauvais"));
        entity.setLocauxMagasinEntoleBon(FormUtils.getString(formulaire, "locaux_magasin_entole_bon"));
        entity.setLocauxMagasinEntoleMauvais(FormUtils.getString(formulaire, "locaux_magasin_entole_mauvais"));

        etatDesLocauxSpecifiquesRepository.persist(entity);
    }

    public void updateEtatDesLocauxSpecifiquesST2(FormSt formSt, Map<String, Object> formulaire) {
        EtatDesLocauxSpecifiques entity = etatDesLocauxSpecifiquesRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEtatDesLocauxSpecifiquesST2(formSt, formulaire);
            return;
        }
       
        // Salles d'activités
        entity.setLocauxActivitePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_activite_paille_feuillage_bon"));
        entity.setLocauxActivitePailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_activite_paille_feuillage_mauvais"));
        entity.setLocauxActiviteEntoleBon(FormUtils.getString(formulaire, "locaux_activite_entole_bon"));
        entity.setLocauxActiviteEntoleMauvais(FormUtils.getString(formulaire, "locaux_activite_entole_mauvais"));

        // Salles de jeux/sport
        entity.setLocauxSalleJeuxSportPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_paille_feuillage_bon"));
        entity.setLocauxSalleJeuxSportPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_paille_feuillage_mauvais"));
        entity.setLocauxSalleJeuxSportEntoleBon(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_entole_bon"));
        entity.setLocauxSalleJeuxSportEntoleMauvais(FormUtils.getString(formulaire, "locaux_salle_jeux_sport_entole_mauvais"));

        // Salles de repos
        entity.setLocauxSalleReposPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_repos_paille_feuillage_bon"));
        entity.setLocauxSalleReposPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_repos_paille_feuillage_mauvais"));
        entity.setLocauxSalleReposEntoleBon(FormUtils.getString(formulaire, "locaux_salle_repos_entole_bon"));
        entity.setLocauxSalleReposEntoleMauvais(FormUtils.getString(formulaire, "locaux_salle_repos_entole_mauvais"));

        // Salles d’attente
        entity.setLocauxSalleAttentePailleFeuillageBon(FormUtils.getString(formulaire, "locaux_salle_attente_paille_feuillage_bon"));
        entity.setLocauxSalleAttentePailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_salle_attente_paille_feuillage_mauvais"));

        // Bureaux
        entity.setLocauxBureauPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_bureau_paille_feuillage_bon"));
        entity.setLocauxBureauPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_bureau_paille_feuillage_mauvais"));
        entity.setLocauxBureauEntoleBon(FormUtils.getString(formulaire, "locaux_bureau_entole_bon"));
        entity.setLocauxBureauEntoleMauvais(FormUtils.getString(formulaire, "locaux_bureau_entole_mauvais"));

        // Magasins
        entity.setLocauxMagasinPailleFeuillageBon(FormUtils.getString(formulaire, "locaux_magasin_paille_feuillage_bon"));
        entity.setLocauxMagasinPailleFeuillageMauvais(FormUtils.getString(formulaire, "locaux_magasin_paille_feuillage_mauvais"));
        entity.setLocauxMagasinEntoleBon(FormUtils.getString(formulaire, "locaux_magasin_entole_bon"));
        entity.setLocauxMagasinEntoleMauvais(FormUtils.getString(formulaire, "locaux_magasin_entole_mauvais"));
        etatDesLocauxSpecifiquesRepository.persist(entity);
        
    }


   @SuppressWarnings("unchecked")
    public void saveEquipementsAteliersST2(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> equipements = (List<Map<String, Object>>) formulaire.get("st2_equipementsList");

        if (equipements == null || equipements.isEmpty()) {
            return;
        }

        for (Map<String, Object> equipementData : equipements) {
            EquipementsAteliersOuLaboratoires entity = new EquipementsAteliersOuLaboratoires();
            entity.setFormSt(formSt);

            entity.setNomEquipement(FormUtils.getString(equipementData, "st2_NomEquipement"));
            entity.setTypeAtelierOuLabo(FormUtils.getString(equipementData, "st2_TypeAtelierOuLabo"));
            entity.setNombreEquipementsBon(FormUtils.getString(equipementData, "st2_NombreEquipementsBon"));
            entity.setNombreEquipemenstMauvais(FormUtils.getString(equipementData, "st2_NombreEquipemenstMauvais"));

            equipementsRepository.persist(entity);
        }
    }

    @SuppressWarnings("unchecked")
    public void updateEquipementsAteliersST2(FormSt formSt, Map<String, Object> formulaire) {
        List<Map<String, Object>> equipements = (List<Map<String, Object>>) formulaire.get("st2_equipementsList");

        if (equipements == null || equipements.isEmpty()) {
            // Supprimer tous les équipements existants si la liste est vide
            equipementsRepository.delete("formSt", formSt);
            return;
        }

        // Récupérer les équipements existants pour ce formulaire
        List<EquipementsAteliersOuLaboratoires> existingEquipements = 
            equipementsRepository.list("formSt", formSt);

        // Parcourir la nouvelle liste d'équipements
        for (int i = 0; i < equipements.size(); i++) {
            Map<String, Object> equipementData = equipements.get(i);
            EquipementsAteliersOuLaboratoires entity;

            if (i < existingEquipements.size()) {
                // Mettre à jour l'équipement existant
                entity = existingEquipements.get(i);
            } else {
                // Créer un nouvel équipement si nécessaire
                entity = new EquipementsAteliersOuLaboratoires();
                entity.setFormSt(formSt);
            }

            // Mettre à jour les champs
            entity.setNomEquipement(FormUtils.getString(equipementData, "st2_NomEquipement"));
            entity.setTypeAtelierOuLabo(FormUtils.getString(equipementData, "st2_TypeAtelierOuLabo"));
            entity.setNombreEquipementsBon(FormUtils.getString(equipementData, "st2_NombreEquipementsBon"));
            entity.setNombreEquipemenstMauvais(FormUtils.getString(equipementData, "st2_NombreEquipemenstMauvais"));

            if (i >= existingEquipements.size()) {
                // Persister le nouvel équipement
                equipementsRepository.persist(entity);
            }
        }

        // Supprimer les équipements excédentaires s'il y en a
        if (equipements.size() < existingEquipements.size()) {
            for (int i = equipements.size(); i < existingEquipements.size(); i++) {
                equipementsRepository.delete(existingEquipements.get(i));
            }
        }
    }


    public void saveEnvironnementST2(FormSt formSt, Map<String, Object> formulaire) {
        EnvironnementEtDeveloppement entity = new EnvironnementEtDeveloppement();
        entity.setFormSt(formSt);

        entity.setActivitesParascolaires(FormUtils.getString(formulaire, "st2_activites_parascolaires"));
        entity.setUnitePedagogique(FormUtils.getString(formulaire, "st2_unite_pedagogique"));
        entity.setGouvernementEleves(FormUtils.getString(formulaire, "st2_gouvernement_eleves"));
        entity.setPvEleves(FormUtils.getString(formulaire, "st2_pv_eleves"));
        entity.setManuelProcedure(FormUtils.getString(formulaire, "st2_manuel_procedure"));
        entity.setPlanCommunication(FormUtils.getString(formulaire, "st2_plan_communication"));
        entity.setParticipationRep(FormUtils.getString(formulaire, "st2_participation_rep"));
        entity.setReseauxLocauxDirecteurs(FormUtils.getString(formulaire, "st2_reseaux_locaux_directeurs"));
        entity.setEtablissementLocauxDirecteursRld(FormUtils.getString(formulaire, "st2_etablissement_locaux_directeurs_rld"));
        entity.setDisposeArbres(FormUtils.getString(formulaire, "st2_dispose_arbres"));
        entity.setNombreArbresPlantes(FormUtils.getString(formulaire, "st2_nombre_arbres_plantes"));
        entity.setEnseignantsFormesPremiersSoins(FormUtils.getString(formulaire, "st2_enseignants_formes_premiers_soins"));
        entity.setCoinsDechets(FormUtils.getString(formulaire, "st2_coins_dechets"));
        entity.setFemmesEnseignantesRecrutees(FormUtils.getString(formulaire, "st2_femmes_enseignantes_recrutees"));
        entity.setEnseignantsFormesGenre(FormUtils.getString(formulaire, "st2_enseignants_formes_genre"));


        environnementRepository.persist(entity);
    }

    public void updateEnvironnementST2(FormSt formSt, Map<String, Object> formulaire) {
        EnvironnementEtDeveloppement entity = environnementRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveEnvironnementST2(formSt, formulaire);
            return;
        }
        
        entity.setActivitesParascolaires(FormUtils.getString(formulaire, "st2_activites_parascolaires"));
        entity.setUnitePedagogique(FormUtils.getString(formulaire, "st2_unite_pedagogique"));
        entity.setGouvernementEleves(FormUtils.getString(formulaire, "st2_gouvernement_eleves"));
        entity.setPvEleves(FormUtils.getString(formulaire, "st2_pv_eleves"));
        entity.setManuelProcedure(FormUtils.getString(formulaire, "st2_manuel_procedure"));
        entity.setPlanCommunication(FormUtils.getString(formulaire, "st2_plan_communication"));
        entity.setParticipationRep(FormUtils.getString(formulaire, "st2_participation_rep"));
        entity.setReseauxLocauxDirecteurs(FormUtils.getString(formulaire, "st2_reseaux_locaux_directeurs"));
        entity.setEtablissementLocauxDirecteursRld(FormUtils.getString(formulaire, "st2_etablissement_locaux_directeurs_rld"));
        entity.setDisposeArbres(FormUtils.getString(formulaire, "st2_dispose_arbres"));
        entity.setNombreArbresPlantes(FormUtils.getString(formulaire, "st2_nombre_arbres_plantes"));
        entity.setEnseignantsFormesPremiersSoins(FormUtils.getString(formulaire, "st2_enseignants_formes_premiers_soins"));
        entity.setCoinsDechets(FormUtils.getString(formulaire, "st2_coins_dechets"));
        entity.setFemmesEnseignantesRecrutees(FormUtils.getString(formulaire, "st2_femmes_enseignantes_recrutees"));
        entity.setEnseignantsFormesGenre(FormUtils.getString(formulaire, "st2_enseignants_formes_genre"));
        environnementRepository.persist(entity);
        
    }

    
    private void entitySetter(ResultatsENAFEPSante entity, Map<String, Object> formulaire, String formKey, String setter) {
        try {
            String value = FormUtils.getString(formulaire, formKey);
            ResultatsENAFEPSante.class
                .getMethod(setter, String.class)
                .invoke(entity, value);
        } catch (Exception e) {
            System.err.println("Erreur setter : " + setter);
            e.printStackTrace();
        }
    }



    public void saveResultatsENAFEPST2(FormSt formSt, Map<String, Object> formulaire) {
        ResultatsENAFEPSante entity = new ResultatsENAFEPSante();
        entity.setFormSt(formSt);

        entity.setEffectifElevesInscritG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_inscrit_g"));
        entity.setEffectifElevesInscritF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_inscrit_f"));
        entity.setEffectifElevesPresentG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_present_g"));
        entity.setEffectifElevesPresentF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_present_f"));

        entity.setTotalAdmisGReussieTest(FormUtils.getInteger(formulaire, "st2_total_admis_g_reussie_test"));
        entity.setTotalAdmisFReussieTest(FormUtils.getInteger(formulaire, "st2_total_admis_f_reussie_test"));

        entity.setEffectifElevesAdmisFrancaisG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_francais_g"));
        entity.setEffectifElevesAdmisFrancaisF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_francais_f"));

        entity.setEffectifElevesAdmisMathsG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_maths_g"));
        entity.setEffectifElevesAdmisMathsF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_maths_f"));

        entity.setTauxReussite(FormUtils.getDouble(formulaire, "st2_taux_reussite_enafep"));
        entity.setTauxAbandon(FormUtils.getDouble(formulaire, "st2_taux_abandon"));

        // Champs par niveau de 1 à 6
        entity.setNombreTotalEleves1(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_1"));
        entity.setNombreAbsencesEleves1(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_1"));
        entity.setNombreJoursOuvrables1(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_1"));
        entity.setNombreElevesBeneficiantsVisiteMedicales1(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_1"));
        entity.setNombreElevesBeneficiantsDeparasitage1(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_1"));

        entity.setNombreTotalEleves2(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_2"));
        entity.setNombreAbsencesEleves2(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_2"));
        entity.setNombreJoursOuvrables2(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_2"));
        entity.setNombreElevesBeneficiantsVisiteMedicales2(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_2"));
        entity.setNombreElevesBeneficiantsDeparasitage2(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_2"));

        entity.setNombreTotalEleves3(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_3"));
        entity.setNombreAbsencesEleves3(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_3"));
        entity.setNombreJoursOuvrables3(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_3"));
        entity.setNombreElevesBeneficiantsVisiteMedicales3(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_3"));
        entity.setNombreElevesBeneficiantsDeparasitage3(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_3"));

        entity.setNombreTotalEleves4(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_4"));
        entity.setNombreAbsencesEleves4(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_4"));
        entity.setNombreJoursOuvrables4(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_4"));
        entity.setNombreElevesBeneficiantsVisiteMedicales4(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_4"));
        entity.setNombreElevesBeneficiantsDeparasitage4(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_4"));

        entity.setNombreTotalEleves5(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_5"));
        entity.setNombreAbsencesEleves5(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_5"));
        entity.setNombreJoursOuvrables5(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_5"));
        entity.setNombreElevesBeneficiantsVisiteMedicales5(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_5"));
        entity.setNombreElevesBeneficiantsDeparasitage5(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_5"));

        entity.setNombreTotalEleves6(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_6"));
        entity.setNombreAbsencesEleves6(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_6"));
        entity.setNombreJoursOuvrables6(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_6"));
        entity.setNombreElevesBeneficiantsVisiteMedicales6(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_6"));
        entity.setNombreElevesBeneficiantsDeparasitage6(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_6"));

        resultatsENAFEPSanteRepository.persist(entity);
    }

    public void updateResultatsENAFEPST2(FormSt formSt, Map<String, Object> formulaire) {
        ResultatsENAFEPSante entity = resultatsENAFEPSanteRepository.find("formSt", formSt).firstResult();
        if (entity == null) {
            saveResultatsENAFEPST2(formSt, formulaire);
            return;
        }
        
        entity.setEffectifElevesInscritG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_inscrit_g"));
        entity.setEffectifElevesInscritF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_inscrit_f"));
        entity.setEffectifElevesPresentG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_present_g"));
        entity.setEffectifElevesPresentF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_present_f"));

        entity.setTotalAdmisGReussieTest(FormUtils.getInteger(formulaire, "st2_total_admis_g_reussie_test"));
        entity.setTotalAdmisFReussieTest(FormUtils.getInteger(formulaire, "st2_total_admis_f_reussie_test"));

        entity.setEffectifElevesAdmisFrancaisG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_francais_g"));
        entity.setEffectifElevesAdmisFrancaisF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_francais_f"));

        entity.setEffectifElevesAdmisMathsG(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_maths_g"));
        entity.setEffectifElevesAdmisMathsF(FormUtils.getInteger(formulaire, "st2_effectif_eleves_admis_maths_f"));

        entity.setTauxReussite(FormUtils.getDouble(formulaire, "st2_taux_reussite_enafep"));
        entity.setTauxAbandon(FormUtils.getDouble(formulaire, "st2_taux_abandon"));

        // Champs par niveau de 1 à 6
        entity.setNombreTotalEleves1(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_1"));
        entity.setNombreAbsencesEleves1(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_1"));
        entity.setNombreJoursOuvrables1(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_1"));
        entity.setNombreElevesBeneficiantsVisiteMedicales1(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_1"));
        entity.setNombreElevesBeneficiantsDeparasitage1(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_1"));

        entity.setNombreTotalEleves2(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_2"));
        entity.setNombreAbsencesEleves2(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_2"));
        entity.setNombreJoursOuvrables2(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_2"));
        entity.setNombreElevesBeneficiantsVisiteMedicales2(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_2"));
        entity.setNombreElevesBeneficiantsDeparasitage2(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_2"));

        entity.setNombreTotalEleves3(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_3"));
        entity.setNombreAbsencesEleves3(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_3"));
        entity.setNombreJoursOuvrables3(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_3"));
        entity.setNombreElevesBeneficiantsVisiteMedicales3(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_3"));
        entity.setNombreElevesBeneficiantsDeparasitage3(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_3"));

        entity.setNombreTotalEleves4(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_4"));
        entity.setNombreAbsencesEleves4(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_4"));
        entity.setNombreJoursOuvrables4(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_4"));
        entity.setNombreElevesBeneficiantsVisiteMedicales4(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_4"));
        entity.setNombreElevesBeneficiantsDeparasitage4(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_4"));

        entity.setNombreTotalEleves5(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_5"));
        entity.setNombreAbsencesEleves5(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_5"));
        entity.setNombreJoursOuvrables5(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_5"));
        entity.setNombreElevesBeneficiantsVisiteMedicales5(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_5"));
        entity.setNombreElevesBeneficiantsDeparasitage5(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_5"));

        entity.setNombreTotalEleves6(FormUtils.getInteger(formulaire, "st2_nombre_total_eleves_6"));
        entity.setNombreAbsencesEleves6(FormUtils.getInteger(formulaire, "st2_nombre_absences_eleves_6"));
        entity.setNombreJoursOuvrables6(FormUtils.getInteger(formulaire, "st2_nombre_jours_ouvrables_6"));
        entity.setNombreElevesBeneficiantsVisiteMedicales6(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_visite_medicales_6"));
        entity.setNombreElevesBeneficiantsDeparasitage6(FormUtils.getInteger(formulaire, "st2_nombre_eleves_beneficiants_deparasitage_6"));
        resultatsENAFEPSanteRepository.persist(entity);
        
    }

} 
