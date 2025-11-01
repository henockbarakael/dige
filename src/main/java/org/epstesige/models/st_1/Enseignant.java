package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_enseignant")
public class Enseignant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // Enseignants -D4
    @Column(name = "enseignants_d4_hommes_1ere")
    private String enseignantsD4Hommes1ere;

    @Column(name = "enseignants_d4_femmes_1ere")
    private String enseignantsD4Femmes1ere;

    @Column(name = "enseignants_d4_hommes_2eme")
    private String enseignantsD4Hommes2eme;

    @Column(name = "enseignants_d4_femmes_2eme")
    private String enseignantsD4Femmes2eme;

    @Column(name = "enseignants_d4_hommes_3eme")
    private String enseignantsD4Hommes3eme;

    @Column(name = "enseignants_d4_femmes_3eme")
    private String enseignantsD4Femmes3eme;

    // Enseignants EM
    @Column(name = "enseignants_em_hommes_1ere")
    private String enseignantsEMHommes1ere;

    @Column(name = "enseignants_em_femmes_1ere")
    private String enseignantsEMFemmes1ere;

    @Column(name = "enseignants_em_hommes_2eme")
    private String enseignantsEMHommes2eme;

    @Column(name = "enseignants_em_femmes_2eme")
    private String enseignantsEMFemmes2eme;

    @Column(name = "enseignants_em_hommes_3eme")
    private String enseignantsEMHommes3eme;

    @Column(name = "enseignants_em_femmes_3eme")
    private String enseignantsEMFemmes3eme;

    // Enseignants D4
    @Column(name = "enseignants_d4p_hommes_1ere")
    private String enseignantsD4PHommes1ere;

    @Column(name = "enseignants_d4p_femmes_1ere")
    private String enseignantsD4PFemmes1ere;

    @Column(name = "enseignants_d4p_hommes_2eme")
    private String enseignantsD4PHommes2eme;

    @Column(name = "enseignants_d4p_femmes_2eme")
    private String enseignantsD4PFemmes2eme;

    @Column(name = "enseignants_d4p_hommes_3eme")
    private String enseignantsD4PHommes3eme;

    @Column(name = "enseignants_d4p_femmes_3eme")
    private String enseignantsD4PFemmes3eme;

    // Enseignants P6
    @Column(name = "enseignants_p6_hommes_1ere")
    private String enseignantsP6Hommes1ere;

    @Column(name = "enseignants_p6_femmes_1ere")
    private String enseignantsP6Femmes1ere;

    @Column(name = "enseignants_p6_hommes_2eme")
    private String enseignantsP6Hommes2eme;

    @Column(name = "enseignants_p6_femmes_2eme")
    private String enseignantsP6Femmes2eme;

    @Column(name = "enseignants_p6_hommes_3eme")
    private String enseignantsP6Hommes3eme;

    @Column(name = "enseignants_p6_femmes_3eme")
    private String enseignantsP6Femmes3eme;

    // Enseignants D6
    @Column(name = "enseignants_d6_hommes_1ere")
    private String enseignantsD6Hommes1ere;

    @Column(name = "enseignants_d6_femmes_1ere")
    private String enseignantsD6Femmes1ere;

    @Column(name = "enseignants_d6_hommes_2eme")
    private String enseignantsD6Hommes2eme;

    @Column(name = "enseignants_d6_femmes_2eme")
    private String enseignantsD6Femmes2eme;

    @Column(name = "enseignants_d6_hommes_3eme")
    private String enseignantsD6Hommes3eme;

    @Column(name = "enseignants_d6_femmes_3eme")
    private String enseignantsD6Femmes3eme;

    // Enseignants autres qualifications
    @Column(name = "enseignants_autres_hommes_1ere")
    private String enseignantsAutresHommes1ere;

    @Column(name = "enseignants_autres_femmes_1ere")
    private String enseignantsAutresFemmes1ere;

    @Column(name = "enseignants_autres_hommes_2eme")
    private String enseignantsAutresHommes2eme;

    @Column(name = "enseignants_autres_femmes_2eme")
    private String enseignantsAutresFemmes2eme;

    @Column(name = "enseignants_autres_hommes_3eme")
    private String enseignantsAutresHommes3eme;

    @Column(name = "enseignants_autres_femmes_3eme")
    private String enseignantsAutresFemmes3eme;

    @Column(name = "personnel_eligible_retraite")
    private String personnelEligibleRetraite;

    // Getters et Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEnseignantsD4Hommes1ere() {
        return enseignantsD4Hommes1ere;
    }

    public void setEnseignantsD4Hommes1ere(String enseignantsD4Hommes1ere) {
        this.enseignantsD4Hommes1ere = enseignantsD4Hommes1ere;
    }

    public String getEnseignantsD4Femmes1ere() {
        return enseignantsD4Femmes1ere;
    }

    public void setEnseignantsD4Femmes1ere(String enseignantsD4Femmes1ere) {
        this.enseignantsD4Femmes1ere = enseignantsD4Femmes1ere;
    }

    public String getEnseignantsD4Hommes2eme() {
        return enseignantsD4Hommes2eme;
    }

    public void setEnseignantsD4Hommes2eme(String enseignantsD4Hommes2eme) {
        this.enseignantsD4Hommes2eme = enseignantsD4Hommes2eme;
    }

    public String getEnseignantsD4Femmes2eme() {
        return enseignantsD4Femmes2eme;
    }

    public void setEnseignantsD4Femmes2eme(String enseignantsD4Femmes2eme) {
        this.enseignantsD4Femmes2eme = enseignantsD4Femmes2eme;
    }

    public String getEnseignantsD4Hommes3eme() {
        return enseignantsD4Hommes3eme;
    }

    public void setEnseignantsD4Hommes3eme(String enseignantsD4Hommes3eme) {
        this.enseignantsD4Hommes3eme = enseignantsD4Hommes3eme;
    }

    public String getEnseignantsD4Femmes3eme() {
        return enseignantsD4Femmes3eme;
    }

    public void setEnseignantsD4Femmes3eme(String enseignantsD4Femmes3eme) {
        this.enseignantsD4Femmes3eme = enseignantsD4Femmes3eme;
    }

    public String getEnseignantsEMHommes1ere() {
        return enseignantsEMHommes1ere;
    }

    public void setEnseignantsEMHommes1ere(String enseignantsEMHommes1ere) {
        this.enseignantsEMHommes1ere = enseignantsEMHommes1ere;
    }

    public String getEnseignantsEMFemmes1ere() {
        return enseignantsEMFemmes1ere;
    }

    public void setEnseignantsEMFemmes1ere(String enseignantsEMFemmes1ere) {
        this.enseignantsEMFemmes1ere = enseignantsEMFemmes1ere;
    }

    public String getEnseignantsEMHommes2eme() {
        return enseignantsEMHommes2eme;
    }

    public void setEnseignantsEMHommes2eme(String enseignantsEMHommes2eme) {
        this.enseignantsEMHommes2eme = enseignantsEMHommes2eme;
    }

    public String getEnseignantsEMFemmes2eme() {
        return enseignantsEMFemmes2eme;
    }

    public void setEnseignantsEMFemmes2eme(String enseignantsEMFemmes2eme) {
        this.enseignantsEMFemmes2eme = enseignantsEMFemmes2eme;
    }

    public String getEnseignantsEMHommes3eme() {
        return enseignantsEMHommes3eme;
    }

    public void setEnseignantsEMHommes3eme(String enseignantsEMHommes3eme) {
        this.enseignantsEMHommes3eme = enseignantsEMHommes3eme;
    }

    public String getEnseignantsEMFemmes3eme() {
        return enseignantsEMFemmes3eme;
    }

    public void setEnseignantsEMFemmes3eme(String enseignantsEMFemmes3eme) {
        this.enseignantsEMFemmes3eme = enseignantsEMFemmes3eme;
    }

    public String getEnseignantsD4PHommes1ere() {
        return enseignantsD4PHommes1ere;
    }

    public void setEnseignantsD4PHommes1ere(String enseignantsD4PHommes1ere) {
        this.enseignantsD4PHommes1ere = enseignantsD4PHommes1ere;
    }

    public String getEnseignantsD4PFemmes1ere() {
        return enseignantsD4PFemmes1ere;
    }

    public void setEnseignantsD4PFemmes1ere(String enseignantsD4PFemmes1ere) {
        this.enseignantsD4PFemmes1ere = enseignantsD4PFemmes1ere;
    }

    public String getEnseignantsD4PHommes2eme() {
        return enseignantsD4PHommes2eme;
    }

    public void setEnseignantsD4PHommes2eme(String enseignantsD4PHommes2eme) {
        this.enseignantsD4PHommes2eme = enseignantsD4PHommes2eme;
    }

    public String getEnseignantsD4PFemmes2eme() {
        return enseignantsD4PFemmes2eme;
    }

    public void setEnseignantsD4PFemmes2eme(String enseignantsD4PFemmes2eme) {
        this.enseignantsD4PFemmes2eme = enseignantsD4PFemmes2eme;
    }

    public String getEnseignantsD4PHommes3eme() {
        return enseignantsD4PHommes3eme;
    }

    public void setEnseignantsD4PHommes3eme(String enseignantsD4PHommes3eme) {
        this.enseignantsD4PHommes3eme = enseignantsD4PHommes3eme;
    }

    public String getEnseignantsD4PFemmes3eme() {
        return enseignantsD4PFemmes3eme;
    }

    public void setEnseignantsD4PFemmes3eme(String enseignantsD4PFemmes3eme) {
        this.enseignantsD4PFemmes3eme = enseignantsD4PFemmes3eme;
    }

    public String getEnseignantsP6Hommes1ere() {
        return enseignantsP6Hommes1ere;
    }

    public void setEnseignantsP6Hommes1ere(String enseignantsP6Hommes1ere) {
        this.enseignantsP6Hommes1ere = enseignantsP6Hommes1ere;
    }

    public String getEnseignantsP6Femmes1ere() {
        return enseignantsP6Femmes1ere;
    }

    public void setEnseignantsP6Femmes1ere(String enseignantsP6Femmes1ere) {
        this.enseignantsP6Femmes1ere = enseignantsP6Femmes1ere;
    }

    public String getEnseignantsP6Hommes2eme() {
        return enseignantsP6Hommes2eme;
    }

    public void setEnseignantsP6Hommes2eme(String enseignantsP6Hommes2eme) {
        this.enseignantsP6Hommes2eme = enseignantsP6Hommes2eme;
    }

    public String getEnseignantsP6Femmes2eme() {
        return enseignantsP6Femmes2eme;
    }

    public void setEnseignantsP6Femmes2eme(String enseignantsP6Femmes2eme) {
        this.enseignantsP6Femmes2eme = enseignantsP6Femmes2eme;
    }

    public String getEnseignantsP6Hommes3eme() {
        return enseignantsP6Hommes3eme;
    }

    public void setEnseignantsP6Hommes3eme(String enseignantsP6Hommes3eme) {
        this.enseignantsP6Hommes3eme = enseignantsP6Hommes3eme;
    }

    public String getEnseignantsP6Femmes3eme() {
        return enseignantsP6Femmes3eme;
    }

    public void setEnseignantsP6Femmes3eme(String enseignantsP6Femmes3eme) {
        this.enseignantsP6Femmes3eme = enseignantsP6Femmes3eme;
    }

    public String getEnseignantsD6Hommes1ere() {
        return enseignantsD6Hommes1ere;
    }

    public void setEnseignantsD6Hommes1ere(String enseignantsD6Hommes1ere) {
        this.enseignantsD6Hommes1ere = enseignantsD6Hommes1ere;
    }

    public String getEnseignantsD6Femmes1ere() {
        return enseignantsD6Femmes1ere;
    }

    public void setEnseignantsD6Femmes1ere(String enseignantsD6Femmes1ere) {
        this.enseignantsD6Femmes1ere = enseignantsD6Femmes1ere;
    }

    public String getEnseignantsD6Hommes2eme() {
        return enseignantsD6Hommes2eme;
    }

    public void setEnseignantsD6Hommes2eme(String enseignantsD6Hommes2eme) {
        this.enseignantsD6Hommes2eme = enseignantsD6Hommes2eme;
    }

    public String getEnseignantsD6Femmes2eme() {
        return enseignantsD6Femmes2eme;
    }

    public void setEnseignantsD6Femmes2eme(String enseignantsD6Femmes2eme) {
        this.enseignantsD6Femmes2eme = enseignantsD6Femmes2eme;
    }

    public String getEnseignantsD6Hommes3eme() {
        return enseignantsD6Hommes3eme;
    }

    public void setEnseignantsD6Hommes3eme(String enseignantsD6Hommes3eme) {
        this.enseignantsD6Hommes3eme = enseignantsD6Hommes3eme;
    }

    public String getEnseignantsD6Femmes3eme() {
        return enseignantsD6Femmes3eme;
    }

    public void setEnseignantsD6Femmes3eme(String enseignantsD6Femmes3eme) {
        this.enseignantsD6Femmes3eme = enseignantsD6Femmes3eme;
    }

    public String getEnseignantsAutresHommes1ere() {
        return enseignantsAutresHommes1ere;
    }

    public void setEnseignantsAutresHommes1ere(String enseignantsAutresHommes1ere) {
        this.enseignantsAutresHommes1ere = enseignantsAutresHommes1ere;
    }

    public String getEnseignantsAutresFemmes1ere() {
        return enseignantsAutresFemmes1ere;
    }

    public void setEnseignantsAutresFemmes1ere(String enseignantsAutresFemmes1ere) {
        this.enseignantsAutresFemmes1ere = enseignantsAutresFemmes1ere;
    }

    public String getEnseignantsAutresHommes2eme() {
        return enseignantsAutresHommes2eme;
    }

    public void setEnseignantsAutresHommes2eme(String enseignantsAutresHommes2eme) {
        this.enseignantsAutresHommes2eme = enseignantsAutresHommes2eme;
    }

    public String getEnseignantsAutresFemmes2eme() {
        return enseignantsAutresFemmes2eme;
    }

    public void setEnseignantsAutresFemmes2eme(String enseignantsAutresFemmes2eme) {
        this.enseignantsAutresFemmes2eme = enseignantsAutresFemmes2eme;
    }

    public String getEnseignantsAutresHommes3eme() {
        return enseignantsAutresHommes3eme;
    }

    public void setEnseignantsAutresHommes3eme(String enseignantsAutresHommes3eme) {
        this.enseignantsAutresHommes3eme = enseignantsAutresHommes3eme;
    }

    public String getEnseignantsAutresFemmes3eme() {
        return enseignantsAutresFemmes3eme;
    }

    public void setEnseignantsAutresFemmes3eme(String enseignantsAutresFemmes3eme) {
        this.enseignantsAutresFemmes3eme = enseignantsAutresFemmes3eme;
    }

    public String getPersonnelEligibleRetraite() {
        return personnelEligibleRetraite;
    }

    public void setPersonnelEligibleRetraite(String personnelEligibleRetraite) {
        this.personnelEligibleRetraite = personnelEligibleRetraite;
    }
}
