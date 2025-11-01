package org.epstesige.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Map;

import org.epstesige.models.FormSt;
import org.epstesige.models.FormUtils;
import org.epstesige.models.commun.*;
import org.epstesige.models.st_1.Enseignant;
import org.epstesige.repositories.commun.*;

@ApplicationScoped
public class CommunFormSaverService {

    @Inject InformationsGeneraleRepository informationsGeneraleRepository;
    @Inject LocalisationAdministrativeRepository localisationAdministrativeRepository;
    @Inject LocalisationScolaireRepository localisationScolaireRepository;
    @Inject ReferenceJuridiqueRepository referenceJuridiqueRepository;
    @Inject ReglementVigueurRepository reglementVigueurRepository;
    @Inject SanteSexuelleReproductiveRepository santeSexuelleReproductiveRepository;
    @Inject VihSidaRepository vihSidaRepository;
    @Inject ViolencesRepository violencesRepository;
    @Inject StatistiqueEnseignantsFormeRepository statistiqueEnseignantsFormeRepository;
    @Inject EducationEnvironnementaleRepository educationEnvironnementaleRepository;
    @Inject SensibilisationContreAbusRepository sensibilisationContreAbusRepository;
    @Inject InformationRelativePersonnelRepository informationRelativePersonnelRepository;
    @Inject CelluleOrientationFormationRepository celluleOrientationFormationRepository;
    @Inject InventaireBancRepository inventaireBancRepository;
    @Inject PersonnelRepository personnelRepository;

    @Transactional
    public void initializeInformationsGenerales(FormSt form) {
        InformationsGenerale info = new InformationsGenerale();
        info.setFormSt(form);
        informationsGeneraleRepository.persist(info);
        form.setInformationsGenerale(info);
    }

    @Transactional
    public void initializeLocalisationAdministrative(FormSt form) {
        LocalisationAdministrative locAdmin = new LocalisationAdministrative();
        locAdmin.setFormSt(form);
        localisationAdministrativeRepository.persist(locAdmin);
        form.setLocalisationAdministrative(locAdmin);
    }

    @Transactional
    public void initializeLocalisationScolaire(FormSt form) {
        LocalisationScolaire locScolaire = new LocalisationScolaire();
        locScolaire.setFormSt(form);
        localisationScolaireRepository.persist(locScolaire);
        form.setLocalisationScolaire(locScolaire);
    }

    @Transactional
    public void initializeReferenceJuridique(FormSt form) {
        ReferenceJuridique refJuridique = new ReferenceJuridique();
        refJuridique.setFormSt(form);
        referenceJuridiqueRepository.persist(refJuridique);
        form.setReferenceJuridique(refJuridique);
    }

    @Transactional
    public void initializeReglementVigueur(FormSt form) {
        ReglementVigueur reglement = new ReglementVigueur();
        reglement.setFormSt(form);
        reglementVigueurRepository.persist(reglement);
        form.setReglementVigueur(reglement);
    }

    @Transactional
    public void initializeSanteSexuelle(FormSt form) {
        SanteSexuelleReproductive santeSexuelle = new SanteSexuelleReproductive();
        santeSexuelle.setFormSt(form);
        santeSexuelleReproductiveRepository.persist(santeSexuelle);
        form.setSanteSexuelle(santeSexuelle);
    }

    @Transactional
    public void initializeVihSida(FormSt form) {
        VihSida vihSida = new VihSida();
        vihSida.setFormSt(form);
        vihSidaRepository.persist(vihSida);
        form.setVihSida(vihSida);
    }

    @Transactional
    public void initializeViolences(FormSt form) {
        Violences violences = new Violences();
        violences.setFormSt(form);
        violencesRepository.persist(violences);
        form.setViolences(violences);
    }

    @Transactional
    public void initializeStatistiquesEnseignants(FormSt form) {
        StatistiqueEnseignantsForme statistiquesEnseignants = new StatistiqueEnseignantsForme();
        statistiquesEnseignants.setFormSt(form);
        statistiqueEnseignantsFormeRepository.persist(statistiquesEnseignants);
        form.setStatistiquesEnseignants(statistiquesEnseignants);
    }

    @Transactional
    public void initializeEducationEnvironnementale(FormSt form) {
        EducationEnvironnementale educationEnvironnementale = new EducationEnvironnementale();
        educationEnvironnementale.setFormSt(form);
        educationEnvironnementaleRepository.persist(educationEnvironnementale);
        form.setEducationEnvironnementale(educationEnvironnementale);
    }

    @Transactional
    public void initializeSensibilisationAbus(FormSt form) {
        SensibilisationContreAbus sensibilisationAbus = new SensibilisationContreAbus();
        sensibilisationAbus.setFormSt(form);
        sensibilisationContreAbusRepository.persist(sensibilisationAbus);
        form.setSensibilisationAbus(sensibilisationAbus);
    }

    @Transactional
    public void initializeInfoPersonnel(FormSt form) {
        InformationRelativePersonnel infoPersonnel = new InformationRelativePersonnel();
        infoPersonnel.setFormSt(form);
        informationRelativePersonnelRepository.persist(infoPersonnel);
        form.setInfoPersonnel(infoPersonnel);
    }

    @Transactional
    public void initializeCelluleOrientation(FormSt form) {
        CelluleOrientationFormation celluleOrientation = new CelluleOrientationFormation();
        celluleOrientation.setFormSt(form);
        celluleOrientationFormationRepository.persist(celluleOrientation);
        form.setCelluleOrientation(celluleOrientation);
    }

    @Transactional
    public void initializePersonnel(FormSt form) {
        PersonnelEnseignant personnel = new PersonnelEnseignant();
        personnel.setFormSt(form);
        personnelRepository.persist(personnel);
        form.setPersonnel(personnel);
    }

    @Transactional
    public void initializeInventaireBanc(FormSt form) {
        InventaireBanc inventaireBanc = new InventaireBanc();
        inventaireBanc.setFormSt(form);
        inventaireBancRepository.persist(inventaireBanc);
        form.setInventaireBanc(inventaireBanc);
        // Pas de setter côté parent dans FormSt pour InventaireBanc
    }

    // ==============================
    // INVENTAIRE BANC
    // ==============================

    public void saveInventaireBanc(FormSt formSt, Map<String, Object> formulaire) {
        InventaireBanc inventaire = new InventaireBanc();
        inventaire.setFormSt(formSt);
        inventaire.setBanc1PlaceBon(parseInt(FormUtils.getString(formulaire, "banc_1_place_bon_etat")));
        inventaire.setBanc1PlaceMauvais(parseInt(FormUtils.getString(formulaire, "banc_1_place_mauvais_etat")));
        inventaire.setBanc2PlaceBon(parseInt(FormUtils.getString(formulaire, "banc_2_places_bon_etat")));
        inventaire.setBanc2PlaceMauvais(parseInt(FormUtils.getString(formulaire, "banc_2_places_mauvais_etat")));
        inventaire.setBanc3PlaceBon(parseInt(FormUtils.getString(formulaire, "banc_3_places_bon_etat")));
        inventaire.setBanc3PlaceMauvais(parseInt(FormUtils.getString(formulaire, "banc_3_places_mauvais_etat")));
        inventaire.setBanc4PlaceBon(parseInt(FormUtils.getString(formulaire, "banc_4_places_bon_etat")));
        inventaire.setBanc4PlaceMauvais(parseInt(FormUtils.getString(formulaire, "banc_4_places_mauvais_etat")));
        inventaire.setBancPlus4PlaceBon(parseInt(FormUtils.getString(formulaire, "banc_plus_4_places_bon_etat")));
        inventaire.setBancPlus4PlaceMauvais(parseInt(FormUtils.getString(formulaire, "banc_plus_4_places_mauvais_etat")));
        inventaire.setTotalBonEtat(parseInt(FormUtils.getString(formulaire, "total_bon_etat")));
        inventaire.setTotalMauvaisEtat(parseInt(FormUtils.getString(formulaire, "total_mauvais_etat")));
        inventaire.setTotalGeneral(parseInt(FormUtils.getString(formulaire, "total_general")));
        inventaireBancRepository.persist(inventaire);
        // Pas de setter côté parent dans FormSt pour InventaireBanc (non présent dans
        // ta classe)
    }

    // public void updateInventaireBanc(FormSt formSt, Map<String, Object> data) {
    // InventaireBanc inventaire = inventaireBancRepository.findByFormSt(formSt);
    // boolean isNew = false;
    // if (inventaire == null) {
    // inventaire = new InventaireBanc();
    // inventaireBancRepository.persist(inventaire);
    // inventaire.setFormSt(formSt);
    // isNew = true;
    // }

    // inventaire.setBanc1PlaceBon(parseInt(FormUtils.getString(data,
    // "banc_1_place_bon_etat")));
    // inventaire.setBanc1PlaceMauvais(parseInt(FormUtils.getString(data,
    // "banc_1_place_mauvais_etat")));
    // inventaire.setBanc2PlaceBon(parseInt(FormUtils.getString(data,
    // "banc_2_places_bon_etat")));
    // inventaire.setBanc2PlaceMauvais(parseInt(FormUtils.getString(data,
    // "banc_2_places_mauvais_etat")));
    // inventaire.setBanc3PlaceBon(parseInt(FormUtils.getString(data,
    // "banc_3_places_bon_etat")));
    // inventaire.setBanc3PlaceMauvais(parseInt(FormUtils.getString(data,
    // "banc_3_places_mauvais_etat")));
    // inventaire.setBanc4PlaceBon(parseInt(FormUtils.getString(data,
    // "banc_4_places_bon_etat")));
    // inventaire.setBanc4PlaceMauvais(parseInt(FormUtils.getString(data,
    // "banc_4_places_mauvais_etat")));
    // inventaire.setBancPlus4PlaceBon(parseInt(FormUtils.getString(data,
    // "banc_plus_4_places_bon_etat")));
    // inventaire.setBancPlus4PlaceMauvais(parseInt(FormUtils.getString(data,
    // "banc_plus_4_places_mauvais_etat")));
    // inventaire.setTotalBonEtat(parseInt(FormUtils.getString(data,
    // "total_bon_etat")));
    // inventaire.setTotalMauvaisEtat(parseInt(FormUtils.getString(data,
    // "total_mauvais_etat")));
    // inventaire.setTotalGeneral(parseInt(FormUtils.getString(data,
    // "total_general")));

    // }

    @Transactional
 public void updateInventaireBanc(FormSt formSt, Map<String, Object> data) {
     InventaireBanc inventaire = inventaireBancRepository.findByFormSt(formSt);

    if (inventaire == null) {
        inventaire = new InventaireBanc();
        inventaire.setFormSt(formSt);
        inventaireBancRepository.persist(inventaire);
        formSt.setInventaireBanc(inventaire); // si relation OneToOne
    }

    // Récupérer le bloc inventaireBancs
    Map<String, Object> invData = (Map<String, Object>) data.get("inventaireBancs");
    if (invData == null) {
        return; // rien à mettre à jour
    }

    inventaire.setBanc1PlaceBon(parseInt(FormUtils.getString(invData, "st_3_Banc1PlaceEnBonEtat")));
    inventaire.setBanc1PlaceMauvais(parseInt(FormUtils.getString(invData, "st_3_Banc1PlaceEnMauvaisEtat")));
    inventaire.setBanc2PlaceBon(parseInt(FormUtils.getString(invData, "st_3_Banc2PlaceEnBonEtat")));
    inventaire.setBanc2PlaceMauvais(parseInt(FormUtils.getString(invData, "st_3_Banc2PlaceEnMauvaisEtat")));
    inventaire.setBanc3PlaceBon(parseInt(FormUtils.getString(invData, "st_3_Banc3PlaceEnBonEtat")));
    inventaire.setBanc3PlaceMauvais(parseInt(FormUtils.getString(invData, "st_3_Banc3PlaceEnMauvaisEtat")));
    inventaire.setBanc4PlaceBon(parseInt(FormUtils.getString(invData, "st_3_Banc4PlaceEnBonEtat")));
    inventaire.setBanc4PlaceMauvais(parseInt(FormUtils.getString(invData, "st_3_Banc4PlaceEnMauvaisEtat")));
    inventaire.setBancPlus4PlaceBon(parseInt(FormUtils.getString(invData, "st_3_BancPlus4PlaceEnBonEtat")));
    inventaire.setBancPlus4PlaceMauvais(parseInt(FormUtils.getString(invData, "st_3_BancPlus4PlaceEnMauvaisEtat")));
    inventaire.setTotalBonEtat(parseInt(FormUtils.getString(invData, "totalBonEtat")));
    inventaire.setTotalMauvaisEtat(parseInt(FormUtils.getString(invData, "totalMauvaisEtat")));
    inventaire.setTotalGeneral(parseInt(FormUtils.getString(invData, "totalGeneral")));
}


    // ==============================
    // PERSONNEL
    // ==============================

    public void savePersonnel(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelEnseignant pers = new PersonnelEnseignant();
        pers.setFormSt(formSt);
        pers.setEducateursFormes(FormUtils.getString(formulaire, "educateurs_formes"));
        pers.setEducateursCotesPositifs(FormUtils.getString(formulaire, "educateurs_cotes_positifs"));
        pers.setEducateursInspectes(FormUtils.getString(formulaire, "educateurs_inspectes"));
        pers.setChefFormation(FormUtils.getString(formulaire, "chef_formation"));
        pers.setChefCotePositif(FormUtils.getString(formulaire, "chef_cote_positif"));
        personnelRepository.persist(pers);
        // Pas de setter côté parent pour PersonnelEnseignant dans ta classe FormSt
    }

    public void updatePersonnel(FormSt formSt, Map<String, Object> data) {
        PersonnelEnseignant pers = personnelRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (pers == null) {
            pers = new PersonnelEnseignant();
            pers.setFormSt(formSt);
            isNew = true;
        }
        pers.setEducateursFormes(FormUtils.getString(data, "educateurs_formes"));
        pers.setEducateursCotesPositifs(FormUtils.getString(data, "educateurs_cotes_positifs"));
        pers.setEducateursInspectes(FormUtils.getString(data, "educateurs_inspectes"));
        pers.setChefFormation(FormUtils.getString(data, "chef_formation"));
        pers.setChefCotePositif(FormUtils.getString(data, "chef_cote_positif"));
        if (isNew) {
            personnelRepository.persist(pers);
        }
    }

    // ==============================
    // INFORMATIONS GENERALES
    // ==============================

    public void saveInfosGenerales(FormSt formSt, Map<String, Object> formulaire) {
        InformationsGenerale info = new InformationsGenerale();
        info.setFormSt(formSt);
        info.setNomSecondEtablissement(FormUtils.getString(formulaire, "nom_second_etablissement"));
        info.setNombreCompartiments(FormUtils.getString(formulaire, "nombre_compartiments"));
        info.setCompartimentsFilles(FormUtils.getString(formulaire, "compartiments_filles"));
        info.setOrganismeProjet(FormUtils.getString(formulaire, "organisme_projet"));
        info.setReunionsPv(FormUtils.getString(formulaire, "reunions_pv"));
        info.setReunionsRapport(FormUtils.getString(formulaire, "reunions_rapport"));
        info.setProgrammesOfficiels(FormUtils.getString(formulaire, "programmes_officiels"));
        info.setCopa(FormUtils.getString(formulaire, "copa"));
        info.setCopaOperationnel(FormUtils.getString(formulaire, "copa_operationnel"));
        info.setNbrFemmesDansCopa(FormUtils.getString(formulaire, "nbr_femmes_dans_copa"));
        info.setNbrFemmesDansCoges(FormUtils.getString(formulaire, "nbr_femmes_dans_coge"));
        info.setCoges(FormUtils.getString(formulaire, "coges"));
        info.setCogesOperationnel(FormUtils.getString(formulaire, "coges_operationnel"));
        info.setLocauxUtilises(FormUtils.getString(formulaire, "locaux_utilises"));
        info.setPointEau(FormUtils.getString(formulaire, "point_eau"));
        info.setTypePointEau(FormUtils.getString(formulaire, "type_point_eau"));
        info.setSourcesEnergie(FormUtils.getString(formulaire, "sources_energie"));
        info.setTypeSourcesEnergie(FormUtils.getString(formulaire, "type_sources_energie"));
        info.setLatrines(FormUtils.getString(formulaire, "latrines"));
        info.setCourRecreation(FormUtils.getString(formulaire, "cour_recreation"));
        info.setTerrainJeux(FormUtils.getString(formulaire, "terrain_jeux"));
        info.setCloture(FormUtils.getString(formulaire, "cloture"));
        info.setNatureCloture(FormUtils.getString(formulaire, "nature_cloture"));
        info.setInternat(FormUtils.getString(formulaire, "internat"));
        info.setEtablissementPrisEnChargeProgrammeRefugies(FormUtils.getString(formulaire, "etablissement_pris_en_charge_programme_refugies"));
        info.setParQuelOrganisme(FormUtils.getString(formulaire, "par_quel_organisme"));
        info.setProjetEtablissement(FormUtils.getString(formulaire, "projet_etablissement"));
        info.setPrevisionBudgetaire(FormUtils.getString(formulaire, "prevision_budgetaire"));
        info.setPlanAction(FormUtils.getString(formulaire, "plan_action"));
        info.setTableauBord(FormUtils.getString(formulaire, "tableau_bord"));
        info.setRevuePerformance(FormUtils.getString(formulaire, "revue_performance"));
        informationsGeneraleRepository.persist(info);

        // 🔗 tenir le côté parent en phase (champ présent dans FormSt)
        formSt.setInformationsGenerale(info);
    }

    public void updateInfosGenerales(FormSt formSt, Map<String, Object> data) {
        InformationsGenerale info = informationsGeneraleRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (info == null) {
            info = new InformationsGenerale();
            info.setFormSt(formSt);
            informationsGeneraleRepository.persist(info);
            formSt.setInformationsGenerale(info); // 🔗
            isNew = true;
        }
        info.setNomSecondEtablissement(FormUtils.getString(data, "nom_second_etablissement"));
        info.setNombreCompartiments(FormUtils.getString(data, "nombre_compartiments"));
        info.setCompartimentsFilles(FormUtils.getString(data, "compartiments_filles"));
        info.setOrganismeProjet(FormUtils.getString(data, "organisme_projet"));
        info.setReunionsPv(FormUtils.getString(data, "reunions_pv"));
        info.setReunionsRapport(FormUtils.getString(data, "reunions_rapport"));
        info.setProgrammesOfficiels(FormUtils.getString(data, "programmes_officiels"));
        info.setCopa(FormUtils.getString(data, "copa"));
        info.setCopaOperationnel(FormUtils.getString(data, "copa_operationnel"));
        info.setNbrFemmesDansCopa(FormUtils.getString(data, "nbr_femmes_dans_copa"));
        info.setNbrFemmesDansCoges(FormUtils.getString(data, "nbr_femmes_dans_coge"));
        info.setCoges(FormUtils.getString(data, "coges"));
        info.setCogesOperationnel(FormUtils.getString(data, "coges_operationnel"));
        info.setLocauxUtilises(FormUtils.getString(data, "locaux_utilises"));
        info.setPointEau(FormUtils.getString(data, "point_eau"));
        info.setTypePointEau(FormUtils.getString(data, "type_point_eau"));
        info.setSourcesEnergie(FormUtils.getString(data, "sources_energie"));
        info.setTypeSourcesEnergie(FormUtils.getString(data, "type_sources_energie"));
        info.setLatrines(FormUtils.getString(data, "latrines"));
        info.setCourRecreation(FormUtils.getString(data, "cour_recreation"));
        info.setTerrainJeux(FormUtils.getString(data, "terrain_jeux"));
        info.setCloture(FormUtils.getString(data, "cloture"));
        info.setNatureCloture(FormUtils.getString(data, "nature_cloture"));
        info.setInternat(FormUtils.getString(data, "internat"));
        info.setEtablissementPrisEnChargeProgrammeRefugies(FormUtils.getString(data, "etablissement_pris_en_charge_programme_refugies"));
        info.setParQuelOrganisme(FormUtils.getString(data, "par_quel_organisme"));
        info.setProjetEtablissement(FormUtils.getString(data, "projet_etablissement"));
        info.setPrevisionBudgetaire(FormUtils.getString(data, "prevision_budgetaire"));
        info.setPlanAction(FormUtils.getString(data, "plan_action"));
        info.setTableauBord(FormUtils.getString(data, "tableau_bord"));
        info.setRevuePerformance(FormUtils.getString(data, "revue_performance"));
        // Pas de persist si déjà existant : JPA flush fera l’UPDATE
    }

    // ==============================
    // LOCALISATION ADMINISTRATIVE
    // ==============================

    public void saveLocalisationAdministrative(FormSt formSt, Map<String, Object> formulaire) {
        LocalisationAdministrative loc = new LocalisationAdministrative();
        loc.setFormSt(formSt);
        loc.setAnnee(FormUtils.getString(formulaire, "annee"));
        loc.setProvince(FormUtils.getString(formulaire, "province"));
        loc.setVille(FormUtils.getString(formulaire, "ville"));
        loc.setTerritoireCommune(FormUtils.getString(formulaire, "territoire_commune"));
        loc.setSecteur(FormUtils.getString(formulaire, "secteur"));
        loc.setVillage(FormUtils.getString(formulaire, "village"));
        loc.setProvinceEducationnelle(FormUtils.getString(formulaire, "province_educationnelle"));
        loc.setSousDivision(FormUtils.getString(formulaire, "sous_division"));
        loc.setCodeAdmEts(FormUtils.getString(formulaire, "code_adm_ets"));
        loc.setCodeAdmEtsAuto(FormUtils.getString(formulaire, "code_adm_ets_auto"));
        localisationAdministrativeRepository.persist(loc);

        // 🔗 côté parent
        formSt.setLocalisationAdministrative(loc);
    }

    public void updateLocalisationAdministrative(FormSt formSt, Map<String, Object> data) {
        LocalisationAdministrative loc = localisationAdministrativeRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (loc == null) {
            loc = new LocalisationAdministrative();
            loc.setFormSt(formSt);
            localisationAdministrativeRepository.persist(loc);
            formSt.setLocalisationAdministrative(loc); // 🔗
            isNew = true;
        }
        loc.setAnnee(FormUtils.getString(data, "annee"));
        loc.setProvince(FormUtils.getString(data, "province"));
        loc.setVille(FormUtils.getString(data, "ville"));
        loc.setTerritoireCommune(FormUtils.getString(data, "territoire_commune"));
        loc.setSecteur(FormUtils.getString(data, "secteur"));
        loc.setVillage(FormUtils.getString(data, "village"));
        loc.setProvinceEducationnelle(FormUtils.getString(data, "province_educationnelle"));
        loc.setSousDivision(FormUtils.getString(data, "sous_division"));
        loc.setCodeAdmEts(FormUtils.getString(data, "code_adm_ets"));
        loc.setCodeAdmEtsAuto(FormUtils.getString(data, "code_adm_ets_auto"));
        // Pas de persist si existant
    }

    // ==============================
    // LOCALISATION SCOLAIRE
    // ==============================

    public void saveLocalisationScolaire(FormSt formSt, Map<String, Object> formulaire) {
        LocalisationScolaire loc = new LocalisationScolaire();
        loc.setFormSt(formSt);
        loc.setLatitude(FormUtils.getString(formulaire, "latitude"));
        loc.setLongitude(FormUtils.getString(formulaire, "longitude"));
        loc.setAltitude(FormUtils.getString(formulaire, "altitude"));
        loc.setCentreRegroupement(FormUtils.getString(formulaire, "centre_regroupement"));
        loc.setMilieu(FormUtils.getString(formulaire, "milieu"));
        localisationScolaireRepository.persist(loc);

        // 🔗 côté parent
        formSt.setLocalisationScolaire(loc);
    }

    public void updateLocalisationScolaire(FormSt formSt, Map<String, Object> data) {
        LocalisationScolaire loc = localisationScolaireRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (loc == null) {
            loc = new LocalisationScolaire();
            loc.setFormSt(formSt);
            localisationScolaireRepository.persist(loc);
            formSt.setLocalisationScolaire(loc); // 🔗
            isNew = true;
        }
        loc.setLatitude(FormUtils.getString(data, "latitude"));
        loc.setLongitude(FormUtils.getString(data, "longitude"));
        loc.setAltitude(FormUtils.getString(data, "altitude"));
        loc.setCentreRegroupement(FormUtils.getString(data, "centre_regroupement"));
        loc.setMilieu(FormUtils.getString(data, "milieu"));
        // Pas de persist si existant
    }

    // ==============================
    // REFERENCE JURIDIQUE
    // ==============================

    public void saveReferenceJuridique(FormSt formSt, Map<String, Object> formulaire) {
        ReferenceJuridique ref = new ReferenceJuridique();
        ref.setFormSt(formSt);
        ref.setReferenceJuridique(FormUtils.getString(formulaire, "reference_juridique"));
        ref.setMatriculeSecope(FormUtils.getString(formulaire, "matricule_secope"));
        ref.setEtatEtablissement(FormUtils.getString(formulaire, "etat_etablissement"));
        ref.setRegimeGestion(FormUtils.getString(formulaire, "regime_gestion"));
        ref.setStatutOccupation(FormUtils.getString(formulaire, "statut_occupation"));
        referenceJuridiqueRepository.persist(ref);

        // 🔗 côté parent
        formSt.setReferenceJuridique(ref);
    }

    public void updateReferenceJuridique(FormSt formSt, Map<String, Object> data) {
        ReferenceJuridique ref = referenceJuridiqueRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (ref == null) {
            ref = new ReferenceJuridique();
            ref.setFormSt(formSt);
            referenceJuridiqueRepository.persist(ref);
            formSt.setReferenceJuridique(ref); // 🔗
            isNew = true;
        }
        ref.setReferenceJuridique(FormUtils.getString(data, "reference_juridique"));
        ref.setMatriculeSecope(FormUtils.getString(data, "matricule_secope"));
        ref.setEtatEtablissement(FormUtils.getString(data, "etat_etablissement"));
        ref.setRegimeGestion(FormUtils.getString(data, "regime_gestion"));
        ref.setStatutOccupation(FormUtils.getString(data, "statut_occupation"));
        // Pas de persist si existant
    }

    // ==============================
    // REGLEMENT EN VIGUEUR
    // ==============================

    public void saveReglementVigueur(FormSt formSt, Map<String, Object> formulaire) {
        ReglementVigueur reg = new ReglementVigueur();
        reg.setFormSt(formSt);
        reg.setReglementSecuritePhysique(Boolean.valueOf(FormUtils.getString(formulaire, "reglement_securite_physique")));
        reg.setReglementDiscrimination(Boolean.valueOf(FormUtils.getString(formulaire, "reglement_discrimination")));
        reg.setReglementHarcelement(Boolean.valueOf(FormUtils.getString(formulaire, "reglement_harcelement")));
        reglementVigueurRepository.persist(reg);

        // 🔗 côté parent (champ présent dans FormSt)
        formSt.setReglementVigueur(reg);
    }

    public void updateReglementVigueur(FormSt formSt, Map<String, Object> data) {
        ReglementVigueur reg = reglementVigueurRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (reg == null) {
            reg = new ReglementVigueur();
            reg.setFormSt(formSt);
            reglementVigueurRepository.persist(reg);
            formSt.setReglementVigueur(reg); // 🔗
            isNew = true;
        }
        reg.setReglementSecuritePhysique(Boolean.valueOf(FormUtils.getString(data, "reglement_securite_physique")));
        reg.setReglementDiscrimination(Boolean.valueOf(FormUtils.getString(data, "reglement_discrimination")));
        reg.setReglementHarcelement(Boolean.valueOf(FormUtils.getString(data, "reglement_harcelement")));
        // Pas de persist si existant
    }

    // ==============================
    // SANTE SEXUELLE
    // ==============================

    public void saveSanteSexuelle(FormSt formSt, Map<String, Object> formulaire) {
        SanteSexuelleReproductive ssr = new SanteSexuelleReproductive();
        ssr.setFormSt(formSt);
        ssr.setSanteReproductiveEnseigne(Boolean.valueOf(FormUtils.getString(formulaire, "sante_reproductive_enseigne")));
        ssr.setSanteReproductiveProgramme(Boolean.valueOf(FormUtils.getString(formulaire, "sante_reproductive_programme")));
        ssr.setSanteReproductiveDiscipline(Boolean.valueOf(FormUtils.getString(formulaire, "sante_reproductive_discipline")));
        ssr.setSanteReproductiveParascolaire(Boolean.valueOf(FormUtils.getString(formulaire, "sante_reproductive_parascolaire")));
        santeSexuelleReproductiveRepository.persist(ssr);
        // Pas de setter côté parent dans FormSt
    }

    public void updateSanteSexuelle(FormSt formSt, Map<String, Object> data) {
        SanteSexuelleReproductive ssr = santeSexuelleReproductiveRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (ssr == null) {
            ssr = new SanteSexuelleReproductive();
            ssr.setFormSt(formSt);
            santeSexuelleReproductiveRepository.persist(ssr);
            isNew = true;
        }
        ssr.setSanteReproductiveEnseigne(Boolean.valueOf(FormUtils.getString(data, "sante_reproductive_enseigne")));
        ssr.setSanteReproductiveProgramme(Boolean.valueOf(FormUtils.getString(data, "sante_reproductive_programme")));
        ssr.setSanteReproductiveDiscipline(Boolean.valueOf(FormUtils.getString(data, "sante_reproductive_discipline")));
        ssr.setSanteReproductiveParascolaire(
                Boolean.valueOf(FormUtils.getString(data, "sante_reproductive_parascolaire")));
    }

    // ==============================
    // VIH/SIDA
    // ==============================

    public void saveVihSida(FormSt formSt, Map<String, Object> formulaire) {
        VihSida vih = new VihSida();
        vih.setFormSt(formSt);
        vih.setVihSidaEnseigne(Boolean.valueOf(FormUtils.getString(formulaire, "vih_sida_enseigne")));
        vih.setVihSidaProgramme(Boolean.valueOf(FormUtils.getString(formulaire, "vih_sida_programme")));
        vih.setVihSidaDiscipline(Boolean.valueOf(FormUtils.getString(formulaire, "vih_sida_discipline")));
        vih.setVihSidaActiveParascolaire(Boolean.valueOf(FormUtils.getString(formulaire, "vih_sida_active_parascolaire")));
        vihSidaRepository.persist(vih);
    }

    public void updateVihSida(FormSt formSt, Map<String, Object> data) {
        VihSida vih = vihSidaRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (vih == null) {
            vih = new VihSida();
            vih.setFormSt(formSt);
            vihSidaRepository.persist(vih);
            isNew = true;
        }
        vih.setVihSidaEnseigne(Boolean.valueOf(FormUtils.getString(data, "vih_sida_enseigne")));
        vih.setVihSidaProgramme(Boolean.valueOf(FormUtils.getString(data, "vih_sida_programme")));
        vih.setVihSidaDiscipline(Boolean.valueOf(FormUtils.getString(data, "vih_sida_discipline")));
        vih.setVihSidaActiveParascolaire(Boolean.valueOf(FormUtils.getString(data, "vih_sida_active_parascolaire")));
    }

    // ==============================
    // VIOLENCES
    // ==============================

    public void saveViolences(FormSt formSt, Map<String, Object> formulaire) {
        Violences v = new Violences();
        v.setFormSt(formSt);
        v.setIntimidationG(parseInt(FormUtils.getString(formulaire, "intimidation_g")));
        v.setIntimidationF(parseInt(FormUtils.getString(formulaire, "intimidation_f")));
        v.setChatimentG(parseInt(FormUtils.getString(formulaire, "chatiment_g")));
        v.setChatimentF(parseInt(FormUtils.getString(formulaire, "chatiment_f")));
        v.setHarcelementG(parseInt(FormUtils.getString(formulaire, "harcelement_g")));
        v.setHarcelementF(parseInt(FormUtils.getString(formulaire, "harcelement_f")));
        v.setDiscriminationG(parseInt(FormUtils.getString(formulaire, "discrimination_g")));
        v.setDiscriminationF(parseInt(FormUtils.getString(formulaire, "discrimination_f")));
        v.setAbusSexuelsG(parseInt(FormUtils.getString(formulaire, "abus_sexuels_g")));
        v.setAbusSexuelsF(parseInt(FormUtils.getString(formulaire, "abus_sexuels_f")));
        v.setAutresViolencesG(parseInt(FormUtils.getString(formulaire, "autres_violences_g")));
        v.setAutresViolencesF(parseInt(FormUtils.getString(formulaire, "autres_violences_f")));
        v.setReunionsPvViolence(FormUtils.getString(formulaire, "reunions_pv_violence"));
        violencesRepository.persist(v);
    }

    public void updateViolences(FormSt formSt, Map<String, Object> data) {
        Violences v = violencesRepository.findByFormSt(formSt);
        // boolean isNew = false;
        if (v == null) {
            v = new Violences();
            v.setFormSt(formSt);
            // violencesRepository.persist(v);
            // isNew = true;
        }

        v.setIntimidationG(parseInt(FormUtils.getString(data, "intimidation_g")));
        v.setIntimidationF(parseInt(FormUtils.getString(data, "intimidation_f")));
        v.setChatimentG(parseInt(FormUtils.getString(data, "chatiment_g")));
        v.setChatimentF(parseInt(FormUtils.getString(data, "chatiment_f")));
        v.setHarcelementG(parseInt(FormUtils.getString(data, "harcelement_g")));
        v.setHarcelementF(parseInt(FormUtils.getString(data, "harcelement_f")));
        v.setDiscriminationG(parseInt(FormUtils.getString(data, "discrimination_g")));
        v.setDiscriminationF(parseInt(FormUtils.getString(data, "discrimination_f")));
        v.setAbusSexuelsG(parseInt(FormUtils.getString(data, "abus_sexuels_g")));
        v.setAbusSexuelsF(parseInt(FormUtils.getString(data, "abus_sexuels_f")));
        v.setAutresViolencesG(parseInt(FormUtils.getString(data, "autres_violences_g")));
        v.setAutresViolencesF(parseInt(FormUtils.getString(data, "autres_violences_f")));
        v.setReunionsPvViolence(FormUtils.getString(data, "reunions_pv_violence"));
    }

    // ==============================
    // STATISTIQUES ENSEIGNANTS
    // ==============================

    public void saveStatistiquesEnseignants(FormSt formSt, Map<String, Object> formulaire) {
        StatistiqueEnseignantsForme stat = new StatistiqueEnseignantsForme();
        stat.setFormSt(formSt);
        stat.setNbEnseignantsEvf(parseInt(FormUtils.getString(formulaire, "nb_enseignants_evf")));
        stat.setNbEnseignantsFormeH(parseInt(FormUtils.getString(formulaire, "nb_enseignants_forme_h")));
        stat.setNbEnseignantsFormeF(parseInt(FormUtils.getString(formulaire, "nb_enseignants_forme_f")));
        stat.setNbEnseignantsEvfDispenseH(parseInt(FormUtils.getString(formulaire, "nb_enseignants_dispense_h")));
        stat.setNbEnseignantsEvfDispenseF(parseInt(FormUtils.getString(formulaire, "nb_enseignants_dispense_f")));
        statistiqueEnseignantsFormeRepository.persist(stat);
    }

    public void updateStatistiquesEnseignants(FormSt formSt, Map<String, Object> data) {
        StatistiqueEnseignantsForme stat = statistiqueEnseignantsFormeRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (stat == null) {
            stat = new StatistiqueEnseignantsForme();
            stat.setFormSt(formSt);
            statistiqueEnseignantsFormeRepository.persist(stat);
            isNew = true;
        }
        stat.setNbEnseignantsEvf(parseInt(FormUtils.getString(data, "nb_enseignants_evf")));
        stat.setNbEnseignantsFormeH(parseInt(FormUtils.getString(data, "nb_enseignants_forme_h")));
        stat.setNbEnseignantsFormeF(parseInt(FormUtils.getString(data, "nb_enseignants_forme_f")));
        stat.setNbEnseignantsEvfDispenseH(parseInt(FormUtils.getString(data, "nb_enseignants_dispense_h")));
        stat.setNbEnseignantsEvfDispenseF(parseInt(FormUtils.getString(data, "nb_enseignants_dispense_f")));
    }

    // ==============================
    // EDUCATION ENVIRONNEMENTALE
    // ==============================

    public void saveEducationEnvironnementale(FormSt formSt, Map<String, Object> formulaire) {
        EducationEnvironnementale ed = new EducationEnvironnementale();
        ed.setFormSt(formSt);
        ed.setEducationEnvironnementaleEnseigne(Boolean.valueOf(FormUtils.getString(formulaire, "education_environnementale_enseigne")));
        ed.setEducationEnvironnementaleProgramme(Boolean.valueOf(FormUtils.getString(formulaire, "education_environnementale_programme")));
        ed.setEducationEnvironnementaleDiscipline(Boolean.valueOf(FormUtils.getString(formulaire, "education_environnementale_discipline")));
        ed.setEducationEnvironnementaleParascolaire(Boolean.valueOf(FormUtils.getString(formulaire, "education_environnementale_parascolaire")));
        educationEnvironnementaleRepository.persist(ed);
    }

    public void updateEducationEnvironnementale(FormSt formSt, Map<String, Object> data) {
        EducationEnvironnementale ed = educationEnvironnementaleRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (ed == null) {
            ed = new EducationEnvironnementale();
            ed.setFormSt(formSt);
            educationEnvironnementaleRepository.persist(ed);
            isNew = true;
        }
        ed.setEducationEnvironnementaleEnseigne(Boolean.valueOf(FormUtils.getString(data, "education_environnementale_enseigne")));
        ed.setEducationEnvironnementaleProgramme(Boolean.valueOf(FormUtils.getString(data, "education_environnementale_programme")));
        ed.setEducationEnvironnementaleDiscipline(Boolean.valueOf(FormUtils.getString(data, "education_environnementale_discipline")));
        ed.setEducationEnvironnementaleParascolaire(
                Boolean.valueOf(FormUtils.getString(data, "education_environnementale_parascolaire")));
    }

    // ==============================
    // SENSIBILISATION CONTRE ABUS
    // ==============================

    public void saveSensibilisationAbus(FormSt formSt, Map<String, Object> formulaire) {
        SensibilisationContreAbus s = new SensibilisationContreAbus();
        s.setFormSt(formSt);
        s.setSensibilisationAbusEnseigne(Boolean.valueOf(FormUtils.getString(formulaire, "sensibilisation_abus_enseigne")));
        s.setSensibilisationAbusProgramme(Boolean.valueOf(FormUtils.getString(formulaire, "sensibilisation_abus_programme")));
        s.setSensibilisationAbusDiscipline(Boolean.valueOf(FormUtils.getString(formulaire, "sensibilisation_abus_discipline")));
        s.setSensibilisationAbusParascolaire(Boolean.valueOf(FormUtils.getString(formulaire, "sensibilisation_abus_parascolaire")));
        sensibilisationContreAbusRepository.persist(s);
    }

    public void updateSensibilisationAbus(FormSt formSt, Map<String, Object> data) {
        SensibilisationContreAbus s = sensibilisationContreAbusRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (s == null) {
            s = new SensibilisationContreAbus();
            s.setFormSt(formSt);
            sensibilisationContreAbusRepository.persist(s);
            isNew = true;
        }
        s.setSensibilisationAbusEnseigne(Boolean.valueOf(FormUtils.getString(data, "sensibilisation_abus_enseigne")));
        s.setSensibilisationAbusProgramme(Boolean.valueOf(FormUtils.getString(data, "sensibilisation_abus_programme")));
        s.setSensibilisationAbusDiscipline(Boolean.valueOf(FormUtils.getString(data, "sensibilisation_abus_discipline")));
        s.setSensibilisationAbusParascolaire(
                Boolean.valueOf(FormUtils.getString(data, "sensibilisation_abus_parascolaire")));
    }

    // ==============================
    // INFORMATION RELATIVE AU PERSONNEL
    // ==============================

    public void saveInfoPersonnel(FormSt formSt, Map<String, Object> formulaire) {
        InformationRelativePersonnel info = new InformationRelativePersonnel();
        info.setFormSt(formSt);
        info.setNom(FormUtils.getString(formulaire, "nom"));
        info.setSexe(FormUtils.getString(formulaire, "sexe"));
        info.setAnneeDeNaissance(FormUtils.getString(formulaire, "annee_de_naissance"));
        info.setMatriculeSecope(FormUtils.getString(formulaire, "matricule_secope"));
        info.setSituationSalariale(FormUtils.getString(formulaire, "situation_salariale"));
        info.setAnneeEngagement(FormUtils.getString(formulaire, "annee_engagement"));
        info.setQualification(FormUtils.getString(formulaire, "qualification"));
        info.setFonction(FormUtils.getString(formulaire, "fonction"));
        info.setAnneeEtudes(FormUtils.getString(formulaire, "annee_etudes"));
        informationRelativePersonnelRepository.persist(info);
    }

    public void updateInfoPersonnel(FormSt formSt, Map<String, Object> data) {
        InformationRelativePersonnel info = informationRelativePersonnelRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (info == null) {
            info = new InformationRelativePersonnel();
            info.setFormSt(formSt);
            informationRelativePersonnelRepository.persist(info);
            isNew = true;
        }
        info.setNom(FormUtils.getString(data, "nom"));
        info.setSexe(FormUtils.getString(data, "sexe"));
        info.setAnneeDeNaissance(FormUtils.getString(data, "annee_de_naissance"));
        info.setMatriculeSecope(FormUtils.getString(data, "matricule_secope"));
        info.setSituationSalariale(FormUtils.getString(data, "situation_salariale"));
        info.setAnneeEngagement(FormUtils.getString(data, "annee_engagement"));
        info.setQualification(FormUtils.getString(data, "qualification"));
        info.setFonction(FormUtils.getString(data, "fonction"));
        info.setAnneeEtudes(FormUtils.getString(data, "annee_etudes"));
    }

    // ==============================
    // CELLULE ORIENTATION
    // ==============================

    public void saveCelluleOrientation(FormSt formSt, Map<String, Object> formulaire) {
        CelluleOrientationFormation cell = new CelluleOrientationFormation();
        cell.setFormSt(formSt);
        cell.setCelluleOrientationEvf(Boolean.valueOf(FormUtils.getString(formulaire, "cellule_orientation_evf")));
        cell.setEnseignantsEvfFormes(Boolean.valueOf(FormUtils.getString(formulaire, "enseignants_evf_formes")));
        celluleOrientationFormationRepository.persist(cell);
    }

    public void updateCelluleOrientation(FormSt formSt, Map<String, Object> data) {
        CelluleOrientationFormation cell = celluleOrientationFormationRepository.findByFormSt(formSt);
        boolean isNew = false;
        if (cell == null) {
            cell = new CelluleOrientationFormation();
            cell.setFormSt(formSt);
            celluleOrientationFormationRepository.persist(cell);
            isNew = true;
        }
        cell.setCelluleOrientationEvf(Boolean.valueOf(FormUtils.getString(data, "cellule_orientation_evf")));
        cell.setEnseignantsEvfFormes(Boolean.valueOf(FormUtils.getString(data, "enseignants_evf_formes")));
    }

    // ==============================
    // Helpers
    // ==============================

    private Integer parseInt(String value) {
        try {
            return value != null ? Integer.parseInt(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
