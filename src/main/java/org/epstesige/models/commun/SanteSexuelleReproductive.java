package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "sante_sexuelle_reproductive")
public class SanteSexuelleReproductive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "sante_reproductive_enseigne")
    private Boolean santeReproductiveEnseigne;

    @Column(name = "sante_reproductive_programme")
    private Boolean santeReproductiveProgramme;

    @Column(name = "sante_reproductive_discipline")
    private Boolean santeReproductiveDiscipline;

    @Column(name = "sante_reproductive_parascolaire")
    private Boolean santeReproductiveParascolaire;


    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Boolean getSanteReproductiveEnseigne() { return santeReproductiveEnseigne; }
    public void setSanteReproductiveEnseigne(Boolean santeReproductiveEnseigne) { this.santeReproductiveEnseigne = santeReproductiveEnseigne; }
    public Boolean getSanteReproductiveProgramme() { return santeReproductiveProgramme; }
    public void setSanteReproductiveProgramme(Boolean santeReproductiveProgramme) { this.santeReproductiveProgramme = santeReproductiveProgramme; }
    public Boolean getSanteReproductiveDiscipline() { return santeReproductiveDiscipline; }
    public void setSanteReproductiveDiscipline(Boolean santeReproductiveDiscipline) { this.santeReproductiveDiscipline = santeReproductiveDiscipline; }
    public Boolean getSanteReproductiveParascolaire() { return santeReproductiveParascolaire; }
    public void setSanteReproductiveParascolaire(Boolean santeReproductiveParascolaire) { this.santeReproductiveParascolaire = santeReproductiveParascolaire; }

}
