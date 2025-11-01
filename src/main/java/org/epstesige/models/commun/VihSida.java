package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "vih_sida")
public class VihSida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "vih_sida_enseigne")
    private Boolean vihSidaEnseigne;

    @Column(name = "vih_sida_programme")
    private Boolean vihSidaProgramme;

    @Column(name = "vih_sida_discipline")
    private Boolean vihSidaDiscipline;

    @Column(name = "vih_sida_active_parascolaire")
    private Boolean vihSidaActiveParascolaire;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Boolean getVihSidaEnseigne() { return vihSidaEnseigne; }
    public void setVihSidaEnseigne(Boolean vihSidaEnseigne) { this.vihSidaEnseigne = vihSidaEnseigne; }
    public Boolean getVihSidaProgramme() { return vihSidaProgramme; }
    public void setVihSidaProgramme(Boolean vihSidaProgramme) { this.vihSidaProgramme = vihSidaProgramme; }
    public Boolean getVihSidaDiscipline() { return vihSidaDiscipline; }
    public void setVihSidaDiscipline(Boolean vihSidaDiscipline) { this.vihSidaDiscipline = vihSidaDiscipline; }
    public Boolean getVihSidaActiveParascolaire() { return vihSidaActiveParascolaire; }
    public void setVihSidaActiveParascolaire(Boolean vihSidaActiveParascolaire) { this.vihSidaActiveParascolaire = vihSidaActiveParascolaire; }
}
