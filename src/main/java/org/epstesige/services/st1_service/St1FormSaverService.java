package org.epstesige.services.st1_service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Map;

import org.epstesige.dto.Form;
import org.epstesige.models.FormSt;
import org.epstesige.models.FormUtils;
import org.epstesige.models.st_1.*;

import org.epstesige.repositories.st1_repo.*;

@ApplicationScoped
public class St1FormSaverService {

    @Inject EnseignantsSt1Repository enseignantsRepository;
    @Inject InfrastructureSt1Repository infrastructureRepository;
    @Inject EffectifsSt1Repository effectifsRepository;
    @Inject GroupesSpecifiquesRepository groupesSpecifiquesRepository;
    @Inject LocauxRepository locauxRepository;
    @Inject ManuelsGuidesRepository manuelsGuidesRepository;
    
    @Inject PersonnelAdministratifRepository personnelAdministratifRepository;
    @Inject GuidesEducateurRepository guidesEducateurRepository;

    public void saveSt1SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        saveEnseignantsST1(formSt, formulaire);
        saveInfrastructureST1(formSt, formulaire);
        saveEffectifsST1(formSt, formulaire);
        saveGroupesSpecifiquesST1(formSt, formulaire);
        saveLocauxST1(formSt, formulaire);
        saveManuelsEnfantsST1(formSt, formulaire);
        savePersonnelAdministratifST1(formSt, formulaire);
        saveGuidesEducateursST1(formSt, formulaire);
    }

    @Transactional
    public void initializeSt1SpecificFields(FormSt form) {
        // Enseignant
        Enseignant enseignant = new Enseignant();
        enseignant.setFormSt(form);
        enseignantsRepository.persist(enseignant);
        form.setEnseignantST1(enseignant);

        // Infrastructure
        Infrastructure infrastructure = new Infrastructure();
        infrastructure.setFormSt(form);
        infrastructureRepository.persist(infrastructure);
        form.setInfrastructureST1(infrastructure);

        // EffectifsParAge
        EffectifsParAge effectifsParAge = new EffectifsParAge();
        effectifsParAge.setFormSt(form);
        effectifsRepository.persist(effectifsParAge);
        form.setEffectifsParAgeST1(effectifsParAge);

        // GroupesSpecifiques
        GroupesSpecifiques groupesSpecifiques = new GroupesSpecifiques();
        groupesSpecifiques.setFormSt(form);
        groupesSpecifiquesRepository.persist(groupesSpecifiques);
        form.setGroupesSpecifiquesST1(groupesSpecifiques);

        // Locaux
        Locaux locaux = new Locaux();
        locaux.setFormSt(form);
        locauxRepository.persist(locaux);
        form.setLocauxST1(locaux);

        // ManuelsEnfants
        ManuelsEnfants manuelsEnfants = new ManuelsEnfants();
        manuelsEnfants.setFormSt(form);
        manuelsGuidesRepository.persist(manuelsEnfants);
        form.setManuelsEnfantsST1(manuelsEnfants);

        // PersonnelAdministratif
        PersonnelAdministratif personnelAdministratif = new PersonnelAdministratif();
        personnelAdministratif.setFormSt(form);
        personnelAdministratifRepository.persist(personnelAdministratif);
        form.setPersonnelAdministratifST1(personnelAdministratif);

        // GuidesEducateurs
        GuidesEducateurs guidesEducateurs = new GuidesEducateurs();
        guidesEducateurs.setFormSt(form);
        guidesEducateurRepository.persist(guidesEducateurs);
        form.setGuidesEducateursST1(guidesEducateurs);
    }

    private void saveEnseignantsST1(FormSt formSt, Map<String, Object> formulaire) {
        Enseignant enseignant = new Enseignant();
        enseignant.setFormSt(formSt);
        enseignant.setEnseignantsD4Hommes1ere(FormUtils.getString(formulaire,"enseignants_d4_hommes_1ere"));
        enseignant.setEnseignantsD4Femmes1ere(FormUtils.getString(formulaire,"enseignants_d4_femmes_1ere"));
        enseignant.setEnseignantsD4Hommes2eme(FormUtils.getString(formulaire,"enseignants_d4_hommes_2eme"));
        enseignant.setEnseignantsD4Femmes2eme(FormUtils.getString(formulaire,"enseignants_d4_femmes_2eme"));
        enseignant.setEnseignantsD4Hommes3eme(FormUtils.getString(formulaire,"enseignants_d4_hommes_3eme"));
        enseignant.setEnseignantsD4Femmes3eme(FormUtils.getString(formulaire,"enseignants_d4_femmes_3eme"));
        enseignant.setEnseignantsEMHommes1ere(FormUtils.getString(formulaire,"enseignants_em_hommes_1ere"));
        enseignant.setEnseignantsEMFemmes1ere(FormUtils.getString(formulaire,"enseignants_em_femmes_1ere"));
        enseignant.setEnseignantsEMHommes2eme(FormUtils.getString(formulaire,"enseignants_em_hommes_2eme"));
        enseignant.setEnseignantsEMFemmes2eme(FormUtils.getString(formulaire,"enseignants_em_femmes_2eme"));
        enseignant.setEnseignantsEMHommes3eme(FormUtils.getString(formulaire,"enseignants_em_hommes_3eme"));
        enseignant.setEnseignantsEMFemmes3eme(FormUtils.getString(formulaire,"enseignants_em_femmes_3eme"));
        enseignant.setEnseignantsD4PHommes1ere(FormUtils.getString(formulaire,"enseignants_d4p_hommes_1ere"));
        enseignant.setEnseignantsD4PFemmes1ere(FormUtils.getString(formulaire,"enseignants_d4p_femmes_1ere"));
        enseignant.setEnseignantsD4PHommes2eme(FormUtils.getString(formulaire,"enseignants_d4p_hommes_2eme"));
        enseignant.setEnseignantsD4PFemmes2eme(FormUtils.getString(formulaire,"enseignants_d4p_femmes_2eme"));
        enseignant.setEnseignantsD4PHommes3eme(FormUtils.getString(formulaire,"enseignants_d4p_hommes_3eme"));
        enseignant.setEnseignantsD4PFemmes3eme(FormUtils.getString(formulaire,"enseignants_d4p_femmes_3eme"));
        enseignant.setEnseignantsP6Hommes1ere(FormUtils.getString(formulaire,"enseignants_p6_hommes_1ere"));
        enseignant.setEnseignantsP6Femmes1ere(FormUtils.getString(formulaire,"enseignants_p6_femmes_1ere"));
        enseignant.setEnseignantsP6Hommes2eme(FormUtils.getString(formulaire,"enseignants_p6_hommes_2eme"));
        enseignant.setEnseignantsP6Femmes2eme(FormUtils.getString(formulaire,"enseignants_p6_femmes_2eme"));
        enseignant.setEnseignantsP6Hommes3eme(FormUtils.getString(formulaire,"enseignants_p6_hommes_3eme"));
        enseignant.setEnseignantsP6Femmes3eme(FormUtils.getString(formulaire,"enseignants_p6_femmes_3eme"));
        enseignant.setEnseignantsD6Hommes1ere(FormUtils.getString(formulaire,"enseignants_d6_hommes_1ere"));
        enseignant.setEnseignantsD6Femmes1ere(FormUtils.getString(formulaire,"enseignants_d6_femmes_1ere"));
        enseignant.setEnseignantsD6Hommes2eme(FormUtils.getString(formulaire,"enseignants_d6_hommes_2eme"));
        enseignant.setEnseignantsD6Femmes2eme(FormUtils.getString(formulaire,"enseignants_d6_femmes_2eme"));
        enseignant.setEnseignantsD6Hommes3eme(FormUtils.getString(formulaire,"enseignants_d6_hommes_3eme"));
        enseignant.setEnseignantsD6Femmes3eme(FormUtils.getString(formulaire,"enseignants_d6_femmes_3eme"));
        enseignant.setEnseignantsAutresHommes1ere(FormUtils.getString(formulaire,"enseignants_autres_hommes_1ere"));
        enseignant.setEnseignantsAutresFemmes1ere(FormUtils.getString(formulaire,"enseignants_autres_femmes_1ere"));
        enseignant.setEnseignantsAutresHommes2eme(FormUtils.getString(formulaire,"enseignants_autres_hommes_2eme"));
        enseignant.setEnseignantsAutresFemmes2eme(FormUtils.getString(formulaire,"enseignants_autres_femmes_2eme"));
        enseignant.setEnseignantsAutresHommes3eme(FormUtils.getString(formulaire,"enseignants_autres_hommes_3eme"));
        enseignant.setEnseignantsAutresFemmes3eme(FormUtils.getString(formulaire,"enseignants_autres_femmes_3eme"));
        enseignant.setPersonnelEligibleRetraite(FormUtils.getString(formulaire,"personnel_eligible_retraite"));
        enseignantsRepository.persist(enseignant);
    }

    private void saveInfrastructureST1(FormSt formSt, Map<String, Object> formulaire) {
        Infrastructure infra = new Infrastructure();
        infra.setFormSt(formSt);
        infra.setNbSallesAutorisees1ere(FormUtils.getString(formulaire,"nb_salles_autorisees_1ere"));
        infra.setNbSallesOrganisees1ere(FormUtils.getString(formulaire,"nb_salles_organisees_1ere"));
        infra.setNbSallesAutorisees2eme(FormUtils.getString(formulaire,"nb_salles_autorisees_2eme"));
        infra.setNbSallesOrganisees2eme(FormUtils.getString(formulaire,"nb_salles_organisees_2eme"));
        infra.setNbSallesAutorisees3eme(FormUtils.getString(formulaire,"nb_salles_autorisees_3eme"));
        infra.setNbSallesOrganisees3eme(FormUtils.getString(formulaire,"nb_salles_organisees_3eme"));
        infrastructureRepository.persist(infra);
    }

private void saveEffectifsST1(FormSt formSt, Map<String, Object> formulaire) {
    EffectifsParAge effectifs = new EffectifsParAge();
    effectifs.setFormSt(formSt);
    effectifs.setEffectifGarconsMoins3ans1ere(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_1ere"));
    effectifs.setEffectifFillesMoins3ans1ere(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_1ere"));
    effectifs.setEffectifGarcons3ans1ere(FormUtils.getString(formulaire, "effectif_garcons_3ans_1ere"));
    effectifs.setEffectifFilles3ans1ere(FormUtils.getString(formulaire, "effectif_filles_3ans_1ere"));
    effectifs.setEffectifGarcons4ans1ere(FormUtils.getString(formulaire, "effectif_garcons_4ans_1ere"));
    effectifs.setEffectifFilles4ans1ere(FormUtils.getString(formulaire, "effectif_filles_4ans_1ere"));
    effectifs.setEffectifGarcons5ans1ere(FormUtils.getString(formulaire, "effectif_garcons_5ans_1ere"));
    effectifs.setEffectifFilles5ans1ere(FormUtils.getString(formulaire, "effectif_filles_5ans_1ere"));
    effectifs.setEffectifGarconsPlus5ans1ere(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_1ere"));
    effectifs.setEffectifFillesPlus5ans1ere(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_1ere"));
    effectifs.setEffectifGarconsMoins3ans2eme(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_2eme"));
    effectifs.setEffectifFillesMoins3ans2eme(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_2eme"));
    effectifs.setEffectifGarcons3ans2eme(FormUtils.getString(formulaire, "effectif_garcons_3ans_2eme"));
    effectifs.setEffectifFilles3ans2eme(FormUtils.getString(formulaire, "effectif_filles_3ans_2eme"));
    effectifs.setEffectifGarcons4ans2eme(FormUtils.getString(formulaire, "effectif_garcons_4ans_2eme"));
    effectifs.setEffectifFilles4ans2eme(FormUtils.getString(formulaire, "effectif_filles_4ans_2eme"));
    effectifs.setEffectifGarcons5ans2eme(FormUtils.getString(formulaire, "effectif_garcons_5ans_2eme"));
    effectifs.setEffectifFilles5ans2eme(FormUtils.getString(formulaire, "effectif_filles_5ans_2eme"));
    effectifs.setEffectifGarconsPlus5ans2eme(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_2eme"));
    effectifs.setEffectifFillesPlus5ans2eme(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_2eme"));
    effectifs.setEffectifGarconsMoins3ans3eme(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_3eme"));
    effectifs.setEffectifFillesMoins3ans3eme(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_3eme"));
    effectifs.setEffectifGarcons3ans3eme(FormUtils.getString(formulaire, "effectif_garcons_3ans_3eme"));
    effectifs.setEffectifFilles3ans3eme(FormUtils.getString(formulaire, "effectif_filles_3ans_3eme"));
    effectifs.setEffectifGarcons4ans3eme(FormUtils.getString(formulaire, "effectif_garcons_4ans_3eme"));
    effectifs.setEffectifFilles4ans3eme(FormUtils.getString(formulaire, "effectif_filles_4ans_3eme"));
    effectifs.setEffectifGarcons5ans3eme(FormUtils.getString(formulaire, "effectif_garcons_5ans_3eme"));
    effectifs.setEffectifFilles5ans3eme(FormUtils.getString(formulaire, "effectif_filles_5ans_3eme"));
    effectifs.setEffectifGarconsPlus5ans3eme(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_3eme"));
    effectifs.setEffectifFillesPlus5ans3eme(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_3eme"));
    effectifsRepository.persist(effectifs);
}

private void saveGroupesSpecifiquesST1(FormSt formSt, Map<String, Object> formulaire) {
    GroupesSpecifiques groupes = new GroupesSpecifiques();
    groupes.setFormSt(formSt);
    groupes.setAutochtonesGarcons1ere(FormUtils.getString(formulaire, "autochtones_garcons_1ere"));
    groupes.setAutochtonesFilles1ere(FormUtils.getString(formulaire, "autochtones_filles_1ere"));
    groupes.setEtrangersGarcons1ere(FormUtils.getString(formulaire, "etrangers_garcons_1ere"));
    groupes.setEtrangersFilles1ere(FormUtils.getString(formulaire, "etrangers_filles_1ere"));
    groupes.setOrphelinsGarcons1ere(FormUtils.getString(formulaire, "orphelins_garcons_1ere"));
    groupes.setOrphelinsFilles1ere(FormUtils.getString(formulaire, "orphelins_filles_1ere"));
    groupes.setRefugiesGarcons1ere(FormUtils.getString(formulaire, "refugies_garcons_1ere"));
    groupes.setRefugiesFilles1ere(FormUtils.getString(formulaire, "refugies_filles_1ere"));
    groupes.setDeplacesInternesGarcons1ere(FormUtils.getString(formulaire, "deplaces_internes_garcons_1ere"));
    groupes.setDeplacesInternesFilles1ere(FormUtils.getString(formulaire, "deplaces_internes_filles_1ere"));
    groupes.setDeplacesExternesGarcons1ere(FormUtils.getString(formulaire, "deplaces_externes_garcons_1ere"));
    groupes.setDeplacesExternesFilles1ere(FormUtils.getString(formulaire, "deplaces_externes_filles_1ere"));
    groupes.setReintegrantsGarcons1ere(FormUtils.getString(formulaire, "reintegrants_garcons_1ere"));
    groupes.setReintegrantsFilles1ere(FormUtils.getString(formulaire, "reintegrants_filles_1ere"));
    groupes.setHandicapsGarcons1ere(FormUtils.getString(formulaire, "handicaps_garcons_1ere"));
    groupes.setHandicapsFilles1ere(FormUtils.getString(formulaire, "handicaps_filles_1ere"));
    groupes.setAutochtonesGarcons2eme(FormUtils.getString(formulaire, "autochtones_garcons_2eme"));
    groupes.setAutochtonesFilles2eme(FormUtils.getString(formulaire, "autochtones_filles_2eme"));
    groupes.setEtrangersGarcons2eme(FormUtils.getString(formulaire, "etrangers_garcons_2eme"));
    groupes.setEtrangersFilles2eme(FormUtils.getString(formulaire, "etrangers_filles_2eme"));
    groupes.setOrphelinsGarcons2eme(FormUtils.getString(formulaire, "orphelins_garcons_2eme"));
    groupes.setOrphelinsFilles2eme(FormUtils.getString(formulaire, "orphelins_filles_2eme"));
    groupes.setRefugiesGarcons2eme(FormUtils.getString(formulaire, "refugies_garcons_2eme"));
    groupes.setRefugiesFilles2eme(FormUtils.getString(formulaire, "refugies_filles_2eme"));
    groupes.setDeplacesInternesGarcons2eme(FormUtils.getString(formulaire, "deplaces_internes_garcons_2eme"));
    groupes.setDeplacesInternesFilles2eme(FormUtils.getString(formulaire, "deplaces_internes_filles_2eme"));
    groupes.setDeplacesExternesGarcons2eme(FormUtils.getString(formulaire, "deplaces_externes_garcons_2eme"));
    groupes.setDeplacesExternesFilles2eme(FormUtils.getString(formulaire, "deplaces_externes_filles_2eme"));
    groupes.setReintegrantsGarcons2eme(FormUtils.getString(formulaire, "reintegrants_garcons_2eme"));
    groupes.setReintegrantsFilles2eme(FormUtils.getString(formulaire, "reintegrants_filles_2eme"));
    groupes.setHandicapsGarcons2eme(FormUtils.getString(formulaire, "handicaps_garcons_2eme"));
    groupes.setHandicapsFilles2eme(FormUtils.getString(formulaire, "handicaps_filles_2eme"));
    groupes.setAutochtonesGarcons3eme(FormUtils.getString(formulaire, "autochtones_garcons_3eme"));
    groupes.setAutochtonesFilles3eme(FormUtils.getString(formulaire, "autochtones_filles_3eme"));
    groupes.setEtrangersGarcons3eme(FormUtils.getString(formulaire, "etrangers_garcons_3eme"));
    groupes.setEtrangersFilles3eme(FormUtils.getString(formulaire, "etrangers_filles_3eme"));
    groupes.setOrphelinsGarcons3eme(FormUtils.getString(formulaire, "orphelins_garcons_3eme"));
    groupes.setOrphelinsFilles3eme(FormUtils.getString(formulaire, "orphelins_filles_3eme"));
    groupes.setRefugiesGarcons3eme(FormUtils.getString(formulaire, "refugies_garcons_3eme"));
    groupes.setRefugiesFilles3eme(FormUtils.getString(formulaire, "refugies_filles_3eme"));
    groupes.setDeplacesInternesGarcons3eme(FormUtils.getString(formulaire, "deplaces_internes_garcons_3eme"));
    groupes.setDeplacesInternesFilles3eme(FormUtils.getString(formulaire, "deplaces_internes_filles_3eme"));
    groupes.setDeplacesExternesGarcons3eme(FormUtils.getString(formulaire, "deplaces_externes_garcons_3eme"));
    groupes.setDeplacesExternesFilles3eme(FormUtils.getString(formulaire, "deplaces_externes_filles_3eme"));
    groupes.setReintegrantsGarcons3eme(FormUtils.getString(formulaire, "reintegrants_garcons_3eme"));
    groupes.setReintegrantsFilles3eme(FormUtils.getString(formulaire, "reintegrants_filles_3eme"));
    groupes.setHandicapsGarcons3eme(FormUtils.getString(formulaire, "handicaps_garcons_3eme"));
    groupes.setHandicapsFilles3eme(FormUtils.getString(formulaire, "handicaps_filles_3eme"));
    groupesSpecifiquesRepository.persist(groupes);
}

private void saveLocauxST1(FormSt formSt, Map<String, Object> formulaire) {
    Locaux locaux = new Locaux();
    locaux.setFormSt(formSt);
    locaux.setSalleActivitesDurBon(FormUtils.getString(formulaire, "salle_activites_dur_bon"));
    locaux.setSalleActivitesDurMauvais(FormUtils.getString(formulaire, "salle_activites_dur_mauvais"));
    locaux.setSalleActivitesSemidurBon(FormUtils.getString(formulaire, "salle_activites_semidur_bon"));
    locaux.setSalleActivitesSemidurMauvais(FormUtils.getString(formulaire, "salle_activites_semidur_mauvais"));
    locaux.setSalleActivitesTerreBon(FormUtils.getString(formulaire, "salle_activites_terre_bon"));
    locaux.setSalleActivitesTerreMauvais(FormUtils.getString(formulaire, "salle_activites_terre_mauvais"));
    locaux.setSalleActivitesPailleBon(FormUtils.getString(formulaire, "salle_activites_paille_bon"));
    locaux.setSalleActivitesPailleMauvais(FormUtils.getString(formulaire, "salle_activites_paille_mauvais"));
    locaux.setSalleActivitesDetruits(FormUtils.getString(formulaire, "salle_activites_detruits"));
    locaux.setSalleReposDurBon(FormUtils.getString(formulaire, "salle_repos_dur_bon"));
    locaux.setSalleReposDurMauvais(FormUtils.getString(formulaire, "salle_repos_dur_mauvais"));
    locaux.setSalleReposSemidurBon(FormUtils.getString(formulaire, "salle_repos_semidur_bon"));
    locaux.setSalleReposSemidurMauvais(FormUtils.getString(formulaire, "salle_repos_semidur_mauvais"));
    locaux.setSalleReposTerreBon(FormUtils.getString(formulaire, "salle_repos_terre_bon"));
    locaux.setSalleReposTerreMauvais(FormUtils.getString(formulaire, "salle_repos_terre_mauvais"));
    locaux.setSalleReposPailleBon(FormUtils.getString(formulaire, "salle_repos_paille_bon"));
    locaux.setSalleReposPailleMauvais(FormUtils.getString(formulaire, "salle_repos_paille_mauvais"));
    locaux.setSalleJeuxDurBon(FormUtils.getString(formulaire, "salle_jeux_dur_bon"));
    locaux.setSalleJeuxDurMauvais(FormUtils.getString(formulaire, "salle_jeux_dur_mauvais"));
    locaux.setSalleJeuxSemidurBon(FormUtils.getString(formulaire, "salle_jeux_semidur_bon"));
    locaux.setSalleJeuxSemidurMauvais(FormUtils.getString(formulaire, "salle_jeux_semidur_mauvais"));
    locaux.setSalleJeuxTerreBon(FormUtils.getString(formulaire, "salle_jeux_terre_bon"));
    locaux.setSalleJeuxTerreMauvais(FormUtils.getString(formulaire, "salle_jeux_terre_mauvais"));
    locaux.setSalleJeuxPailleBon(FormUtils.getString(formulaire, "salle_jeux_paille_bon"));
    locaux.setSalleJeuxPailleMauvais(FormUtils.getString(formulaire, "salle_jeux_paille_mauvais"));
    locaux.setSalleAttenteDurBon(FormUtils.getString(formulaire, "salle_attente_dur_bon"));
    locaux.setSalleAttenteDurMauvais(FormUtils.getString(formulaire, "salle_attente_dur_mauvais"));
    locaux.setSalleAttenteSemidurBon(FormUtils.getString(formulaire, "salle_attente_semidur_bon"));
    locaux.setSalleAttenteSemidurMauvais(FormUtils.getString(formulaire, "salle_attente_semidur_mauvais"));
    locaux.setSalleAttenteTerreBon(FormUtils.getString(formulaire, "salle_attente_terre_bon"));
    locaux.setSalleAttenteTerreMauvais(FormUtils.getString(formulaire, "salle_attente_terre_mauvais"));
    locaux.setSalleAttentePailleBon(FormUtils.getString(formulaire, "salle_attente_paille_bon"));
    locaux.setSalleAttentePailleMauvais(FormUtils.getString(formulaire, "salle_attente_paille_mauvais"));
    locaux.setBureauDurBon(FormUtils.getString(formulaire, "bureau_dur_bon"));
    locaux.setBureauDurMauvais(FormUtils.getString(formulaire, "bureau_dur_mauvais"));
    locaux.setBureauSemidurBon(FormUtils.getString(formulaire, "bureau_semidur_bon"));
    locaux.setBureauSemidurMauvais(FormUtils.getString(formulaire, "bureau_semidur_mauvais"));
    locaux.setBureauTerreBon(FormUtils.getString(formulaire, "bureau_terre_bon"));
    locaux.setBureauTerreMauvais(FormUtils.getString(formulaire, "bureau_terre_mauvais"));
    locaux.setBureauPailleBon(FormUtils.getString(formulaire, "bureau_paille_bon"));
    locaux.setBureauPailleMauvais(FormUtils.getString(formulaire, "bureau_paille_mauvais"));
    locaux.setMagasinDurBon(FormUtils.getString(formulaire, "magasin_dur_bon"));
    locaux.setMagasinDurMauvais(FormUtils.getString(formulaire, "magasin_dur_mauvais"));
    locaux.setMagasinSemidurBon(FormUtils.getString(formulaire, "magasin_semidur_bon"));
    locaux.setMagasinSemidurMauvais(FormUtils.getString(formulaire, "magasin_semidur_mauvais"));
    locaux.setMagasinTerreBon(FormUtils.getString(formulaire, "magasin_terre_bon"));
    locaux.setMagasinTerreMauvais(FormUtils.getString(formulaire, "magasin_terre_mauvais"));
    locaux.setMagasinPailleBon(FormUtils.getString(formulaire, "magasin_paille_bon"));
    locaux.setMagasinPailleMauvais(FormUtils.getString(formulaire, "magasin_paille_mauvais"));
    locauxRepository.persist(locaux);
}

private void saveManuelsEnfantsST1(FormSt formSt, Map<String, Object> formulaire) {
    ManuelsEnfants manuels = new ManuelsEnfants();
    manuels.setFormSt(formSt);

    manuels.setManuelsFrancais1ere(FormUtils.getString(formulaire, "manuels_francais_1ere"));
    manuels.setManuelsComptage1ere(FormUtils.getString(formulaire, "manuels_comptage_1ere"));
    manuels.setManuelsEveil1ere(FormUtils.getString(formulaire, "manuels_eveil_1ere"));
    manuels.setManuelsEtudeDuMilieu1ere(FormUtils.getString(formulaire, "manuels_etude_du_milieu_1ere"));
    manuels.setManuelsThemesTransversaux1ere(FormUtils.getString(formulaire, "manuels_themes_transversaux_1ere"));
    manuels.setManuelsAutres1ere(FormUtils.getString(formulaire, "manuels_autres_1ere"));

    manuels.setManuelsFrancais2eme(FormUtils.getString(formulaire, "manuels_francais_2eme"));
    manuels.setManuelsComptage2eme(FormUtils.getString(formulaire, "manuels_comptage_2eme"));
    manuels.setManuelsEveil2eme(FormUtils.getString(formulaire, "manuels_eveil_2eme"));
    manuels.setManuelsEtudeDuMilieu2eme(FormUtils.getString(formulaire, "manuels_etude_du_milieu_2eme"));
    manuels.setManuelsThemesTransversaux2eme(FormUtils.getString(formulaire, "manuels_themes_transversaux_2eme"));
    manuels.setManuelsAutres2eme(FormUtils.getString(formulaire, "manuels_autres_2eme"));

    manuels.setManuelsFrancais3eme(FormUtils.getString(formulaire, "manuels_francais_3eme"));
    manuels.setManuelsComptage3eme(FormUtils.getString(formulaire, "manuels_comptage_3eme"));
    manuels.setManuelsEveil3eme(FormUtils.getString(formulaire, "manuels_eveil_3eme"));
    manuels.setManuelsEtudeDuMilieu3eme(FormUtils.getString(formulaire, "manuels_etude_du_milieu_3eme"));
    manuels.setManuelsThemesTransversaux3eme(FormUtils.getString(formulaire, "manuels_themes_transversaux_3eme"));
    manuels.setManuelsAutres3eme(FormUtils.getString(formulaire, "manuels_autres_3eme"));
    manuelsGuidesRepository.persist(manuels);
}

private void savePersonnelAdministratifST1(FormSt formSt, Map<String, Object> formulaire) {
    PersonnelAdministratif adm = new PersonnelAdministratif();
    adm.setFormSt(formSt);

    adm.setD4DirecteurH(FormUtils.getString(formulaire, "d4_directeur_h"));
    adm.setD4DirecteurF(FormUtils.getString(formulaire, "d4_directeur_f"));
    adm.setD4DirecteurAdjointH(FormUtils.getString(formulaire, "d4_directeur_adjoint_h"));
    adm.setD4DirecteurAdjointF(FormUtils.getString(formulaire, "d4_directeur_adjoint_f"));
    adm.setD4SurveillantH(FormUtils.getString(formulaire, "d4_surveillant_h"));
    adm.setD4SurveillantF(FormUtils.getString(formulaire, "d4_surveillant_f"));
    adm.setD4OuvrierH(FormUtils.getString(formulaire, "d4_ouvrier_h"));
    adm.setD4OuvrierF(FormUtils.getString(formulaire, "d4_ouvrier_f"));

    adm.setEmDirecteurH(FormUtils.getString(formulaire, "em_directeur_h"));
    adm.setEmDirecteurF(FormUtils.getString(formulaire, "em_directeur_f"));
    adm.setEmDirecteurAdjointH(FormUtils.getString(formulaire, "em_directeur_adjoint_h"));
    adm.setEmDirecteurAdjointF(FormUtils.getString(formulaire, "em_directeur_adjoint_f"));
    adm.setEmSurveillantH(FormUtils.getString(formulaire, "em_surveillant_h"));
    adm.setEmSurveillantF(FormUtils.getString(formulaire, "em_surveillant_f"));
    adm.setEmOuvrierH(FormUtils.getString(formulaire, "em_ouvrier_h"));
    adm.setEmOuvrierF(FormUtils.getString(formulaire, "em_ouvrier_f"));

    adm.setP6DirecteurH(FormUtils.getString(formulaire, "p6_directeur_h"));
    adm.setP6DirecteurF(FormUtils.getString(formulaire, "p6_directeur_f"));
    adm.setP6DirecteurAdjointH(FormUtils.getString(formulaire, "p6_directeur_adjoint_h"));
    adm.setP6DirecteurAdjointF(FormUtils.getString(formulaire, "p6_directeur_adjoint_f"));
    adm.setP6SurveillantH(FormUtils.getString(formulaire, "p6_surveillant_h"));
    adm.setP6SurveillantF(FormUtils.getString(formulaire, "p6_surveillant_f"));
    adm.setP6OuvrierH(FormUtils.getString(formulaire, "p6_ouvrier_h"));
    adm.setP6OuvrierF(FormUtils.getString(formulaire, "p6_ouvrier_f"));

    adm.setD6DirecteurH(FormUtils.getString(formulaire, "d6_directeur_h"));
    adm.setD6DirecteurF(FormUtils.getString(formulaire, "d6_directeur_f"));
    adm.setD6DirecteurAdjointH(FormUtils.getString(formulaire, "d6_directeur_adjoint_h"));
    adm.setD6DirecteurAdjointF(FormUtils.getString(formulaire, "d6_directeur_adjoint_f"));
    adm.setD6SurveillantH(FormUtils.getString(formulaire, "d6_surveillant_h"));
    adm.setD6SurveillantF(FormUtils.getString(formulaire, "d6_surveillant_f"));
    adm.setD6OuvrierH(FormUtils.getString(formulaire, "d6_ouvrier_h"));
    adm.setD6OuvrierF(FormUtils.getString(formulaire, "d6_ouvrier_f"));

    adm.setAutresDirecteurH(FormUtils.getString(formulaire, "autres_directeur_h"));
    adm.setAutresDirecteurF(FormUtils.getString(formulaire, "autres_directeur_f"));
    adm.setAutresDirecteurAdjointH(FormUtils.getString(formulaire, "autres_directeur_adjoint_h"));
    adm.setAutresDirecteurAdjointF(FormUtils.getString(formulaire, "autres_directeur_adjoint_f"));
    adm.setAutresSurveillantH(FormUtils.getString(formulaire, "autres_surveillant_h"));
    adm.setAutresSurveillantF(FormUtils.getString(formulaire, "autres_surveillant_f"));
    adm.setAutresOuvrierH(FormUtils.getString(formulaire, "autres_ouvrier_h"));
    adm.setAutresOuvrierF(FormUtils.getString(formulaire, "autres_ouvrier_f"));
    personnelAdministratifRepository.persist(adm);
}

private void saveGuidesEducateursST1(FormSt formSt, Map<String, Object> formulaire) {
    GuidesEducateurs guides = new GuidesEducateurs();
    guides.setFormSt(formSt);

    guides.setGuidesFrancais1ere(FormUtils.getString(formulaire, "guides_francais_1ere"));
    guides.setGuidesComptage1ere(FormUtils.getString(formulaire, "guides_comptage_1ere"));
    guides.setGuidesEveil1ere(FormUtils.getString(formulaire, "guides_eveil_1ere"));
    guides.setGuidesEtudeDuMilieu1ere(FormUtils.getString(formulaire, "guides_etude_du_milieu_1ere"));
    guides.setGuidesThemesTransversaux1ere(FormUtils.getString(formulaire, "guides_themes_transversaux_1ere"));
    guides.setGuidesAutres1ere(FormUtils.getString(formulaire, "guides_autres_1ere"));

    guides.setGuidesFrancais2eme(FormUtils.getString(formulaire, "guides_francais_2eme"));
    guides.setGuidesComptage2eme(FormUtils.getString(formulaire, "guides_comptage_2eme"));
    guides.setGuidesEveil2eme(FormUtils.getString(formulaire, "guides_eveil_2eme"));
    guides.setGuidesEtudeDuMilieu2eme(FormUtils.getString(formulaire, "guides_etude_du_milieu_2eme"));
    guides.setGuidesThemesTransversaux2eme(FormUtils.getString(formulaire, "guides_themes_transversaux_2eme"));
    guides.setGuidesAutres2eme(FormUtils.getString(formulaire, "guides_autres_2eme"));

    guides.setGuidesFrancais3eme(FormUtils.getString(formulaire, "guides_francais_3eme"));
    guides.setGuidesComptage3eme(FormUtils.getString(formulaire, "guides_comptage_3eme"));
    guides.setGuidesEveil3eme(FormUtils.getString(formulaire, "guides_eveil_3eme"));
    guides.setGuidesEtudeDuMilieu3eme(FormUtils.getString(formulaire, "guides_etude_du_milieu_3eme"));
    guides.setGuidesThemesTransversaux3eme(FormUtils.getString(formulaire, "guides_themes_transversaux_3eme"));
    guides.setGuidesAutres3eme(FormUtils.getString(formulaire, "guides_autres_3eme"));
    guidesEducateurRepository.persist(guides);
}

    public void updateSt1SpecificFieldspublic(FormSt formSt, Map<String, Object> formulaire) {
        updateEnseignantsST1(formSt, formulaire);
        updateInfrastructureST1(formSt, formulaire);
        updateEffectifsST1(formSt, formulaire);
        updateGroupesSpecifiquesST1(formSt, formulaire);
        updateLocauxST1(formSt, formulaire);
        updateManuelsEnfantsST1(formSt, formulaire);
        updatePersonnelAdministratifST1(formSt, formulaire);
        updateGuidesEducateursST1(formSt, formulaire);
    }

    private void updateEnseignantsST1(FormSt formSt, Map<String, Object> formulaire) {
        Enseignant enseignant = enseignantsRepository.findByFormSt(formSt);
        if (enseignant == null) {
            enseignant = new Enseignant();
            enseignant.setFormSt(formSt);
        }
        enseignant.setEnseignantsD4Hommes1ere(FormUtils.getString(formulaire,"enseignants_d4_hommes_1ere"));
        enseignant.setEnseignantsD4Femmes1ere(FormUtils.getString(formulaire,"enseignants_d4_femmes_1ere"));
        enseignant.setEnseignantsD4Hommes2eme(FormUtils.getString(formulaire,"enseignants_d4_hommes_2eme"));
        enseignant.setEnseignantsD4Femmes2eme(FormUtils.getString(formulaire,"enseignants_d4_femmes_2eme"));
        enseignant.setEnseignantsD4Hommes3eme(FormUtils.getString(formulaire,"enseignants_d4_hommes_3eme"));
        enseignant.setEnseignantsD4Femmes3eme(FormUtils.getString(formulaire,"enseignants_d4_femmes_3eme"));
        enseignant.setEnseignantsEMHommes1ere(FormUtils.getString(formulaire,"enseignants_em_hommes_1ere"));
        enseignant.setEnseignantsEMFemmes1ere(FormUtils.getString(formulaire,"enseignants_em_femmes_1ere"));
        enseignant.setEnseignantsEMHommes2eme(FormUtils.getString(formulaire,"enseignants_em_hommes_2eme"));
        enseignant.setEnseignantsEMFemmes2eme(FormUtils.getString(formulaire,"enseignants_em_femmes_2eme"));
        enseignant.setEnseignantsEMHommes3eme(FormUtils.getString(formulaire,"enseignants_em_hommes_3eme"));
        enseignant.setEnseignantsEMFemmes3eme(FormUtils.getString(formulaire,"enseignants_em_femmes_3eme"));
        enseignant.setEnseignantsD4PHommes1ere(FormUtils.getString(formulaire,"enseignants_d4p_hommes_1ere"));
        enseignant.setEnseignantsD4PFemmes1ere(FormUtils.getString(formulaire,"enseignants_d4p_femmes_1ere"));
        enseignant.setEnseignantsD4PHommes2eme(FormUtils.getString(formulaire,"enseignants_d4p_hommes_2eme"));
        enseignant.setEnseignantsD4PFemmes2eme(FormUtils.getString(formulaire,"enseignants_d4p_femmes_2eme"));
        enseignant.setEnseignantsD4PHommes3eme(FormUtils.getString(formulaire,"enseignants_d4p_hommes_3eme"));
        enseignant.setEnseignantsD4PFemmes3eme(FormUtils.getString(formulaire,"enseignants_d4p_femmes_3eme"));
        enseignant.setEnseignantsP6Hommes1ere(FormUtils.getString(formulaire,"enseignants_p6_hommes_1ere"));
        enseignant.setEnseignantsP6Femmes1ere(FormUtils.getString(formulaire,"enseignants_p6_femmes_1ere"));
        enseignant.setEnseignantsP6Hommes2eme(FormUtils.getString(formulaire,"enseignants_p6_hommes_2eme"));
        enseignant.setEnseignantsP6Femmes2eme(FormUtils.getString(formulaire,"enseignants_p6_femmes_2eme"));
        enseignant.setEnseignantsP6Hommes3eme(FormUtils.getString(formulaire,"enseignants_p6_hommes_3eme"));
        enseignant.setEnseignantsP6Femmes3eme(FormUtils.getString(formulaire,"enseignants_p6_femmes_3eme"));
        enseignant.setEnseignantsD6Hommes1ere(FormUtils.getString(formulaire,"enseignants_d6_hommes_1ere"));
        enseignant.setEnseignantsD6Femmes1ere(FormUtils.getString(formulaire,"enseignants_d6_femmes_1ere"));
        enseignant.setEnseignantsD6Hommes2eme(FormUtils.getString(formulaire,"enseignants_d6_hommes_2eme"));
        enseignant.setEnseignantsD6Femmes2eme(FormUtils.getString(formulaire,"enseignants_d6_femmes_2eme"));
        enseignant.setEnseignantsD6Hommes3eme(FormUtils.getString(formulaire,"enseignants_d6_hommes_3eme"));
        enseignant.setEnseignantsD6Femmes3eme(FormUtils.getString(formulaire,"enseignants_d6_femmes_3eme"));
        enseignant.setEnseignantsAutresHommes1ere(FormUtils.getString(formulaire,"enseignants_autres_hommes_1ere"));
        enseignant.setEnseignantsAutresFemmes1ere(FormUtils.getString(formulaire,"enseignants_autres_femmes_1ere"));
        enseignant.setEnseignantsAutresHommes2eme(FormUtils.getString(formulaire,"enseignants_autres_hommes_2eme"));
        enseignant.setEnseignantsAutresFemmes2eme(FormUtils.getString(formulaire,"enseignants_autres_femmes_2eme"));
        enseignant.setEnseignantsAutresHommes3eme(FormUtils.getString(formulaire,"enseignants_autres_hommes_3eme"));
        enseignant.setEnseignantsAutresFemmes3eme(FormUtils.getString(formulaire,"enseignants_autres_femmes_3eme"));
        enseignant.setPersonnelEligibleRetraite(FormUtils.getString(formulaire,"personnel_eligible_retraite"));
        enseignantsRepository.persist(enseignant);
    }

    private void updateInfrastructureST1(FormSt formSt, Map<String, Object> formulaire) {
        Infrastructure infra = infrastructureRepository.findByFormSt(formSt);
        if (infra == null) {
            infra = new Infrastructure();
            infra.setFormSt(formSt);
        }
        infra.setNbSallesAutorisees1ere(FormUtils.getString(formulaire,"nb_salles_autorisees_1ere"));
        infra.setNbSallesOrganisees1ere(FormUtils.getString(formulaire,"nb_salles_organisees_1ere"));
        infra.setNbSallesAutorisees2eme(FormUtils.getString(formulaire,"nb_salles_autorisees_2eme"));
        infra.setNbSallesOrganisees2eme(FormUtils.getString(formulaire,"nb_salles_organisees_2eme"));
        infra.setNbSallesAutorisees3eme(FormUtils.getString(formulaire,"nb_salles_autorisees_3eme"));
        infra.setNbSallesOrganisees3eme(FormUtils.getString(formulaire,"nb_salles_organisees_3eme"));
        infrastructureRepository.persist(infra);
    }

    private void updateEffectifsST1(FormSt formSt, Map<String, Object> formulaire) {
        EffectifsParAge effectifs = effectifsRepository.findByFormSt(formSt);
        if (effectifs == null) {
            effectifs = new EffectifsParAge();
            effectifs.setFormSt(formSt);
        }
        effectifs.setEffectifGarconsMoins3ans1ere(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_1ere"));
        effectifs.setEffectifFillesMoins3ans1ere(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_1ere"));
        effectifs.setEffectifGarcons3ans1ere(FormUtils.getString(formulaire, "effectif_garcons_3ans_1ere"));
        effectifs.setEffectifFilles3ans1ere(FormUtils.getString(formulaire, "effectif_filles_3ans_1ere"));
        effectifs.setEffectifGarcons4ans1ere(FormUtils.getString(formulaire, "effectif_garcons_4ans_1ere"));
        effectifs.setEffectifFilles4ans1ere(FormUtils.getString(formulaire, "effectif_filles_4ans_1ere"));
        effectifs.setEffectifGarcons5ans1ere(FormUtils.getString(formulaire, "effectif_garcons_5ans_1ere"));
        effectifs.setEffectifFilles5ans1ere(FormUtils.getString(formulaire, "effectif_filles_5ans_1ere"));
        effectifs.setEffectifGarconsPlus5ans1ere(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_1ere"));
        effectifs.setEffectifFillesPlus5ans1ere(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_1ere"));
        effectifs.setEffectifGarconsMoins3ans2eme(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_2eme"));
        effectifs.setEffectifFillesMoins3ans2eme(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_2eme"));
        effectifs.setEffectifGarcons3ans2eme(FormUtils.getString(formulaire, "effectif_garcons_3ans_2eme"));
        effectifs.setEffectifFilles3ans2eme(FormUtils.getString(formulaire, "effectif_filles_3ans_2eme"));
        effectifs.setEffectifGarcons4ans2eme(FormUtils.getString(formulaire, "effectif_garcons_4ans_2eme"));
        effectifs.setEffectifFilles4ans2eme(FormUtils.getString(formulaire, "effectif_filles_4ans_2eme"));
        effectifs.setEffectifGarcons5ans2eme(FormUtils.getString(formulaire, "effectif_garcons_5ans_2eme"));
        effectifs.setEffectifFilles5ans2eme(FormUtils.getString(formulaire, "effectif_filles_5ans_2eme"));
        effectifs.setEffectifGarconsPlus5ans2eme(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_2eme"));
        effectifs.setEffectifFillesPlus5ans2eme(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_2eme"));
        effectifs.setEffectifGarconsMoins3ans3eme(FormUtils.getString(formulaire, "effectif_garcons_moins_3ans_3eme"));
        effectifs.setEffectifFillesMoins3ans3eme(FormUtils.getString(formulaire, "effectif_filles_moins_3ans_3eme"));
        effectifs.setEffectifGarcons3ans3eme(FormUtils.getString(formulaire, "effectif_garcons_3ans_3eme"));
        effectifs.setEffectifFilles3ans3eme(FormUtils.getString(formulaire, "effectif_filles_3ans_3eme"));
        effectifs.setEffectifGarcons4ans3eme(FormUtils.getString(formulaire, "effectif_garcons_4ans_3eme"));
        effectifs.setEffectifFilles4ans3eme(FormUtils.getString(formulaire, "effectif_filles_4ans_3eme"));
        effectifs.setEffectifGarcons5ans3eme(FormUtils.getString(formulaire, "effectif_garcons_5ans_3eme"));
        effectifs.setEffectifFilles5ans3eme(FormUtils.getString(formulaire, "effectif_filles_5ans_3eme"));
        effectifs.setEffectifGarconsPlus5ans3eme(FormUtils.getString(formulaire, "effectif_garcons_plus_5ans_3eme"));
        effectifs.setEffectifFillesPlus5ans3eme(FormUtils.getString(formulaire, "effectif_filles_plus_5ans_3eme"));
        effectifsRepository.persist(effectifs);
    }

    private void updateGroupesSpecifiquesST1(FormSt formSt, Map<String, Object> formulaire) {
        GroupesSpecifiques groupes = groupesSpecifiquesRepository.findByFormSt(formSt);
        if (groupes == null) {
            groupes = new GroupesSpecifiques();
            groupes.setFormSt(formSt);
        }
        groupes.setAutochtonesGarcons1ere(FormUtils.getString(formulaire, "autochtones_garcons_1ere"));
        groupes.setAutochtonesFilles1ere(FormUtils.getString(formulaire, "autochtones_filles_1ere"));
        groupes.setEtrangersGarcons1ere(FormUtils.getString(formulaire, "etrangers_garcons_1ere"));
        groupes.setEtrangersFilles1ere(FormUtils.getString(formulaire, "etrangers_filles_1ere"));
        groupes.setOrphelinsGarcons1ere(FormUtils.getString(formulaire, "orphelins_garcons_1ere"));
        groupes.setOrphelinsFilles1ere(FormUtils.getString(formulaire, "orphelins_filles_1ere"));
        groupes.setRefugiesGarcons1ere(FormUtils.getString(formulaire, "refugies_garcons_1ere"));
        groupes.setRefugiesFilles1ere(FormUtils.getString(formulaire, "refugies_filles_1ere"));
        groupes.setDeplacesInternesGarcons1ere(FormUtils.getString(formulaire, "deplaces_internes_garcons_1ere"));
        groupes.setDeplacesInternesFilles1ere(FormUtils.getString(formulaire, "deplaces_internes_filles_1ere"));
        groupes.setDeplacesExternesGarcons1ere(FormUtils.getString(formulaire, "deplaces_externes_garcons_1ere"));
        groupes.setDeplacesExternesFilles1ere(FormUtils.getString(formulaire, "deplaces_externes_filles_1ere"));
        groupes.setReintegrantsGarcons1ere(FormUtils.getString(formulaire, "reintegrants_garcons_1ere"));
        groupes.setReintegrantsFilles1ere(FormUtils.getString(formulaire, "reintegrants_filles_1ere"));
        groupes.setHandicapsGarcons1ere(FormUtils.getString(formulaire, "handicaps_garcons_1ere"));
        groupes.setHandicapsFilles1ere(FormUtils.getString(formulaire, "handicaps_filles_1ere"));
        groupes.setAutochtonesGarcons2eme(FormUtils.getString(formulaire, "autochtones_garcons_2eme"));
        groupes.setAutochtonesFilles2eme(FormUtils.getString(formulaire, "autochtones_filles_2eme"));
        groupes.setEtrangersGarcons2eme(FormUtils.getString(formulaire, "etrangers_garcons_2eme"));
        groupes.setEtrangersFilles2eme(FormUtils.getString(formulaire, "etrangers_filles_2eme"));
        groupes.setOrphelinsGarcons2eme(FormUtils.getString(formulaire, "orphelins_garcons_2eme"));
        groupes.setOrphelinsFilles2eme(FormUtils.getString(formulaire, "orphelins_filles_2eme"));
        groupes.setRefugiesGarcons2eme(FormUtils.getString(formulaire, "refugies_garcons_2eme"));
        groupes.setRefugiesFilles2eme(FormUtils.getString(formulaire, "refugies_filles_2eme"));
        groupes.setDeplacesInternesGarcons2eme(FormUtils.getString(formulaire, "deplaces_internes_garcons_2eme"));
        groupes.setDeplacesInternesFilles2eme(FormUtils.getString(formulaire, "deplaces_internes_filles_2eme"));
        groupes.setDeplacesExternesGarcons2eme(FormUtils.getString(formulaire, "deplaces_externes_garcons_2eme"));
        groupes.setDeplacesExternesFilles2eme(FormUtils.getString(formulaire, "deplaces_externes_filles_2eme"));
        groupes.setReintegrantsGarcons2eme(FormUtils.getString(formulaire, "reintegrants_garcons_2eme"));
        groupes.setReintegrantsFilles2eme(FormUtils.getString(formulaire, "reintegrants_filles_2eme"));
        groupes.setHandicapsGarcons2eme(FormUtils.getString(formulaire, "handicaps_garcons_2eme"));
        groupes.setHandicapsFilles2eme(FormUtils.getString(formulaire, "handicaps_filles_2eme"));
        groupes.setAutochtonesGarcons3eme(FormUtils.getString(formulaire, "autochtones_garcons_3eme"));
        groupes.setAutochtonesFilles3eme(FormUtils.getString(formulaire, "autochtones_filles_3eme"));
        groupes.setEtrangersGarcons3eme(FormUtils.getString(formulaire, "etrangers_garcons_3eme"));
        groupes.setEtrangersFilles3eme(FormUtils.getString(formulaire, "etrangers_filles_3eme"));
        groupes.setOrphelinsGarcons3eme(FormUtils.getString(formulaire, "orphelins_garcons_3eme"));
        groupes.setOrphelinsFilles3eme(FormUtils.getString(formulaire, "orphelins_filles_3eme"));
        groupes.setRefugiesGarcons3eme(FormUtils.getString(formulaire, "refugies_garcons_3eme"));
        groupes.setRefugiesFilles3eme(FormUtils.getString(formulaire, "refugies_filles_3eme"));
        groupes.setDeplacesInternesGarcons3eme(FormUtils.getString(formulaire, "deplaces_internes_garcons_3eme"));
        groupes.setDeplacesInternesFilles3eme(FormUtils.getString(formulaire, "deplaces_internes_filles_3eme"));
        groupes.setDeplacesExternesGarcons3eme(FormUtils.getString(formulaire, "deplaces_externes_garcons_3eme"));
        groupes.setDeplacesExternesFilles3eme(FormUtils.getString(formulaire, "deplaces_externes_filles_3eme"));
        groupes.setReintegrantsGarcons3eme(FormUtils.getString(formulaire, "reintegrants_garcons_3eme"));
        groupes.setReintegrantsFilles3eme(FormUtils.getString(formulaire, "reintegrants_filles_3eme"));
        groupes.setHandicapsGarcons3eme(FormUtils.getString(formulaire, "handicaps_garcons_3eme"));
        groupes.setHandicapsFilles3eme(FormUtils.getString(formulaire, "handicaps_filles_3eme"));
        groupesSpecifiquesRepository.persist(groupes);
    }

    private void updateLocauxST1(FormSt formSt, Map<String, Object> formulaire) {
        Locaux locaux = locauxRepository.findByFormSt(formSt);
        if (locaux == null) {
            locaux = new Locaux();
            locaux.setFormSt(formSt);
        }
        locaux.setSalleActivitesDurBon(FormUtils.getString(formulaire, "salle_activites_dur_bon"));
        locaux.setSalleActivitesDurMauvais(FormUtils.getString(formulaire, "salle_activites_dur_mauvais"));
        locaux.setSalleActivitesSemidurBon(FormUtils.getString(formulaire, "salle_activites_semidur_bon"));
        locaux.setSalleActivitesSemidurMauvais(FormUtils.getString(formulaire, "salle_activites_semidur_mauvais"));
        locaux.setSalleActivitesTerreBon(FormUtils.getString(formulaire, "salle_activites_terre_bon"));
        locaux.setSalleActivitesTerreMauvais(FormUtils.getString(formulaire, "salle_activites_terre_mauvais"));
        locaux.setSalleActivitesPailleBon(FormUtils.getString(formulaire, "salle_activites_paille_bon"));
        locaux.setSalleActivitesPailleMauvais(FormUtils.getString(formulaire, "salle_activites_paille_mauvais"));
        locaux.setSalleActivitesDetruits(FormUtils.getString(formulaire, "salle_activites_detruits"));
        locaux.setSalleReposDurBon(FormUtils.getString(formulaire, "salle_repos_dur_bon"));
        locaux.setSalleReposDurMauvais(FormUtils.getString(formulaire, "salle_repos_dur_mauvais"));
        locaux.setSalleReposSemidurBon(FormUtils.getString(formulaire, "salle_repos_semidur_bon"));
        locaux.setSalleReposSemidurMauvais(FormUtils.getString(formulaire, "salle_repos_semidur_mauvais"));
        locaux.setSalleReposTerreBon(FormUtils.getString(formulaire, "salle_repos_terre_bon"));
        locaux.setSalleReposTerreMauvais(FormUtils.getString(formulaire, "salle_repos_terre_mauvais"));
        locaux.setSalleReposPailleBon(FormUtils.getString(formulaire, "salle_repos_paille_bon"));
        locaux.setSalleReposPailleMauvais(FormUtils.getString(formulaire, "salle_repos_paille_mauvais"));
        locaux.setSalleJeuxDurBon(FormUtils.getString(formulaire, "salle_jeux_dur_bon"));
        locaux.setSalleJeuxDurMauvais(FormUtils.getString(formulaire, "salle_jeux_dur_mauvais"));
        locaux.setSalleJeuxSemidurBon(FormUtils.getString(formulaire, "salle_jeux_semidur_bon"));
        locaux.setSalleJeuxSemidurMauvais(FormUtils.getString(formulaire, "salle_jeux_semidur_mauvais"));
        locaux.setSalleJeuxTerreBon(FormUtils.getString(formulaire, "salle_jeux_terre_bon"));
        locaux.setSalleJeuxTerreMauvais(FormUtils.getString(formulaire, "salle_jeux_terre_mauvais"));
        locaux.setSalleJeuxPailleBon(FormUtils.getString(formulaire, "salle_jeux_paille_bon"));
        locaux.setSalleJeuxPailleMauvais(FormUtils.getString(formulaire, "salle_jeux_paille_mauvais"));
        locaux.setSalleAttenteDurBon(FormUtils.getString(formulaire, "salle_attente_dur_bon"));
        locaux.setSalleAttenteDurMauvais(FormUtils.getString(formulaire, "salle_attente_dur_mauvais"));
        locaux.setSalleAttenteSemidurBon(FormUtils.getString(formulaire, "salle_attente_semidur_bon"));
        locaux.setSalleAttenteSemidurMauvais(FormUtils.getString(formulaire, "salle_attente_semidur_mauvais"));
        locaux.setSalleAttenteTerreBon(FormUtils.getString(formulaire, "salle_attente_terre_bon"));
        locaux.setSalleAttenteTerreMauvais(FormUtils.getString(formulaire, "salle_attente_terre_mauvais"));
        locaux.setSalleAttentePailleBon(FormUtils.getString(formulaire, "salle_attente_paille_bon"));
        locaux.setSalleAttentePailleMauvais(FormUtils.getString(formulaire, "salle_attente_paille_mauvais"));
        locaux.setBureauDurBon(FormUtils.getString(formulaire, "bureau_dur_bon"));
        locaux.setBureauDurMauvais(FormUtils.getString(formulaire, "bureau_dur_mauvais"));
        locaux.setBureauSemidurBon(FormUtils.getString(formulaire, "bureau_semidur_bon"));
        locaux.setBureauSemidurMauvais(FormUtils.getString(formulaire, "bureau_semidur_mauvais"));
        locaux.setBureauTerreBon(FormUtils.getString(formulaire, "bureau_terre_bon"));
        locaux.setBureauTerreMauvais(FormUtils.getString(formulaire, "bureau_terre_mauvais"));
        locaux.setBureauPailleBon(FormUtils.getString(formulaire, "bureau_paille_bon"));
        locaux.setBureauPailleMauvais(FormUtils.getString(formulaire, "bureau_paille_mauvais"));
        locaux.setMagasinDurBon(FormUtils.getString(formulaire, "magasin_dur_bon"));
        locaux.setMagasinDurMauvais(FormUtils.getString(formulaire, "magasin_dur_mauvais"));
        locaux.setMagasinSemidurBon(FormUtils.getString(formulaire, "magasin_semidur_bon"));
        locaux.setMagasinSemidurMauvais(FormUtils.getString(formulaire, "magasin_semidur_mauvais"));
        locaux.setMagasinTerreBon(FormUtils.getString(formulaire, "magasin_terre_bon"));
        locaux.setMagasinTerreMauvais(FormUtils.getString(formulaire, "magasin_terre_mauvais"));
        locaux.setMagasinPailleBon(FormUtils.getString(formulaire, "magasin_paille_bon"));
        locaux.setMagasinPailleMauvais(FormUtils.getString(formulaire, "magasin_paille_mauvais"));
        locauxRepository.persist(locaux);
    }

    private void updateManuelsEnfantsST1(FormSt formSt, Map<String, Object> formulaire) {
        ManuelsEnfants manuels = manuelsGuidesRepository.findByFormSt(formSt);
        if (manuels == null) {
            manuels = new ManuelsEnfants();
            manuels.setFormSt(formSt);
        }
        manuels.setManuelsFrancais1ere(FormUtils.getString(formulaire, "manuels_francais_1ere"));
        manuels.setManuelsComptage1ere(FormUtils.getString(formulaire, "manuels_comptage_1ere"));
        manuels.setManuelsEveil1ere(FormUtils.getString(formulaire, "manuels_eveil_1ere"));
        manuels.setManuelsEtudeDuMilieu1ere(FormUtils.getString(formulaire, "manuels_etude_du_milieu_1ere"));
        manuels.setManuelsThemesTransversaux1ere(FormUtils.getString(formulaire, "manuels_themes_transversaux_1ere"));
        manuels.setManuelsAutres1ere(FormUtils.getString(formulaire, "manuels_autres_1ere"));

        manuels.setManuelsFrancais2eme(FormUtils.getString(formulaire, "manuels_francais_2eme"));
        manuels.setManuelsComptage2eme(FormUtils.getString(formulaire, "manuels_comptage_2eme"));
        manuels.setManuelsEveil2eme(FormUtils.getString(formulaire, "manuels_eveil_2eme"));
        manuels.setManuelsEtudeDuMilieu2eme(FormUtils.getString(formulaire, "manuels_etude_du_milieu_2eme"));
        manuels.setManuelsThemesTransversaux2eme(FormUtils.getString(formulaire, "manuels_themes_transversaux_2eme"));
        manuels.setManuelsAutres2eme(FormUtils.getString(formulaire, "manuels_autres_2eme"));

        manuels.setManuelsFrancais3eme(FormUtils.getString(formulaire, "manuels_francais_3eme"));
        manuels.setManuelsComptage3eme(FormUtils.getString(formulaire, "manuels_comptage_3eme"));
        manuels.setManuelsEveil3eme(FormUtils.getString(formulaire, "manuels_eveil_3eme"));
        manuels.setManuelsEtudeDuMilieu3eme(FormUtils.getString(formulaire, "manuels_etude_du_milieu_3eme"));
        manuels.setManuelsThemesTransversaux3eme(FormUtils.getString(formulaire, "manuels_themes_transversaux_3eme"));
        manuels.setManuelsAutres3eme(FormUtils.getString(formulaire, "manuels_autres_3eme"));
        manuelsGuidesRepository.persist(manuels);
    }

    private void updatePersonnelAdministratifST1(FormSt formSt, Map<String, Object> formulaire) {
        PersonnelAdministratif adm = personnelAdministratifRepository.findByFormSt(formSt);
        if (adm  == null) {
            adm  = new PersonnelAdministratif();
            adm.setFormSt(formSt);
        }
        adm.setD4DirecteurH(FormUtils.getString(formulaire, "d4_directeur_h"));
        adm.setD4DirecteurF(FormUtils.getString(formulaire, "d4_directeur_f"));
        adm.setD4DirecteurAdjointH(FormUtils.getString(formulaire, "d4_directeur_adjoint_h"));
        adm.setD4DirecteurAdjointF(FormUtils.getString(formulaire, "d4_directeur_adjoint_f"));
        adm.setD4SurveillantH(FormUtils.getString(formulaire, "d4_surveillant_h"));
        adm.setD4SurveillantF(FormUtils.getString(formulaire, "d4_surveillant_f"));
        adm.setD4OuvrierH(FormUtils.getString(formulaire, "d4_ouvrier_h"));
        adm.setD4OuvrierF(FormUtils.getString(formulaire, "d4_ouvrier_f"));

        adm.setEmDirecteurH(FormUtils.getString(formulaire, "em_directeur_h"));
        adm.setEmDirecteurF(FormUtils.getString(formulaire, "em_directeur_f"));
        adm.setEmDirecteurAdjointH(FormUtils.getString(formulaire, "em_directeur_adjoint_h"));
        adm.setEmDirecteurAdjointF(FormUtils.getString(formulaire, "em_directeur_adjoint_f"));
        adm.setEmSurveillantH(FormUtils.getString(formulaire, "em_surveillant_h"));
        adm.setEmSurveillantF(FormUtils.getString(formulaire, "em_surveillant_f"));
        adm.setEmOuvrierH(FormUtils.getString(formulaire, "em_ouvrier_h"));
        adm.setEmOuvrierF(FormUtils.getString(formulaire, "em_ouvrier_f"));

        adm.setP6DirecteurH(FormUtils.getString(formulaire, "p6_directeur_h"));
        adm.setP6DirecteurF(FormUtils.getString(formulaire, "p6_directeur_f"));
        adm.setP6DirecteurAdjointH(FormUtils.getString(formulaire, "p6_directeur_adjoint_h"));
        adm.setP6DirecteurAdjointF(FormUtils.getString(formulaire, "p6_directeur_adjoint_f"));
        adm.setP6SurveillantH(FormUtils.getString(formulaire, "p6_surveillant_h"));
        adm.setP6SurveillantF(FormUtils.getString(formulaire, "p6_surveillant_f"));
        adm.setP6OuvrierH(FormUtils.getString(formulaire, "p6_ouvrier_h"));
        adm.setP6OuvrierF(FormUtils.getString(formulaire, "p6_ouvrier_f"));

        adm.setD6DirecteurH(FormUtils.getString(formulaire, "d6_directeur_h"));
        adm.setD6DirecteurF(FormUtils.getString(formulaire, "d6_directeur_f"));
        adm.setD6DirecteurAdjointH(FormUtils.getString(formulaire, "d6_directeur_adjoint_h"));
        adm.setD6DirecteurAdjointF(FormUtils.getString(formulaire, "d6_directeur_adjoint_f"));
        adm.setD6SurveillantH(FormUtils.getString(formulaire, "d6_surveillant_h"));
        adm.setD6SurveillantF(FormUtils.getString(formulaire, "d6_surveillant_f"));
        adm.setD6OuvrierH(FormUtils.getString(formulaire, "d6_ouvrier_h"));
        adm.setD6OuvrierF(FormUtils.getString(formulaire, "d6_ouvrier_f"));

        adm.setAutresDirecteurH(FormUtils.getString(formulaire, "autres_directeur_h"));
        adm.setAutresDirecteurF(FormUtils.getString(formulaire, "autres_directeur_f"));
        adm.setAutresDirecteurAdjointH(FormUtils.getString(formulaire, "autres_directeur_adjoint_h"));
        adm.setAutresDirecteurAdjointF(FormUtils.getString(formulaire, "autres_directeur_adjoint_f"));
        adm.setAutresSurveillantH(FormUtils.getString(formulaire, "autres_surveillant_h"));
        adm.setAutresSurveillantF(FormUtils.getString(formulaire, "autres_surveillant_f"));
        adm.setAutresOuvrierH(FormUtils.getString(formulaire, "autres_ouvrier_h"));
        adm.setAutresOuvrierF(FormUtils.getString(formulaire, "autres_ouvrier_f"));
        personnelAdministratifRepository.persist(adm);
    }

    private void updateGuidesEducateursST1(FormSt formSt, Map<String, Object> formulaire) {
        GuidesEducateurs guides = guidesEducateurRepository.findByFormSt(formSt);
        if (guides == null) {
            guides = new GuidesEducateurs();
            guides.setFormSt(formSt);
        }
        guides.setGuidesFrancais1ere(FormUtils.getString(formulaire, "guides_francais_1ere"));
        guides.setGuidesComptage1ere(FormUtils.getString(formulaire, "guides_comptage_1ere"));
        guides.setGuidesEveil1ere(FormUtils.getString(formulaire, "guides_eveil_1ere"));
        guides.setGuidesEtudeDuMilieu1ere(FormUtils.getString(formulaire, "guides_etude_du_milieu_1ere"));
        guides.setGuidesThemesTransversaux1ere(FormUtils.getString(formulaire, "guides_themes_transversaux_1ere"));
        guides.setGuidesAutres1ere(FormUtils.getString(formulaire, "guides_autres_1ere"));

        guides.setGuidesFrancais2eme(FormUtils.getString(formulaire, "guides_francais_2eme"));
        guides.setGuidesComptage2eme(FormUtils.getString(formulaire, "guides_comptage_2eme"));
        guides.setGuidesEveil2eme(FormUtils.getString(formulaire, "guides_eveil_2eme"));
        guides.setGuidesEtudeDuMilieu2eme(FormUtils.getString(formulaire, "guides_etude_du_milieu_2eme"));
        guides.setGuidesThemesTransversaux2eme(FormUtils.getString(formulaire, "guides_themes_transversaux_2eme"));
        guides.setGuidesAutres2eme(FormUtils.getString(formulaire, "guides_autres_2eme"));

        guides.setGuidesFrancais3eme(FormUtils.getString(formulaire, "guides_francais_3eme"));
        guides.setGuidesComptage3eme(FormUtils.getString(formulaire, "guides_comptage_3eme"));
        guides.setGuidesEveil3eme(FormUtils.getString(formulaire, "guides_eveil_3eme"));
        guides.setGuidesEtudeDuMilieu3eme(FormUtils.getString(formulaire, "guides_etude_du_milieu_3eme"));
        guides.setGuidesThemesTransversaux3eme(FormUtils.getString(formulaire, "guides_themes_transversaux_3eme"));
        guides.setGuidesAutres3eme(FormUtils.getString(formulaire, "guides_autres_3eme"));
        guidesEducateurRepository.persist(guides);
    }

}
