package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_manuels_enfants")
public class ManuelsEnfants {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "manuels_francais_1ere")
    private String manuelsFrancais1ere;

    @Column(name = "manuels_francais_2eme")
    private String manuelsFrancais2eme;

    @Column(name = "manuels_francais_3eme")
    private String manuelsFrancais3eme;

    @Column(name = "manuels_comptage_1ere")
    private String manuelsComptage1ere;

    @Column(name = "manuels_comptage_2eme")
    private String manuelsComptage2eme;

    @Column(name = "manuels_comptage_3eme")
    private String manuelsComptage3eme;

    @Column(name = "manuels_eveil_1ere")
    private String manuelsEveil1ere;

    @Column(name = "manuels_eveil_2eme")
    private String manuelsEveil2eme;

    @Column(name = "manuels_eveil_3eme")
    private String manuelsEveil3eme;

    @Column(name = "manuels_etude_du_milieu_1ere")
    private String manuelsEtudeDuMilieu1ere;

    @Column(name = "manuels_etude_du_milieu_2eme")
    private String manuelsEtudeDuMilieu2eme;

    @Column(name = "manuels_etude_du_milieu_3eme")
    private String manuelsEtudeDuMilieu3eme;

    @Column(name = "manuels_themes_transversaux_1ere")
    private String manuelsThemesTransversaux1ere;

    @Column(name = "manuels_themes_transversaux_2eme")
    private String manuelsThemesTransversaux2eme;

    @Column(name = "manuels_themes_transversaux_3eme")
    private String manuelsThemesTransversaux3eme;

    @Column(name = "manuels_autres_1ere")
    private String manuelsAutres1ere;

    @Column(name = "manuels_autres_2eme")
    private String manuelsAutres2eme;

    @Column(name = "manuels_autres_3eme")
    private String manuelsAutres3eme;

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

    public String getManuelsFrancais1ere() {
        return manuelsFrancais1ere;
    }

    public void setManuelsFrancais1ere(String manuelsFrancais1ere) {
        this.manuelsFrancais1ere = manuelsFrancais1ere;
    }

    public String getManuelsFrancais2eme() {
        return manuelsFrancais2eme;
    }

    public void setManuelsFrancais2eme(String manuelsFrancais2eme) {
        this.manuelsFrancais2eme = manuelsFrancais2eme;
    }

    public String getManuelsFrancais3eme() {
        return manuelsFrancais3eme;
    }

    public void setManuelsFrancais3eme(String manuelsFrancais3eme) {
        this.manuelsFrancais3eme = manuelsFrancais3eme;
    }

    public String getManuelsComptage1ere() {
        return manuelsComptage1ere;
    }

    public void setManuelsComptage1ere(String manuelsComptage1ere) {
        this.manuelsComptage1ere = manuelsComptage1ere;
    }

    public String getManuelsComptage2eme() {
        return manuelsComptage2eme;
    }

    public void setManuelsComptage2eme(String manuelsComptage2eme) {
        this.manuelsComptage2eme = manuelsComptage2eme;
    }

    public String getManuelsComptage3eme() {
        return manuelsComptage3eme;
    }

    public void setManuelsComptage3eme(String manuelsComptage3eme) {
        this.manuelsComptage3eme = manuelsComptage3eme;
    }

    public String getManuelsEveil1ere() {
        return manuelsEveil1ere;
    }

    public void setManuelsEveil1ere(String manuelsEveil1ere) {
        this.manuelsEveil1ere = manuelsEveil1ere;
    }

    public String getManuelsEveil2eme() {
        return manuelsEveil2eme;
    }

    public void setManuelsEveil2eme(String manuelsEveil2eme) {
        this.manuelsEveil2eme = manuelsEveil2eme;
    }

    public String getManuelsEveil3eme() {
        return manuelsEveil3eme;
    }

    public void setManuelsEveil3eme(String manuelsEveil3eme) {
        this.manuelsEveil3eme = manuelsEveil3eme;
    }

    public String getManuelsEtudeDuMilieu1ere() {
        return manuelsEtudeDuMilieu1ere;
    }

    public void setManuelsEtudeDuMilieu1ere(String manuelsEtudeDuMilieu1ere) {
        this.manuelsEtudeDuMilieu1ere = manuelsEtudeDuMilieu1ere;
    }

    public String getManuelsEtudeDuMilieu2eme() {
        return manuelsEtudeDuMilieu2eme;
    }

    public void setManuelsEtudeDuMilieu2eme(String manuelsEtudeDuMilieu2eme) {
        this.manuelsEtudeDuMilieu2eme = manuelsEtudeDuMilieu2eme;
    }

    public String getManuelsEtudeDuMilieu3eme() {
        return manuelsEtudeDuMilieu3eme;
    }

    public void setManuelsEtudeDuMilieu3eme(String manuelsEtudeDuMilieu3eme) {
        this.manuelsEtudeDuMilieu3eme = manuelsEtudeDuMilieu3eme;
    }

    public String getManuelsThemesTransversaux1ere() {
        return manuelsThemesTransversaux1ere;
    }

    public void setManuelsThemesTransversaux1ere(String manuelsThemesTransversaux1ere) {
        this.manuelsThemesTransversaux1ere = manuelsThemesTransversaux1ere;
    }

    public String getManuelsThemesTransversaux2eme() {
        return manuelsThemesTransversaux2eme;
    }

    public void setManuelsThemesTransversaux2eme(String manuelsThemesTransversaux2eme) {
        this.manuelsThemesTransversaux2eme = manuelsThemesTransversaux2eme;
    }

    public String getManuelsThemesTransversaux3eme() {
        return manuelsThemesTransversaux3eme;
    }

    public void setManuelsThemesTransversaux3eme(String manuelsThemesTransversaux3eme) {
        this.manuelsThemesTransversaux3eme = manuelsThemesTransversaux3eme;
    }

    public String getManuelsAutres1ere() {
        return manuelsAutres1ere;
    }

    public void setManuelsAutres1ere(String manuelsAutres1ere) {
        this.manuelsAutres1ere = manuelsAutres1ere;
    }

    public String getManuelsAutres2eme() {
        return manuelsAutres2eme;
    }

    public void setManuelsAutres2eme(String manuelsAutres2eme) {
        this.manuelsAutres2eme = manuelsAutres2eme;
    }

    public String getManuelsAutres3eme() {
        return manuelsAutres3eme;
    }

    public void setManuelsAutres3eme(String manuelsAutres3eme) {
        this.manuelsAutres3eme = manuelsAutres3eme;
    }
}