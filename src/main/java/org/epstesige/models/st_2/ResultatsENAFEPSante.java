package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_resultats_enaf_epsante")
public class ResultatsENAFEPSante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st2_effectif_eleves_inscrit_g")
    private Integer effectifElevesInscritG;

    @Column(name = "st2_effectif_eleves_inscrit_f")
    private Integer effectifElevesInscritF;

    @Column(name = "st2_effectif_eleves_present_g")
    private Integer effectifElevesPresentG;

    @Column(name = "st2_effectif_eleves_present_f")
    private Integer effectifElevesPresentF;

    @Column(name = "st2_total_admis_g_reussie_test")
    private Integer totalAdmisGReussieTest;

    @Column(name = "st2_total_admis_f_reussie_test")
    private Integer totalAdmisFReussieTest;

    @Column(name = "st2_effectif_eleves_admis_francais_g")
    private Integer effectifElevesAdmisFrancaisG;

    @Column(name = "st2_effectif_eleves_admis_francais_f")
    private Integer effectifElevesAdmisFrancaisF;

    @Column(name = "st2_effectif_eleves_admis_maths_g")
    private Integer effectifElevesAdmisMathsG;

    @Column(name = "st2_effectif_eleves_admis_maths_f")
    private Integer effectifElevesAdmisMathsF;

    @Column(name = "st2_nombre_total_eleves_1")
    private Integer nombreTotalEleves1;

    @Column(name = "st2_nombre_total_eleves_2")
    private Integer nombreTotalEleves2;

    @Column(name = "st2_nombre_total_eleves_3")
    private Integer nombreTotalEleves3;

    @Column(name = "st2_nombre_total_eleves_4")
    private Integer nombreTotalEleves4;

    @Column(name = "st2_nombre_total_eleves_5")
    private Integer nombreTotalEleves5;

    @Column(name = "st2_nombre_total_eleves_6")
    private Integer nombreTotalEleves6;

    @Column(name = "st2_nombre_absences_eleves_1")
    private Integer nombreAbsencesEleves1;

    @Column(name = "st2_nombre_absences_eleves_2")
    private Integer nombreAbsencesEleves2;

    @Column(name = "st2_nombre_absences_eleves_3")
    private Integer nombreAbsencesEleves3;

    @Column(name = "st2_nombre_absences_eleves_4")
    private Integer nombreAbsencesEleves4;

    @Column(name = "st2_nombre_absences_eleves_5")
    private Integer nombreAbsencesEleves5;

    @Column(name = "st2_nombre_absences_eleves_6")
    private Integer nombreAbsencesEleves6;

    @Column(name = "st2_nombre_jours_ouvrables_1")
    private Integer nombreJoursOuvrables1;

    @Column(name = "st2_nombre_jours_ouvrables_2")
    private Integer nombreJoursOuvrables2;

    @Column(name = "st2_nombre_jours_ouvrables_3")
    private Integer nombreJoursOuvrables3;

    @Column(name = "st2_nombre_jours_ouvrables_4")
    private Integer nombreJoursOuvrables4;

    @Column(name = "st2_nombre_jours_ouvrables_5")
    private Integer nombreJoursOuvrables5;

    @Column(name = "st2_nombre_jours_ouvrables_6")
    private Integer nombreJoursOuvrables6;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_1")
    private Integer nombreElevesBeneficiantsVisiteMedicales1;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_2")
    private Integer nombreElevesBeneficiantsVisiteMedicales2;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_3")
    private Integer nombreElevesBeneficiantsVisiteMedicales3;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_4")
    private Integer nombreElevesBeneficiantsVisiteMedicales4;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_5")
    private Integer nombreElevesBeneficiantsVisiteMedicales5;

    @Column(name = "st2_nombre_eleves_beneficiants_visite_medicales_6")
    private Integer nombreElevesBeneficiantsVisiteMedicales6;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_1")
    private Integer nombreElevesBeneficiantsDeparasitage1;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_2")
    private Integer nombreElevesBeneficiantsDeparasitage2;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_3")
    private Integer nombreElevesBeneficiantsDeparasitage3;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_4")
    private Integer nombreElevesBeneficiantsDeparasitage4;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_5")
    private Integer nombreElevesBeneficiantsDeparasitage5;

    @Column(name = "st2_nombre_eleves_beneficiants_deparasitage_6")
    private Integer nombreElevesBeneficiantsDeparasitage6;

    @Column(name = "st2_taux_reussite_enafep")
    private Double tauxReussite;

    @Column(name = "st2_taux_abandon")
    private Double tauxAbandon;

    // Getters et Setters
     public FormSt getFormSt() { return formSt; }
     public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
