package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_etat_des_locaux")
public class EtatDesLocaux {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "locaux_salle_de_cours_dur_bon")
    private String locauxSalleDeCoursDurBon;

    @Column(name = "locaux_salle_de_cours_dur_mauvais")
    private String locauxSalleDeCoursDurMauvais;

    @Column(name = "locaux_salle_de_cours_semidur_bon")
    private String locauxSalleDeCoursSemidurBon;

    @Column(name = "locaux_salle_de_cours_semidur_mauvais")
    private String locauxSalleDeCoursSemidurMauvais;

    @Column(name = "locaux_salle_de_cours_terre_bon")
    private String locauxSalleDeCoursTerreBon;

    @Column(name = "locaux_salle_de_cours_terre_mauvais")
    private String locauxSalleDeCoursTerreMauvais;

    @Column(name = "locaux_salle_de_cours_paille_feuillage_bon")
    private String locauxSalleDeCoursPailleFeuillageBon;

    @Column(name = "locaux_salle_de_cours_paille_feuillage_mauvais")
    private String locauxSalleDeCoursPailleFeuillageMauvais;

    @Column(name = "locaux_salle_specialisee_dur_bon")
    private String locauxSalleSpecialiseeDurBon;

    @Column(name = "locaux_salle_specialisee_dur_mauvais")
    private String locauxSalleSpecialiseeDurMauvais;

    @Column(name = "locaux_salle_specialisee_semidur_bon")
    private String locauxSalleSpecialiseeSemidurBon;

    @Column(name = "locaux_salle_specialisee_semidur_mauvais")
    private String locauxSalleSpecialiseeSemidurMauvais;

    @Column(name = "locaux_salle_specialisee_terre_bon")
    private String locauxSalleSpecialiseeTerreBon;

    @Column(name = "locaux_salle_specialisee_terre_mauvais")
    private String locauxSalleSpecialiseeTerreMauvais;

    @Column(name = "locaux_salle_specialisee_paille_feuillage_bon")
    private String locauxSalleSpecialiseePailleFeuillageBon;

    @Column(name = "locaux_salle_specialisee_paille_feuillage_mauvais")
    private String locauxSalleSpecialiseePailleFeuillageMauvais;

    @Column(name = "locaux_salle_bureau_administratif_dur_bon")
    private String locauxSalleBureauAdministratifDurBon;

    @Column(name = "locaux_salle_bureau_administratif_dur_mauvais")
    private String locauxSalleBureauAdministratifDurMauvais;

    @Column(name = "locaux_salle_bureau_administratif_semidur_bon")
    private String locauxSalleBureauAdministratifSemidurBon;

    @Column(name = "locaux_salle_bureau_administratif_semidur_mauvais")
    private String locauxSalleBureauAdministratifSemidurMauvais;

    @Column(name = "locaux_salle_bureau_administratif_terre_bon")
    private String locauxSalleBureauAdministratifTerreBon;

    @Column(name = "locaux_salle_bureau_administratif_terre_mauvais")
    private String locauxSalleBureauAdministratifTerreMauvais;

    @Column(name = "locaux_salle_bureau_administratif_paille_feuillage_bon")
    private String locauxSalleBureauAdministratifPailleFeuillageBon;

    @Column(name = "locaux_salle_bureau_administratif_paille_feuillage_mauvais")
    private String locauxSalleBureauAdministratifPailleFeuillageMauvais;

    @Column(name = "locaux_magasin_dur_bon")
    private String locauxMagasinDurBon;

    @Column(name = "locaux_magasin_dur_mauvais")
    private String locauxMagasinDurMauvais;

    @Column(name = "locaux_magasin_semidur_bon")
    private String locauxMagasinSemidurBon;

    @Column(name = "locaux_magasin_semidur_mauvais")
    private String locauxMagasinSemidurMauvais;

    @Column(name = "locaux_magasin_terre_bon")
    private String locauxMagasinTerreBon;

    @Column(name = "locaux_magasin_terre_mauvais")
    private String locauxMagasinTerreMauvais;

    @Column(name = "locaux_magasin_paille_feuillage_bon")
    private String locauxMagasinPailleFeuillageBon;

    @Column(name = "locaux_magasin_paille_feuillage_mauvais")
    private String locauxMagasinPailleFeuillageMauvais;

    @Column(name = "locaux_latrine_dur_bon")
    private String locauxLatrineDurBon;

    @Column(name = "locaux_latrine_dur_mauvais")
    private String locauxLatrineDurMauvais;

    @Column(name = "locaux_latrine_semidur_bon")
    private String locauxLatrineSemidurBon;

    @Column(name = "locaux_latrine_semidur_mauvais")
    private String locauxLatrineSemidurMauvais;

    @Column(name = "locaux_latrine_terre_bon")
    private String locauxLatrineTerreBon;

    @Column(name = "locaux_latrine_terre_mauvais")
    private String locauxLatrineTerreMauvais;

    @Column(name = "locaux_latrine_paille_feuillage_bon")
    private String locauxLatrinePailleFeuillageBon;

    @Column(name = "locaux_latrine_paille_feuillage_mauvais")
    private String locauxLatrinePailleFeuillageMauvais;

    // Getters et Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
