package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_infrastructure")
public class Infrastructure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "nb_salles_autorisees_1ere")
    private String nbSallesAutorisees1ere;

    @Column(name = "nb_salles_organisees_1ere")
    private String nbSallesOrganisees1ere;

    @Column(name = "nb_salles_autorisees_2eme")
    private String nbSallesAutorisees2eme;

    @Column(name = "nb_salles_organisees_2eme")
    private String nbSallesOrganisees2eme;

    @Column(name = "nb_salles_autorisees_3eme")
    private String nbSallesAutorisees3eme;

    @Column(name = "nb_salles_organisees_3eme")
    private String nbSallesOrganisees3eme;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public String getNbSallesAutorisees1ere() {
        return nbSallesAutorisees1ere;
    }

    public void setNbSallesAutorisees1ere(String nbSallesAutorisees1ere) {
        this.nbSallesAutorisees1ere = nbSallesAutorisees1ere;
    }

    public String getNbSallesOrganisees1ere() {
        return nbSallesOrganisees1ere;
    }

    public void setNbSallesOrganisees1ere(String nbSallesOrganisees1ere) {
        this.nbSallesOrganisees1ere = nbSallesOrganisees1ere;
    }

    public String getNbSallesAutorisees2eme() {
        return nbSallesAutorisees2eme;
    }

    public void setNbSallesAutorisees2eme(String nbSallesAutorisees2eme) {
        this.nbSallesAutorisees2eme = nbSallesAutorisees2eme;
    }

    public String getNbSallesOrganisees2eme() {
        return nbSallesOrganisees2eme;
    }

    public void setNbSallesOrganisees2eme(String nbSallesOrganisees2eme) {
        this.nbSallesOrganisees2eme = nbSallesOrganisees2eme;
    }

    public String getNbSallesAutorisees3eme() {
        return nbSallesAutorisees3eme;
    }

    public void setNbSallesAutorisees3eme(String nbSallesAutorisees3eme) {
        this.nbSallesAutorisees3eme = nbSallesAutorisees3eme;
    }

    public String getNbSallesOrganisees3eme() {
        return nbSallesOrganisees3eme;
    }

    public void setNbSallesOrganisees3eme(String nbSallesOrganisees3eme) {
        this.nbSallesOrganisees3eme = nbSallesOrganisees3eme;
    }

}
