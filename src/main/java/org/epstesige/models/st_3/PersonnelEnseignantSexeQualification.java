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
@Table(name = "st3_personnel_enseignant_sexe_qualification")
public class PersonnelEnseignantSexeQualification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st_3_NombreEnseigantSecondaireH_MoinsD6")
    private Integer st3NombreEnseigantSecondaireHMoinsD6;

    @Column(name = "st_3_NombreEnseigantSecondaireF_MoinsD6")
    private Integer st3NombreEnseigantSecondaireFMoinsD6;

    @Column(name = "st_3_NombreEnseigantSecondaireH_P6")
    private Integer st3NombreEnseigantSecondaireHP6;

    @Column(name = "st_3_NombreEnseigantSecondaireF_P6")
    private Integer st3NombreEnseigantSecondaireFP6;

    @Column(name = "st_3_NombreEnseigantSecondaireH_A1")
    private Integer st3NombreEnseigantSecondaireHA1;

    @Column(name = "st_3_NombreEnseigantSecondaireF_A1")
    private Integer st3NombreEnseigantSecondaireFA1;

    @Column(name = "st_3_NombreEnseigantSecondaireH_G3")
    private Integer st3NombreEnseigantSecondaireHG3;

    @Column(name = "st_3_NombreEnseigantSecondaireF_G3")
    private Integer st3NombreEnseigantSecondaireFG3;

    @Column(name = "st_3_NombreEnseigantSecondaireH_L2")
    private Integer st3NombreEnseigantSecondaireHL2;

    @Column(name = "st_3_NombreEnseigantSecondaireF_L2")
    private Integer st3NombreEnseigantSecondaireFL2;

    @Column(name = "st_3_NombreEnseigantSecondaireH_L2A")
    private Integer st3NombreEnseigantSecondaireHL2A;

    @Column(name = "st_3_NombreEnseigantSecondaireF_L2A")
    private Integer st3NombreEnseigantSecondaireFL2A;

    @Column(name = "st_3_NombreEnseigantSecondaireH_LA")
    private Integer st3NombreEnseigantSecondaireHLA;

    @Column(name = "st_3_NombreEnseigantSecondaireF_LA")
    private Integer st3NombreEnseigantSecondaireFLA;

    @Column(name = "st_3_NombreEnseigantSecondaireH_IR")
    private Integer st3NombreEnseigantSecondaireHIR;

    @Column(name = "st_3_NombreEnseigantSecondaireF_IR")
    private Integer st3NombreEnseigantSecondaireFIR;

    @Column(name = "st_3_NombreEnseigantSecondaireH_DR")
    private Integer st3NombreEnseigantSecondaireHDR;

    @Column(name = "st_3_NombreEnseigantSecondaireF_DR")
    private Integer st3NombreEnseigantSecondaireFDR;

    @Column(name = "st_3_NombreEnseigantSecondaireH_Autres")
    private Integer st3NombreEnseigantSecondaireHAutres;

    @Column(name = "st_3_NombreEnseigantSecondaireF_Autres")
    private Integer st3NombreEnseigantSecondaireFAutres;

    @Column(name = "st_3_NombreEnseignantARetraite")
    private Integer st3NombreEnseignantARetraite;

    @Column(name = "st_3_NombreEnseignantNonPaye")
    private Integer st3NombreEnseignantNonPaye;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
