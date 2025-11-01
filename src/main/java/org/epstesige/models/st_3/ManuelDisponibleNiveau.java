package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Etablissement;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_manuel_disponible_niveau")
public class ManuelDisponibleNiveau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st_3_manuel_francais_7eme_annee")
    private Integer st3ManuelFrancais7emeAnnee;

    @Column(name = "st_3_manuel_Mathematique_7eme_annee")
    private Integer st3ManuelMathematique7emeAnnee;

    @Column(name = "st_3_manuel_Sciences_7eme_annee")
    private Integer st3ManuelSciences7emeAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_7eme_annee")
    private Integer st3ManuelThemesTransversaux7emeAnnee;

    @Column(name = "st_3_manuel_PourFiliere_7eme_annee")
    private Integer st3ManuelPourFiliere7emeAnnee;

    @Column(name = "st_3_manuel_PourLapaix_7eme_annee")
    private Integer st3ManuelPourLapaix7emeAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_7eme_annee")
    private Integer st3ManuelEducationCiviqueMorale7emeAnnee;

    @Column(name = "st_3_manuel_Autre_7eme_annee")
    private Integer st3ManuelAutre7emeAnnee;

    @Column(name = "st_3_manuel_francais_8eme_annee")
    private Integer st3ManuelFrancais8emeAnnee;

    @Column(name = "st_3_manuel_Mathematique_8eme_annee")
    private Integer st3ManuelMathematique8emeAnnee;

    @Column(name = "st_3_manuel_Sciences_8eme_annee")
    private Integer st3ManuelSciences8emeAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_8eme_annee")
    private Integer st3ManuelThemesTransversaux8emeAnnee;

    @Column(name = "st_3_manuel_PourFiliere_8eme_annee")
    private Integer st3ManuelPourFiliere8emeAnnee;

    @Column(name = "st_3_manuel_PourLapaix_8eme_annee")
    private Integer st3ManuelPourLapaix8emeAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_8eme_annee")
    private Integer st3ManuelEducationCiviqueMorale8emeAnnee;

    @Column(name = "st_3_manuel_Autre_8eme_annee")
    private Integer st3ManuelAutre8emeAnnee;

    @Column(name = "st_3_manuel_francais_1eme_H_annee")
    private Integer st3ManuelFrancais1emeHAnnee;

    @Column(name = "st_3_manuel_Mathematique_1eme_H_annee")
    private Integer st3ManuelMathematique1emeHAnnee;

    @Column(name = "st_3_manuel_Sciences_1eme_H_annee")
    private Integer st3ManuelSciences1emeHAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_1eme_H_annee")
    private Integer st3ManuelThemesTransversaux1emeHAnnee;

    @Column(name = "st_3_manuel_PourFiliere_1eme_H_annee")
    private Integer st3ManuelPourFiliere1emeHAnnee;

    @Column(name = "st_3_manuel_PourLapaix_1eme_H_annee")
    private Integer st3ManuelPourLapaix1emeHAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_1eme_H_annee")
    private Integer st3ManuelEducationCiviqueMorale1emeHAnnee;

    @Column(name = "st_3_manuel_Autre_1eme_H_annee")
    private Integer st3ManuelAutre1emeHAnnee;

    @Column(name = "st_3_manuel_francais_2eme_H_annee")
    private Integer st3ManuelFrancais2emeHAnnee;

    @Column(name = "st_3_manuel_Mathematique_2eme_H_annee")
    private Integer st3ManuelMathematique2emeHAnnee;

    @Column(name = "st_3_manuel_Sciences_2eme_H_annee")
    private Integer st3ManuelSciences2emeHAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_2eme_H_annee")
    private Integer st3ManuelThemesTransversaux2emeHAnnee;

    @Column(name = "st_3_manuel_PourFiliere_2eme_H_annee")
    private Integer st3ManuelPourFiliere2emeHAnnee;

    @Column(name = "st_3_manuel_PourLapaix_2eme_H_annee")
    private Integer st3ManuelPourLapaix2emeHAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_2eme_H_annee")
    private Integer st3ManuelEducationCiviqueMorale2emeHAnnee;

    @Column(name = "st_3_manuel_Autre_2eme_H_annee")
    private Integer st3ManuelAutre2emeHAnnee;

    @Column(name = "st_3_manuel_francais_3eme_H_annee")
    private Integer st3ManuelFrancais3emeHAnnee;

    @Column(name = "st_3_manuel_Mathematique_3eme_H_annee")
    private Integer st3ManuelMathematique3emeHAnnee;

    @Column(name = "st_3_manuel_Sciences_3eme_H_annee")
    private Integer st3ManuelSciences3emeHAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_3eme_H_annee")
    private Integer st3ManuelThemesTransversaux3emeHAnnee;

    @Column(name = "st_3_manuel_PourFiliere_3eme_H_annee")
    private Integer st3ManuelPourFiliere3emeHAnnee;

    @Column(name = "st_3_manuel_PourLapaix_3eme_H_annee")
    private Integer st3ManuelPourLapaix3emeHAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_3eme_H_annee")
    private Integer st3ManuelEducationCiviqueMorale3emeHAnnee;

    @Column(name = "st_3_manuel_Autre_3eme_H_annee")
    private Integer st3ManuelAutre3emeHAnnee;

    @Column(name = "st_3_manuel_francais_4eme_H_annee")
    private Integer st3ManuelFrancais4emeHAnnee;

    @Column(name = "st_3_manuel_Mathematique_4eme_H_annee")
    private Integer st3ManuelMathematique4emeHAnnee;

    @Column(name = "st_3_manuel_Sciences_4eme_H_annee")
    private Integer st3ManuelSciences4emeHAnnee;

    @Column(name = "st_3_manuel_ThemesTransversaux_4eme_H_annee")
    private Integer st3ManuelThemesTransversaux4emeHAnnee;

    @Column(name = "st_3_manuel_PourFiliere_4eme_H_annee")
    private Integer st3ManuelPourFiliere4emeHAnnee;

    @Column(name = "st_3_manuel_PourLapaix_4eme_H_annee")
    private Integer st3ManuelPourLapaix4emeHAnnee;

    @Column(name = "st_3_manuel_EducationCiviqueMorale_4eme_H_annee")
    private Integer st3ManuelEducationCiviqueMorale4emeHAnnee;

    @Column(name = "st_3_manuel_Autre_4eme_H_annee")
    private Integer st3ManuelAutre4emeHAnnee;

    // Getters and Setters
    public FormSt getFormSt() {
        return formSt;
    }

    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }
}
