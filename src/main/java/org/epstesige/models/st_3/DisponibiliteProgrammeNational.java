package org.epstesige.models.st_3;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Etablissement;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "st3_disponibilite_programme_national")
public class DisponibiliteProgrammeNational {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "NomDuFiliere")
    private String nomDuFiliere;

    @Column(name = "EstDisponibiliteDansLeProgrammeNational")
    private Boolean estDisponibiliteDansLeProgrammeNational;

    @Column(name = "TypeDeProgrammeNational")
    private String typeDeProgrammeNational;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    
}
