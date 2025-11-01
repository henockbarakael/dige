package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "education_environnementale")
public class EducationEnvironnementale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "education_environnementale_enseigne")
    private Boolean educationEnvironnementaleEnseigne;

    @Column(name = "education_environnementale_programme")
    private Boolean educationEnvironnementaleProgramme;

    @Column(name = "education_environnementale_discipline")
    private Boolean educationEnvironnementaleDiscipline;

    @Column(name = "education_environnementale_parascolaire")
    private Boolean educationEnvironnementaleParascolaire;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Boolean getEducationEnvironnementaleEnseigne() { return educationEnvironnementaleEnseigne; }
    public void setEducationEnvironnementaleEnseigne(Boolean educationEnvironnementaleEnseigne) { this.educationEnvironnementaleEnseigne = educationEnvironnementaleEnseigne; }
    public Boolean getEducationEnvironnementaleProgramme() { return educationEnvironnementaleProgramme; }
    public void setEducationEnvironnementaleProgramme(Boolean educationEnvironnementaleProgramme) { this.educationEnvironnementaleProgramme = educationEnvironnementaleProgramme; }
    public Boolean getEducationEnvironnementaleDiscipline() { return educationEnvironnementaleDiscipline; }
    public void setEducationEnvironnementaleDiscipline(Boolean educationEnvironnementaleDiscipline) { this.educationEnvironnementaleDiscipline = educationEnvironnementaleDiscipline; }
    public Boolean getEducationEnvironnementaleParascolaire() { return educationEnvironnementaleParascolaire; }
    public void setEducationEnvironnementaleParascolaire(Boolean educationEnvironnementaleParascolaire) { this.educationEnvironnementaleParascolaire = educationEnvironnementaleParascolaire; }
}
