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
@Table(name = "st3_resultat_jury_national")
public class ResultatJuryNational {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "NomFiliere")
    private String nomFiliere;

    @Column(name = "NombreParticipantsG")
    private Integer nombreParticipantsG;

    @Column(name = "NombreParticipantsF")
    private Integer nombreParticipantsF;

    @Column(name = "NombreReussitesG")
    private Integer nombreReussitesG;

    @Column(name = "NombreReussitesF")
    private Integer nombreReussitesF;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

}
