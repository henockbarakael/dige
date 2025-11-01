package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "cellule_orientation_formation")
public class CelluleOrientationFormation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "cellule_orientation_evf")
    private Boolean celluleOrientationEvf;

    @Column(name = "enseignants_evf_formes")
    private Boolean enseignantsEvfFormes;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Boolean getCelluleOrientationEvf() { return celluleOrientationEvf; }
    public void setCelluleOrientationEvf(Boolean celluleOrientationEvf) { this.celluleOrientationEvf = celluleOrientationEvf; }
    public Boolean getEnseignantsEvfFormes() { return enseignantsEvfFormes; }
    public void setEnseignantsEvfFormes(Boolean enseignantsEvfFormes) { this.enseignantsEvfFormes = enseignantsEvfFormes; }
}
