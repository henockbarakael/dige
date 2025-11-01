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
@Table(name = "st3_resultat_examen_etat")
public class ResultatExamenEtat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "NomDuFiliere")
    private String nomDuFiliere;

    @Column(name = "ElevesInscritsG")
    private Integer elevesInscritsG;

    @Column(name = "ElevesInscritsF")
    private Integer elevesInscritsF;

    @Column(name = "ElevesPresentesG")
    private Integer elevesPresentesG;

    @Column(name = "ElevesPresentesF")
    private Integer elevesPresentesF;

    @Column(name = "equipement")
    private Integer equipement;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    
}
