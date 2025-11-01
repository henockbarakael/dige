package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "reglement_vigueur")
public class ReglementVigueur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    @Column(name = "reglement_securite_physique")
    private Boolean reglementSecuritePhysique;

    @Column(name = "reglement_discrimination")
    private Boolean reglementDiscrimination;

    @Column(name = "reglement_harcelement")
    private Boolean reglementHarcelement;

    // Getters and Setters
    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }

    public FormSt getFormSt() {
        return formSt;
    }

        public Boolean getReglementSecuritePhysique() {
        return reglementSecuritePhysique;
    }

    public void setReglementSecuritePhysique(Boolean reglementSecuritePhysique) {
        this.reglementSecuritePhysique = reglementSecuritePhysique;
    }

    public Boolean getReglementDiscrimination() {
        return reglementDiscrimination;
    }

    public void setReglementDiscrimination(Boolean reglementDiscrimination) {
        this.reglementDiscrimination = reglementDiscrimination;
    }

    public Boolean getReglementHarcelement() {
        return reglementHarcelement;
    }

    public Long getId() {
        return id;
    }

    public void setReglementHarcelement(Boolean reglementHarcelement) {
        this.reglementHarcelement = reglementHarcelement;
    }
}
