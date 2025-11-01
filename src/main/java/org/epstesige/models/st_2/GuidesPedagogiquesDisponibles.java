package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_guides_pedagogiques_disponibles")
public class GuidesPedagogiquesDisponibles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "guide_francais_pre_primaire")
    private String guideFrancaisPrePrimaire;

    @Column(name = "guide_francais_1ere")
    private String guideFrancais1ere;

    @Column(name = "guide_francais_2eme")
    private String guideFrancais2eme;

    @Column(name = "guide_francais_3eme")
    private String guideFrancais3eme;

    @Column(name = "guide_francais_4eme")
    private String guideFrancais4eme;

    @Column(name = "guide_francais_5eme")
    private String guideFrancais5eme;

    @Column(name = "guide_francais_6eme")
    private String guideFrancais6eme;

    @Column(name = "guide_mathematique_pre_primaire")
    private String guideMathematiquePrePrimaire;

    @Column(name = "guide_mathematique_1ere")
    private String guideMathematique1ere;

    @Column(name = "guide_mathematique_2eme")
    private String guideMathematique2eme;

    @Column(name = "guide_mathematique_3eme")
    private String guideMathematique3eme;

    @Column(name = "guide_mathematique_4eme")
    private String guideMathematique4eme;

    @Column(name = "guide_mathematique_5eme")
    private String guideMathematique5eme;

    @Column(name = "guide_mathematique_6eme")
    private String guideMathematique6eme;

    @Column(name = "guide_eveil_pre_primaire")
    private String guideEveilPrePrimaire;

    @Column(name = "guide_eveil_1ere")
    private String guideEveil1ere;

    @Column(name = "guide_eveil_2eme")
    private String guideEveil2eme;

    @Column(name = "guide_eveil_3eme")
    private String guideEveil3eme;

    @Column(name = "guide_eveil_4eme")
    private String guideEveil4eme;

    @Column(name = "guide_eveil_5eme")
    private String guideEveil5eme;

    @Column(name = "guide_eveil_6eme")
    private String guideEveil6eme;

    @Column(name = "guide_education_civique_morale_pre_primaire")
    private String guideEducationCiviqueMoralePrePrimaire;

    @Column(name = "guide_education_civique_morale_1ere")
    private String guideEducationCiviqueMorale1ere;

    @Column(name = "guide_education_civique_morale_2eme")
    private String guideEducationCiviqueMorale2eme;

    @Column(name = "guide_education_civique_morale_3eme")
    private String guideEducationCiviqueMorale3eme;

    @Column(name = "guide_education_civique_morale_4eme")
    private String guideEducationCiviqueMorale4eme;

    @Column(name = "guide_education_civique_morale_5eme")
    private String guideEducationCiviqueMorale5eme;

    @Column(name = "guide_education_civique_morale_6eme")
    private String guideEducationCiviqueMorale6eme;

    @Column(name = "guide_themes_tranversaux_pre_primaire")
    private String guideThemesTranversauxPrePrimaire;

    @Column(name = "guide_themes_tranversaux_1ere")
    private String guideThemesTranversaux1ere;

    @Column(name = "guide_themes_tranversaux_2eme")
    private String guideThemesTranversaux2eme;

    @Column(name = "guide_themes_tranversaux_3eme")
    private String guideThemesTranversaux3eme;

    @Column(name = "guide_themes_tranversaux_4eme")
    private String guideThemesTranversaux4eme;

    @Column(name = "guide_themes_tranversaux_5eme")
    private String guideThemesTranversaux5eme;

    @Column(name = "guide_themes_tranversaux_6eme")
    private String guideThemesTranversaux6eme;

    @Column(name = "guide_education_pour_la_paix_pre_primaire")
    private String guideEducationPourLaPaixPrePrimaire;

    @Column(name = "guide_education_pour_la_paix_1ere")
    private String guideEducationPourLaPaix1ere;

    @Column(name = "guide_education_pour_la_paix_2eme")
    private String guideEducationPourLaPaix2eme;

    @Column(name = "guide_education_pour_la_paix_3eme")
    private String guideEducationPourLaPaix3eme;

    @Column(name = "guide_education_pour_la_paix_4eme")
    private String guideEducationPourLaPaix4eme;

    @Column(name = "guide_education_pour_la_paix_5eme")
    private String guideEducationPourLaPaix5eme;

    @Column(name = "guide_education_pour_la_paix_6eme")
    private String guideEducationPourLaPaix6eme;

    @Column(name = "guide_autres_manuel_pre_primaire")
    private String guideAutresManuelPrePrimaire;

    @Column(name = "guide_autres_manuel_1ere")
    private String guideAutresManuel1ere;

    @Column(name = "guide_autres_manuel_2eme")
    private String guideAutresManuel2eme;

    @Column(name = "guide_autres_manuel_3eme")
    private String guideAutresManuel3eme;

    @Column(name = "guide_autres_manuel_4eme")
    private String guideAutresManuel4eme;

    @Column(name = "guide_autres_manuel_5eme")
    private String guideAutresManuel5eme;

    @Column(name = "guide_autres_manuel_6eme")
    private String guideAutresManuel6eme;

    // Getters et Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
