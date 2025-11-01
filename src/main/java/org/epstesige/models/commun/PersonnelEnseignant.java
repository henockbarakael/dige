package org.epstesige.models.commun;

import jakarta.persistence.*;
import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st3_personnel_enseignant")
public class PersonnelEnseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    private FormSt formSt;

    @Column(name = "educateurs_formes")
    private String educateursFormes;

    @Column(name = "educateurs_cotes_positifs")
    private String educateursCotesPositifs;

    @Column(name = "educateurs_inspectes")
    private String educateursInspectes;

    @Column(name = "chef_formation")
    private String chefFormation;

    @Column(name = "chef_cote_positif")
    private String chefCotePositif;

    // Getter and Setter for id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter and Setter for formSt
    public FormSt getFormSt() {
        return formSt;
    }

    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }

    // Getter and Setter for educateursFormes
    public String getEducateursFormes() {
        return educateursFormes;
    }

    public void setEducateursFormes(String educateursFormes) {
        this.educateursFormes = educateursFormes;
    }

    // Getter and Setter for educateursCotesPositifs
    public String getEducateursCotesPositifs() {
        return educateursCotesPositifs;
    }

    public void setEducateursCotesPositifs(String educateursCotesPositifs) {
        this.educateursCotesPositifs = educateursCotesPositifs;
    }

    // Getter and Setter for educateursInspectes
    public String getEducateursInspectes() {
        return educateursInspectes;
    }

    public void setEducateursInspectes(String educateursInspectes) {
        this.educateursInspectes = educateursInspectes;
    }

    // Getter and Setter for chefFormation
    public String getChefFormation() {
        return chefFormation;
    }

    public void setChefFormation(String chefFormation) {
        this.chefFormation = chefFormation;
    }

    // Getter and Setter for chefCotePositif
    public String getChefCotePositif() {
        return chefCotePositif;
    }

    public void setChefCotePositif(String chefCotePositif) {
        this.chefCotePositif = chefCotePositif;
    }
}
