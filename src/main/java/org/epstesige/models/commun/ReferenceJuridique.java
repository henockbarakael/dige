package org.epstesige.models.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.Identification;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "reference_juridique")
public class ReferenceJuridique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    // @ManyToOne
    // @JoinColumn(name = "identification_id", nullable = true)
    // private Identification identification;

    @Column(name = "reference_juridique")
    private String referenceJuridique;

    @Column(name = "matricule_secope")
    private String matriculeSecope;

    @Column(name = "etat_etablissement")
    private String etatEtablissement;

    @Column(name = "regime_gestion")
    private String regimeGestion;

    @Column(name = "statut_occupation")
    private String statutOccupation;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }

    public Long getId() {
        return id;
    }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public String getReferenceJuridique() { return referenceJuridique; }
    public void setReferenceJuridique(String referenceJuridique) { this.referenceJuridique = referenceJuridique; }
    public String getMatriculeSecope() { return matriculeSecope; }
    public void setMatriculeSecope(String matriculeSecope) { this.matriculeSecope = matriculeSecope; }
    public String getEtatEtablissement() { return etatEtablissement; }
    public void setEtatEtablissement(String etatEtablissement) { this.etatEtablissement = etatEtablissement; }
    public String getRegimeGestion() { return regimeGestion; }
    public void setRegimeGestion(String regimeGestion) { this.regimeGestion = regimeGestion; }
    public String getStatutOccupation() { return statutOccupation; }
    public void setStatutOccupation(String statutOccupation) { this.statutOccupation = statutOccupation; }
    // public Identification getIdentification() {
    // return identification;
    // }

    // public void setIdentification(Identification identification) {
    // this.identification = identification;
    // }
}