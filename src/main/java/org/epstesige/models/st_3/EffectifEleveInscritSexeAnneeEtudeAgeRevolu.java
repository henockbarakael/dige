package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_effectif_eleve_inscrit_sexe_annee_etude_age_revolu")
public class EffectifEleveInscritSexeAnneeEtudeAgeRevolu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;


    @OneToOne(cascade = CascadeType.ALL)
    @JsonIgnore
    private EffectifParAgeEtSexe effectifParAgeEtSexe;

    @OneToOne(cascade = CascadeType.ALL)
    @JsonIgnore
    private EffectifParCategorieParticuliere effectifParCategorieParticuliere;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
