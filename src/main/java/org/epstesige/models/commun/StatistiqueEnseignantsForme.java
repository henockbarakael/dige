package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "statistique_enseignants_forme")
public class StatistiqueEnseignantsForme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "nb_enseignants_evf")
    private Integer nbEnseignantsEvf;

    @Column(name = "nb_enseignants_forme_h")
    private Integer nbEnseignantsFormeH;

    @Column(name = "nb_enseignants_forme_f")
    private Integer nbEnseignantsFormeF;

    @Column(name = "nb_enseignants_dispense_h")
    private Integer nbEnseignantsEvfDispenseH;

    @Column(name = "nb_enseignants_dispense_f")
    private Integer nbEnseignantsEvfDispenseF;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Integer getNbEnseignantsEvf() { return nbEnseignantsEvf; }
    public void setNbEnseignantsEvf(Integer nbEnseignantsEvf) { this.nbEnseignantsEvf = nbEnseignantsEvf; }
    public Integer getNbEnseignantsFormeH() { return nbEnseignantsFormeH; }
    public void setNbEnseignantsFormeH(Integer nbEnseignantsFormeH) { this.nbEnseignantsFormeH = nbEnseignantsFormeH; }
    public Integer getNbEnseignantsFormeF() { return nbEnseignantsFormeF; }
    public void setNbEnseignantsFormeF(Integer nbEnseignantsFormeF) { this.nbEnseignantsFormeF = nbEnseignantsFormeF; }

    public Integer getNbEnseignantsEvfDispenseH() {
        return nbEnseignantsEvfDispenseH;
    }

    public void setNbEnseignantsEvfDispenseH(Integer nbEnseignantsEvfDispenseH) {
        this.nbEnseignantsEvfDispenseH = nbEnseignantsEvfDispenseH;
    }

    public Integer getNbEnseignantsEvfDispenseF() {
        return nbEnseignantsEvfDispenseF;
    }

    public void setNbEnseignantsEvfDispenseF(Integer nbEnseignantsEvfDispenseF) {
        this.nbEnseignantsEvfDispenseF = nbEnseignantsEvfDispenseF;
    }
}
