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
@Table(name = "st3_eleve")
public class Eleve {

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

    @Column(name = "Adresse")
    private String adresse;

    @Column(name = "Telephone")
    private String telephone;

    @Column(name = "TelephoneParent")
    private String telephoneParent;

    @Column(name = "DateNaissance")
    private String dateNaissance;

    @Column(name = "Filiere")
    private String filiere;

    @Column(name = "Edition")
    private String edition;

    @Column(name = "Observation")
    private String observation;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    
}
