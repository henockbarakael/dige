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
@Table(name = "st3_repartition_temps_formation")
public class RepartitionTempsFormation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "NomFiliere")
    private String nomFiliere;

    @Column(name = "NombreHeureFormationTheorique")
    private Integer nombreHeureFormationTheorique;

    @Column(name = "NombreHeureFormationPratique")
    private Integer nombreHeureFormationPratique;

    @Column(name = "NombreHeureFormationStage")
    private Integer nombreHeureFormationStage;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

}
