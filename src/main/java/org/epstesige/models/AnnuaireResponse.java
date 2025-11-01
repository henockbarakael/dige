package org.epstesige.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "annuaire")
public class AnnuaireResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Annee annee;
    public Province province;
    public Proved proved;
    public SousProved sousProved;
    public Annuaire annuaire;
    public TauxCouvertureResume taux_couverture_resume;

    public static class Annee {
        public int idannee;
        public String lib_annee;
    }

    public static class Province {
        public int provinceID;
        public String lib_province;
    }

    public static class Proved {
        public int provedId;
        public String lib_proved;
    }

    public static class SousProved {
        public int sousProved;
        public String lib_sousProved;
    }

    public static class Annuaire {
        public CouvertureRecensement couverture_du_recensement;
        public EnseignementMaternel enseignement_maternel;
        public EnseignementPrimaire enseignement_primaire;
        public EnseignementSecondaire enseignement_secondaire;
    }

    public static class CouvertureRecensement {
        public Tableau1[] tableau1_taux_couverture_niveau_enseignement_selon_province;
        public Tableau2 tableau2_coefficient_redressement_province_niveau_enseignement;
        public Tableau3 tableau3_tableau_synoptique_statistiques_scolaires_recoltees;
    }

    public static class Tableau1 {
        public String sousProved;
        public Niveau[] niveaux;
    }

    public static class Tableau2 {
        public SousProvedCoefficient sousProved;
    }

    public static class Tableau3 {
        public Ecoles ecoles;
        public Classes classes;
        public Eleves eleves;
        public Enseignants enseignants;
    }

    public static class SousProvedCoefficient {
        public String nom;
        public Coefficients coefficients;
    }

    public static class TauxCouvertureResume {
        public double taux_couverture_globale_republic;
        public double taux_couverture_globale_province;
        public double taux_couverture_globale_proved;
        public double taux_couverture_globale_sousProved;
    }

    public static class Niveau {
        public String niveau;
        public int ecole_existante;
        public int ecole_ayant_repondu;
        public int taux_de_reponse;
    }



    public static class Coefficients {
        public double pre_primaire;
        public double primaire;
        public double secondaire;
    }



    public static class Ecoles {
        public NiveauDetail maternelle;
        public NiveauDetail primaire;
        public NiveauDetail secondaire;
    }

    public static class Classes {
        public NiveauDetail maternelle;
        public NiveauDetail primaire;
        public NiveauDetail secondaire;
    }

    public static class Eleves {
        public NiveauDetail maternelle;
        public NiveauDetail primaire;
        public NiveauDetail secondaire;
    }

    public static class Enseignants {
        public NiveauDetail maternelle;
        public NiveauDetail primaire;
        public NiveauDetail secondaire;
    }

    public static class NiveauDetail {
        public int ENC;
        public int ECC;
        public int ECP;
        public int ECK;
        public int ECI;
        public int ECS;
        public int ECF;
        public int Autres;
        public int EPR;
        public int Total;
    }

    public static class EnseignementMaternel {
        public Tableau4 tableau4_repartition_ecoles_par_province_et_regime_de_gestion;
        public Tableau5 tableau5_repartition_classes_par_province_et_regime_de_gestion;
        public Tableau6 tableau6_repartition_enfants_inscrits_par_province_et_regime_de_gestion;
        public Tableau7 tableau7_participation_filles_par_province_et_regime_de_gestion;
        public Tableau8 tableau8_participation_educateurs_par_province_et_regime_de_gestion;
        public Tableau9 tableau9_repartition_educateurs_par_province_et_qualification;
        public ProportionSallesActivite proportion_salles_activites;
    }

    public static class EnseignementPrimaire {
        public Tableau30 tableau30_repartition_ecoles_par_province_et_regime_de_gestion;
        public Tableau31 tableau31_repartition_classes_par_province_et_regime_de_gestion;
        public Tableau32 tableau32_repartition_eleves_inscrits_par_province_et_regime_de_gestion;
        public Tableau33 tableau33_participation_filles_inscrites_par_province_et_regime_de_gestion;
        public Tableau34 tableau34_repartition_eleves_par_province_et_type_enseignement;
        public Tableau35 tableau35_repartition_personnel_enseignant_par_province_et_regime_de_gestion;
        public Tableau36 tableau36_participation_femmes_enseignantes_par_province_et_regime_de_gestion;
        public Tableau37 tableau37_repartition_personnel_enseignant_par_province_et_qualification;
        public ProportionSallesActivite proportion_salles_activites;
    }

    public static class EnseignementSecondaire {
        public ProportionSallesActivite proportion_salles_activites;
    }

    public static class EducateurQualification {
        public int Effectif_Moins_D4;
        public int Pourcentage_Moins_D4;
        public int Effectif_EM;
        public int Pourcentage_EM;
        public int Effectif_D4;
        public int Pourcentage_D4;
        public int Effectif_P6;
        public int Pourcentage_P6;
        public int Effectif_D6;
        public int Pourcentage_D6;
        public int Autres;
        public int G3_A1;
        public int Total;
        public int Pourcentage;
    }

    public static class ProportionSallesActivite {
        public SalleActiviteStat bon_etat;
        public SalleActiviteStat en_dur;
        public SalleActiviteStat en_paille;
        public SalleActiviteStat en_semi_dur;
        public SalleActiviteStat en_terre_battue;
    }

    public static class SalleActiviteStat {
        public int nombre_salles;
        public int nombre_salles_type;
        public float pourcentage;
    }

    // Classes pour les tableaux vides
    public static class Tableau4 {
        public String sousProved;
        public Ecole ecole;
    }

    public static class Tableau5 {
        public String sousProved;
        public Ecole ecole;
    }

    public static class Tableau6 {
        public String sousProved;
        public Ecole ecole;
    }

    public static class Tableau7 {
        public String sousProved;
        public EcoleAvecFilles ecole;
    }

    public static class Tableau8 {
        public String sousProved;
        public Ecole ecole;
    }

    public static class Tableau9 {
        public String sousProved;
        public EcoleAvecTotaux ecole;
    }

    public static class Tableau10 {
        public String sousProved;
        public EducateurQualification educateur_par_qualification;
    }

    public static class Tableau30 {
        public String sousProved;
        public Ecole ecole;
    }

    public static class Tableau31 {
        public String sousProved;
        public ClassesRegime classes;
    }

    public static class Tableau32 {
        public String sousProved;
        public EleveInscrit eleve_inscrit;
    }

    public static class Tableau33 {
        public String sousProved;
        public FillesInscrites filles_inscrites;
    }

    public static class Tableau34 {
        public String sousProved;
        public ElevesInscrit eleves_inscrit;
    }

    public static class Tableau35 {
        public String sousProved;
        public PersonnelEnseignant personnel_enseignant;
    }

    public static class Tableau36 {
        public String sousProved;
        public PersonnelEnseignantFemmes personnel_enseignant;
    }

    public static class Tableau37 {
        public String sousProved;
        public QualificationEnseignant qualification_enseignant;
    }

    // Classes pour les structures de données
    public static class Ecole {
        public int ENC;
        public int ECC;
        public int ECP;
        public int ECK;
        public int ECI;
        public int ECS;
        public int ECF;
        public int Autre;
        public int Total;
        public int Secteur_Prive;
        public int Total_2;
        public int Pourcentage;
    }

    public static class EcoleAvecFilles extends Ecole {
        public int Total_Femmes;
    }

    public static class EcoleAvecTotaux extends Ecole {
        public int Total_F;
        public int Total_G_plus_F;
    }

    public static class ClassesRegime {
        public int ENC;
        public int ECC;
        public int ECP;
        public int ECK;
        public int ECI;
        public int ECS;
        public int ECF;
        public int Autre;
        public int Secteur_Public;
        public int Secteur_Prive;
        public int Total;
        public int Pourcentage;
    }

    public static class EleveInscrit {
        public int ENC;
        public int ECC;
        public int ECP;
        public int ECK;
        public int ECI;
        public int ECS;
        public int ECF;
        public int Autre;
        public int Secteur_Public;
        public int Secteur_Prive;
        public int Total;
        public int Pourcentage;
    }

    public static class FillesInscrites extends EleveInscrit {
        public int Total_Femmes;
        public int Total_Femmes_pourcentage;
    }

    public static class ElevesInscrit {
        public int Effectif_General;
        public int Pourcentage_General;
        public int Effectif_Normal;
        public int Pourcentage_Normal;
        public int Effectif_Technique;
        public int Pourcentage_Technique;
        public int Effectif_Professionel;
        public int Pourcentage_Professionnel;
        public int Effectif_Art_et_metier;
        public int Pourcentage_Art_et_metier;
        public int Effectif_Secteur_Prive;
        public int Pourcentage_Secteur_Prive;
        public int Effectif_Total;
        public int Pourcentage_Total;
        public int Effectif_pourcentage;
        public int Pourcentage_pourcentage;
    }

    public static class PersonnelEnseignant {
        public int ENC;
        public int ECC;
        public int ECP;
        public int ECK;
        public int ECI;
        public int ECS;
        public int ECF;
        public int Autre;
        public int Secteur_Public;
        public int Secteur_Prive;
        public int Total;
        public int Pourcentage;
    }

    public static class PersonnelEnseignantFemmes extends PersonnelEnseignant {
        public int Total_Femmes;
    }

    public static class QualificationEnseignant {
        public int Effectif_Moins_D6_P6;
        public int Pourcentage_Effectif_Moins_D6_P6;
        public int Effectif_P6;
        public int Pourcentage_P6;
        public int Effectif_A1;
        public int Pourcentage_A1;
        public int Effectif_G3;
        public int Pourcentage_G3;
        public int Effectif_L2;
        public int Pourcentage_L2;
        public int Effectif_L2A;
        public int Pourcentage_L2A;
        public int Effectif_LA;
        public int Pourcentage_LA;
        public int Effectif_IR;
        public int Pourcentage_DR;
        public int Autres;
        public int Total;
        public int Pourcentage;
    }

}