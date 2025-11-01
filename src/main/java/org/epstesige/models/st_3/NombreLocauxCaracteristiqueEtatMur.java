package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_nombre_locaux_caracteristique_etat_mur")
public class NombreLocauxCaracteristiqueEtatMur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // Salles de Cours
    @Column(name = "st_3_NombreLocaux_salleCoursEndur_Bon_Etat")
    private Integer st3NombreLocauxSalleCoursEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_salleCoursSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxSalleCoursSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_salleCoursTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxSalleCoursTerreBattuBonEtat;

    @Column(name = "st3_SC_PF_ME")
    private Integer st3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat;

    @Column(name = "st3_SC_PF_BE")
    private Integer st3NombreLocauxSalleCoursPailleFeuillageBonEtat;



    @Column(name = "st_3_NombreLocaux_salleCoursEndur_Mauvais_Etat")
    private Integer st3NombreLocauxSalleCoursEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_salleCoursSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxSalleCoursSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_salleCoursTerre_Mauvais_Etat")
    private Integer st3NombreLocauxSalleCoursTerreMauvaisEtat;



    @Column(name = "st_3_NombreLocaux_salleCours_dontDetruite_occupees")
    private Integer st3NombreLocauxSalleCoursDontDetruiteOccupees;

    // Locaux Spécialisés
    @Column(name = "st_3_NombreLocaux_specialiseeEndur_Bon_Etat")
    private Integer st3NombreLocauxSpecialiseeEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_specialiseeSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxSpecialiseeSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_specialiseeTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxSpecialiseeTerreBattuBonEtat;

    @Column(name = "st_3_NombreLocaux_specialiseePaille_Feuillage_Bon_Etat")
    private Integer st3NombreLocauxSpecialiseePailleFeuillageBonEtat;

    @Column(name = "st_3_NombreLocaux_specialiseeEndur_Mauvais_Etat")
    private Integer st3NombreLocauxSpecialiseeEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_specialiseeSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxSpecialiseeSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_specialiseeTerre_Mauvais_Etat")
    private Integer st3NombreLocauxSpecialiseeTerreMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_specialiseePaille_Feuillage_Mauvais_Etat")
    private Integer st3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_specialisee_dontDetruite_occupees")
    private Integer st3NombreLocauxSpecialiseeDontDetruiteOccupees;

    // Bureaux Administratifs
    @Column(name = "st_3_NombreLocaux_BureauAdministratifEndur_Bon_Etat")
    private Integer st3NombreLocauxBureauAdministratifEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_BureauAdministratifSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxBureauAdministratifSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_BureauAdministratifTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxBureauAdministratifTerreBattuBonEtat;

    @Column(name = "st3_BurAdm_PF_ME")
private Integer st3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat;

@Column(name = "st3_BurAdm_PF_BE")
private Integer st3NombreLocauxBureauAdministratifPailleFeuillageBonEtat;




    @Column(name = "st_3_NombreLocaux_BureauAdministratifEndur_Mauvais_Etat")
    private Integer st3NombreLocauxBureauAdministratifEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_BureauAdministratifSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxBureauAdministratifSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_BureauAdministratifTerre_Mauvais_Etat")
    private Integer st3NombreLocauxBureauAdministratifTerreMauvaisEtat;



    @Column(name = "st_3_NombreLocaux_BureauAdministratif_dontDetruite_occupees")
    private Integer st3NombreLocauxBureauAdministratifDontDetruiteOccupees;

    // Magasins
    @Column(name = "st_3_NombreLocaux_MagasinEndur_Bon_Etat")
    private Integer st3NombreLocauxMagasinEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_MagasinSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxMagasinSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_MagasinTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxMagasinTerreBattuBonEtat;

    @Column(name = "st_3_NombreLocaux_MagasinPaille_Feuillage_Bon_Etat")
    private Integer st3NombreLocauxMagasinPailleFeuillageBonEtat;

    @Column(name = "st_3_NombreLocaux_MagasinEndur_Mauvais_Etat")
    private Integer st3NombreLocauxMagasinEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_MagasinSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxMagasinSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_MagasinTerre_Mauvais_Etat")
    private Integer st3NombreLocauxMagasinTerreMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_MagasinPaille_Feuillage_Mauvais_Etat")
    private Integer st3NombreLocauxMagasinPailleFeuillageMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_Magasin_dontDetruite_occupees")
    private Integer st3NombreLocauxMagasinDontDetruiteOccupees;

    // Latrines/WC
    @Column(name = "st_3_NombreLocaux_LatrineWCEndur_Bon_Etat")
    private Integer st3NombreLocauxLatrineWCEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxLatrineWCSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxLatrineWCTerreBattuBonEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCPaille_Feuillage_Bon_Etat")
    private Integer st3NombreLocauxLatrineWCPailleFeuillageBonEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCEndur_Mauvais_Etat")
    private Integer st3NombreLocauxLatrineWCEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxLatrineWCSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCTerre_Mauvais_Etat")
    private Integer st3NombreLocauxLatrineWCTerreMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWCPaille_Feuillage_Mauvais_Etat")
    private Integer st3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LatrineWC_dontDetruite_occupees")
    private Integer st3NombreLocauxLatrineWCDontDetruiteOccupees;

    // Laboratoires
    @Column(name = "st_3_NombreLocaux_LaboratoireEndur_Bon_Etat")
    private Integer st3NombreLocauxLaboratoireEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoireSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxLaboratoireSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoireTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxLaboratoireTerreBattuBonEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoirePaille_Feuillage_Bon_Etat")
    private Integer st3NombreLocauxLaboratoirePailleFeuillageBonEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoireEndur_Mauvais_Etat")
    private Integer st3NombreLocauxLaboratoireEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoireSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxLaboratoireSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoireTerre_Mauvais_Etat")
    private Integer st3NombreLocauxLaboratoireTerreMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_LaboratoirePaille_Feuillage_Mauvais_Etat")
    private Integer st3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_Laboratoire_dontDetruite_occupees")
    private Integer st3NombreLocauxLaboratoireDontDetruiteOccupees;

    // Autres Locaux
    @Column(name = "st_3_NombreLocaux_AutresEndur_Bon_Etat")
    private Integer st3NombreLocauxAutresEndurBonEtat;

    @Column(name = "st_3_NombreLocaux_AutresSemi_dur_Bon_Etat")
    private Integer st3NombreLocauxAutresSemiDurBonEtat;

    @Column(name = "st_3_NombreLocaux_AutresTerre_Battu_Bon_Etat")
    private Integer st3NombreLocauxAutresTerreBattuBonEtat;

    @Column(name = "st_3_NombreLocaux_AutresPaille_Feuillage_Bon_Etat")
    private Integer st3NombreLocauxAutresPailleFeuillageBonEtat;

    @Column(name = "st_3_NombreLocaux_AutresEndur_Mauvais_Etat")
    private Integer st3NombreLocauxAutresEndurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_AutresSemi_dur_Mauvais_Etat")
    private Integer st3NombreLocauxAutresSemiDurMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_AutresTerre_Mauvais_Etat")
    private Integer st3NombreLocauxAutresTerreMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_AutresPaille_Feuillage_Mauvais_Etat")
    private Integer st3NombreLocauxAutresPailleFeuillageMauvaisEtat;

    @Column(name = "st_3_NombreLocaux_Autres_dontDetruite_occupees")
    private Integer st3NombreLocauxAutresDontDetruiteOccupees;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
