package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "information_relative_personnel")
public class InformationRelativePersonnel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "Nom")
    private String nom;

    @Column(name = "Sexe")
    private String sexe;

    @Column(name = "AnneeDeNaissance")
    private String anneeDeNaissance;

    @Column(name = "AnneeEtudes")
    private String anneeEtudes;

    @Column(name = "MatriculeSecope")
    private String matriculeSecope;

    @Column(name = "SituationSalariale")
    private String situationSalariale;

    @Column(name = "AnneeEngagement")
    private String anneeEngagement;

    @Column(name = "Qualification")
    private String qualification;

    @Column(name = "Fonction")
    private String fonction;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getSexe() { return sexe; }
    public void setSexe(String sexe) { this.sexe = sexe; }
    public String getAnneeDeNaissance() { return anneeDeNaissance; }
    public void setAnneeDeNaissance(String anneeDeNaissance) { this.anneeDeNaissance = anneeDeNaissance; }
    public String getMatriculeSecope() { return matriculeSecope; }
    public void setMatriculeSecope(String matriculeSecope) { this.matriculeSecope = matriculeSecope; }
    public String getSituationSalariale() { return situationSalariale; }
    public void setSituationSalariale(String situationSalariale) { this.situationSalariale = situationSalariale; }
    public String getAnneeEngagement() { return anneeEngagement; }
    public void setAnneeEngagement(String anneeEngagement) { this.anneeEngagement = anneeEngagement; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getFonction() { return fonction; }
    public void setFonction(String fonction) { this.fonction = fonction; }

    public String getAnneeEtudes() {
        return anneeEtudes;
    }

    public void setAnneeEtudes(String anneeEtudes) {
        this.anneeEtudes = anneeEtudes;
    }

}
