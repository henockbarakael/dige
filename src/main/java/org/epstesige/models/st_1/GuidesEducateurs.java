package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_guides_educateurs")
public class GuidesEducateurs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "guides_francais_1ere")
    private String guidesFrancais1ere;

    @Column(name = "guides_francais_2eme")
    private String guidesFrancais2eme;

    @Column(name = "guides_francais_3eme")
    private String guidesFrancais3eme;

    @Column(name = "guides_comptage_1ere")
    private String guidesComptage1ere;

    @Column(name = "guides_comptage_2eme")
    private String guidesComptage2eme;

    @Column(name = "guides_comptage_3eme")
    private String guidesComptage3eme;

    @Column(name = "guides_eveil_1ere")
    private String guidesEveil1ere;

    @Column(name = "guides_eveil_2eme")
    private String guidesEveil2eme;

    @Column(name = "guides_eveil_3eme")
    private String guidesEveil3eme;

    @Column(name = "guides_etude_du_milieu_1ere")
    private String guidesEtudeDuMilieu1ere;

    @Column(name = "guides_etude_du_milieu_2eme")
    private String guidesEtudeDuMilieu2eme;

    @Column(name = "guides_etude_du_milieu_3eme")
    private String guidesEtudeDuMilieu3eme;

    @Column(name = "guides_themes_transversaux_1ere")
    private String guidesThemesTransversaux1ere;

    @Column(name = "guides_themes_transversaux_2eme")
    private String guidesThemesTransversaux2eme;

    @Column(name = "guides_themes_transversaux_3eme")
    private String guidesThemesTransversaux3eme;

    @Column(name = "guides_autres_1ere")
    private String guidesAutres1ere;

    @Column(name = "guides_autres_2eme")
    private String guidesAutres2eme;

    @Column(name = "guides_autres_3eme")
    private String guidesAutres3eme;

    // Getters et Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FormSt getFormSt() {
        return formSt;
    }

    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }

    public String getGuidesFrancais1ere() {
        return guidesFrancais1ere;
    }

    public void setGuidesFrancais1ere(String guidesFrancais1ere) {
        this.guidesFrancais1ere = guidesFrancais1ere;
    }

    public String getGuidesFrancais2eme() {
        return guidesFrancais2eme;
    }

    public void setGuidesFrancais2eme(String guidesFrancais2eme) {
        this.guidesFrancais2eme = guidesFrancais2eme;
    }

    public String getGuidesFrancais3eme() {
        return guidesFrancais3eme;
    }

    public void setGuidesFrancais3eme(String guidesFrancais3eme) {
        this.guidesFrancais3eme = guidesFrancais3eme;
    }

    public String getGuidesComptage1ere() {
        return guidesComptage1ere;
    }

    public void setGuidesComptage1ere(String guidesComptage1ere) {
        this.guidesComptage1ere = guidesComptage1ere;
    }

    public String getGuidesComptage2eme() {
        return guidesComptage2eme;
    }

    public void setGuidesComptage2eme(String guidesComptage2eme) {
        this.guidesComptage2eme = guidesComptage2eme;
    }

    public String getGuidesComptage3eme() {
        return guidesComptage3eme;
    }

    public void setGuidesComptage3eme(String guidesComptage3eme) {
        this.guidesComptage3eme = guidesComptage3eme;
    }

    public String getGuidesEveil1ere() {
        return guidesEveil1ere;
    }

    public void setGuidesEveil1ere(String guidesEveil1ere) {
        this.guidesEveil1ere = guidesEveil1ere;
    }

    public String getGuidesEveil2eme() {
        return guidesEveil2eme;
    }

    public void setGuidesEveil2eme(String guidesEveil2eme) {
        this.guidesEveil2eme = guidesEveil2eme;
    }

    public String getGuidesEveil3eme() {
        return guidesEveil3eme;
    }

    public void setGuidesEveil3eme(String guidesEveil3eme) {
        this.guidesEveil3eme = guidesEveil3eme;
    }

    public String getGuidesEtudeDuMilieu1ere() {
        return guidesEtudeDuMilieu1ere;
    }

    public void setGuidesEtudeDuMilieu1ere(String guidesEtudeDuMilieu1ere) {
        this.guidesEtudeDuMilieu1ere = guidesEtudeDuMilieu1ere;
    }

    public String getGuidesEtudeDuMilieu2eme() {
        return guidesEtudeDuMilieu2eme;
    }

    public void setGuidesEtudeDuMilieu2eme(String guidesEtudeDuMilieu2eme) {
        this.guidesEtudeDuMilieu2eme = guidesEtudeDuMilieu2eme;
    }

    public String getGuidesEtudeDuMilieu3eme() {
        return guidesEtudeDuMilieu3eme;
    }

    public void setGuidesEtudeDuMilieu3eme(String guidesEtudeDuMilieu3eme) {
        this.guidesEtudeDuMilieu3eme = guidesEtudeDuMilieu3eme;
    }

    public String getGuidesThemesTransversaux1ere() {
        return guidesThemesTransversaux1ere;
    }

    public void setGuidesThemesTransversaux1ere(String guidesThemesTransversaux1ere) {
        this.guidesThemesTransversaux1ere = guidesThemesTransversaux1ere;
    }

    public String getGuidesThemesTransversaux2eme() {
        return guidesThemesTransversaux2eme;
    }

    public void setGuidesThemesTransversaux2eme(String guidesThemesTransversaux2eme) {
        this.guidesThemesTransversaux2eme = guidesThemesTransversaux2eme;
    }

    public String getGuidesThemesTransversaux3eme() {
        return guidesThemesTransversaux3eme;
    }

    public void setGuidesThemesTransversaux3eme(String guidesThemesTransversaux3eme) {
        this.guidesThemesTransversaux3eme = guidesThemesTransversaux3eme;
    }

    public String getGuidesAutres1ere() {
        return guidesAutres1ere;
    }

    public void setGuidesAutres1ere(String guidesAutres1ere) {
        this.guidesAutres1ere = guidesAutres1ere;
    }

    public String getGuidesAutres2eme() {
        return guidesAutres2eme;
    }

    public void setGuidesAutres2eme(String guidesAutres2eme) {
        this.guidesAutres2eme = guidesAutres2eme;
    }

    public String getGuidesAutres3eme() {
        return guidesAutres3eme;
    }

    public void setGuidesAutres3eme(String guidesAutres3eme) {
        this.guidesAutres3eme = guidesAutres3eme;
    }
}