package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_manuels_disponibles")
public class ManuelsDisponibles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "manuels_francais_pre_primaire")
    private String manuelsFrancaisPrePrimaire;

    @Column(name = "manuels_francais_1ere")
    private String manuelsFrancais1ere;

    @Column(name = "manuels_francais_2eme")
    private String manuelsFrancais2eme;

    @Column(name = "manuels_francais_3eme")
    private String manuelsFrancais3eme;

    @Column(name = "manuels_francais_4eme")
    private String manuelsFrancais4eme;

    @Column(name = "manuels_francais_5eme")
    private String manuelsFrancais5eme;

    @Column(name = "manuels_francais_6eme")
    private String manuelsFrancais6eme;

    @Column(name = "manuels_mathematique_pre_primaire")
    private String manuelsMathematiquePrePrimaire;

    @Column(name = "manuels_mathematique_1ere")
    private String manuelsMathematique1ere;

    @Column(name = "manuels_mathematique_2eme")
    private String manuelsMathematique2eme;

    @Column(name = "manuels_mathematique_3eme")
    private String manuelsMathematique3eme;

    @Column(name = "manuels_mathematique_4eme")
    private String manuelsMathematique4eme;

    @Column(name = "manuels_mathematique_5eme")
    private String manuelsMathematique5eme;

    @Column(name = "manuels_mathematique_6eme")
    private String manuelsMathematique6eme;

    @Column(name = "manuels_eveil_pre_primaire")
    private String manuelsEveilPrePrimaire;

    @Column(name = "manuels_eveil_1ere")
    private String manuelsEveil1ere;

    @Column(name = "manuels_eveil_2eme")
    private String manuelsEveil2eme;

    @Column(name = "manuels_eveil_3eme")
    private String manuelsEveil3eme;

    @Column(name = "manuels_eveil_4eme")
    private String manuelsEveil4eme;

    @Column(name = "manuels_eveil_5eme")
    private String manuelsEveil5eme;

    @Column(name = "manuels_eveil_6eme")
    private String manuelsEveil6eme;

    @Column(name = "manuels_education_civique_morale_pre_primaire")
    private String manuelsEducationCiviqueMoralePrePrimaire;

    @Column(name = "manuels_education_civique_morale_1ere")
    private String manuelsEducationCiviqueMorale1ere;

    @Column(name = "manuels_education_civique_morale_2eme")
    private String manuelsEducationCiviqueMorale2eme;

    @Column(name = "manuels_education_civique_morale_3eme")
    private String manuelsEducationCiviqueMorale3eme;

    @Column(name = "manuels_education_civique_morale_4eme")
    private String manuelsEducationCiviqueMorale4eme;

    @Column(name = "manuels_education_civique_morale_5eme")
    private String manuelsEducationCiviqueMorale5eme;

    @Column(name = "manuels_education_civique_morale_6eme")
    private String manuelsEducationCiviqueMorale6eme;

    @Column(name = "manuels_themes_tranversaux_pre_primaire")
    private String manuelsThemesTranversauxPrePrimaire;

    @Column(name = "manuels_themes_tranversaux_1ere")
    private String manuelsThemesTranversaux1ere;

    @Column(name = "manuels_themes_tranversaux_2eme")
    private String manuelsThemesTranversaux2eme;

    @Column(name = "manuels_themes_tranversaux_3eme")
    private String manuelsThemesTranversaux3eme;

    @Column(name = "manuels_themes_tranversaux_4eme")
    private String manuelsThemesTranversaux4eme;

    @Column(name = "manuels_themes_tranversaux_5eme")
    private String manuelsThemesTranversaux5eme;

    @Column(name = "manuels_themes_tranversaux_6eme")
    private String manuelsThemesTranversaux6eme;

    @Column(name = "manuels_education_pour_la_paix_pre_primaire")
    private String manuelsEducationPourLaPaixPrePrimaire;

    @Column(name = "manuels_education_pour_la_paix_1ere")
    private String manuelsEducationPourLaPaix1ere;

    @Column(name = "manuels_education_pour_la_paix_2eme")
    private String manuelsEducationPourLaPaix2eme;

    @Column(name = "manuels_education_pour_la_paix_3eme")
    private String manuelsEducationPourLaPaix3eme;

    @Column(name = "manuels_education_pour_la_paix_4eme")
    private String manuelsEducationPourLaPaix4eme;

    @Column(name = "manuels_education_pour_la_paix_5eme")
    private String manuelsEducationPourLaPaix5eme;

    @Column(name = "manuels_education_pour_la_paix_6eme")
    private String manuelsEducationPourLaPaix6eme;

    @Column(name = "manuels_autres_manuel_pre_primaire")
    private String manuelsAutresManuelPrePrimaire;

    @Column(name = "manuels_autres_manuel_1ere")
    private String manuelsAutresManuel1ere;

    @Column(name = "manuels_autres_manuel_2eme")
    private String manuelsAutresManuel2eme;

    @Column(name = "manuels_autres_manuel_3eme")
    private String manuelsAutresManuel3eme;

    @Column(name = "manuels_autres_manuel_4eme")
    private String manuelsAutresManuel4eme;

    @Column(name = "manuels_autres_manuel_5eme")
    private String manuelsAutresManuel5eme;

    @Column(name = "manuels_autres_manuel_6eme")
    private String manuelsAutresManuel6eme;

    // Getters et Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
