package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "sensibilisation_contre_abus")
public class SensibilisationContreAbus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "sensibilisation_abus_enseigne")
    private Boolean sensibilisationAbusEnseigne;

    @Column(name = "sensibilisation_abus_programme")
    private Boolean sensibilisationAbusProgramme;

    @Column(name = "sensibilisation_abus_discipline")
    private Boolean sensibilisationAbusDiscipline;

    @Column(name = "sensibilisation_abus_parascolaire")
    private Boolean sensibilisationAbusParascolaire;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Boolean getSensibilisationAbusEnseigne() { return sensibilisationAbusEnseigne; }
    public void setSensibilisationAbusEnseigne(Boolean sensibilisationAbusEnseigne) { this.sensibilisationAbusEnseigne = sensibilisationAbusEnseigne; }
    public Boolean getSensibilisationAbusProgramme() { return sensibilisationAbusProgramme; }
    public void setSensibilisationAbusProgramme(Boolean sensibilisationAbusProgramme) { this.sensibilisationAbusProgramme = sensibilisationAbusProgramme; }
    public Boolean getSensibilisationAbusDiscipline() { return sensibilisationAbusDiscipline; }
    public void setSensibilisationAbusDiscipline(Boolean sensibilisationAbusDiscipline) { this.sensibilisationAbusDiscipline = sensibilisationAbusDiscipline; }
    public Boolean getSensibilisationAbusParascolaire() { return sensibilisationAbusParascolaire; }
    public void setSensibilisationAbusParascolaire(Boolean sensibilisationAbusParascolaire) { this.sensibilisationAbusParascolaire = sensibilisationAbusParascolaire; }
}
