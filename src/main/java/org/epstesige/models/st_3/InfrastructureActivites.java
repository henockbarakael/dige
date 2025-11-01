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
@Table(name = "st3_infrastructure_activites")
public class InfrastructureActivites {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st3_activites_parascolaires")
    private Boolean st3ActivitesParascolaires;

    @Column(name = "st3_unite_pedagogique")
    private Boolean st3UnitePedagogique;

    @Column(name = "st3_gouvernement_eleves")
    private Boolean st3GouvernementEleves;

    @Column(name = "st3_pv_reunions")
    private String st3PvReunions;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
