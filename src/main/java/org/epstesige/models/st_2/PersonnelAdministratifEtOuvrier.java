package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_personnel_administratif_et_ouvrier")
public class PersonnelAdministratifEtOuvrier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "admin_moin_d4_directeur_h")
    private String adminMoinD4DirecteurH;

    @Column(name = "admin_moin_d4_directeur_f")
    private String adminMoinD4DirecteurF;

    @Column(name = "admin_moin_d4_directeur_adjoint_h")
    private String adminMoinD4DirecteurAdjointH;

    @Column(name = "admin_moin_d4_directeur_adjoint_f")
    private String adminMoinD4DirecteurAdjointF;

    @Column(name = "admin_moin_d4_surnumeraire_h")
    private String adminMoinD4SurnumeraireH;

    @Column(name = "admin_moin_d4_surnumeraire_f")
    private String adminMoinD4SurnumeraireF;

    @Column(name = "admin_moin_d4_surveillant_h")
    private String adminMoinD4SurveillantH;

    @Column(name = "admin_moin_d4_surveillant_f")
    private String adminMoinD4SurveillantF;

    @Column(name = "admin_moin_d4_ouvrier_autre_h")
    private String adminMoinD4OuvrierAutreH;

    @Column(name = "admin_moin_d4_ouvrier_autre_f")
    private String adminMoinD4OuvrierAutreF;

    @Column(name = "admin_d4_directeur_h")
    private String adminD4DirecteurH;

    @Column(name = "admin_d4_directeur_f")
    private String adminD4DirecteurF;

    @Column(name = "admin_d4_directeur_adjoint_h")
    private String adminD4DirecteurAdjointH;

    @Column(name = "admin_d4_directeur_adjoint_f")
    private String adminD4DirecteurAdjointF;

    @Column(name = "admin_d4_surnumeraire_h")
    private String adminD4SurnumeraireH;

    @Column(name = "admin_d4_surnumeraire_f")
    private String adminD4SurnumeraireF;

    @Column(name = "admin_d4_surveillant_h")
    private String adminD4SurveillantH;

    @Column(name = "admin_d4_surveillant_f")
    private String adminD4SurveillantF;

    @Column(name = "admin_d4_ouvrier_autre_h")
    private String adminD4OuvrierAutreH;

    @Column(name = "admin_d4_ouvrier_autre_f")
    private String adminD4OuvrierAutreF;

    @Column(name = "admin_p6_directeur_h")
    private String adminP6DirecteurH;

    @Column(name = "admin_p6_directeur_f")
    private String adminP6DirecteurF;

    @Column(name = "admin_p6_directeur_adjoint_h")
    private String adminP6DirecteurAdjointH;

    @Column(name = "admin_p6_directeur_adjoint_f")
    private String adminP6DirecteurAdjointF;

    @Column(name = "admin_p6_surnumeraire_h")
    private String adminP6SurnumeraireH;

    @Column(name = "admin_p6_surnumeraire_f")
    private String adminP6SurnumeraireF;

    @Column(name = "admin_p6_surveillant_h")
    private String adminP6SurveillantH;

    @Column(name = "admin_p6_surveillant_f")
    private String adminP6SurveillantF;

    @Column(name = "admin_p6_ouvrier_autre_h")
    private String adminP6OuvrierAutreH;

    @Column(name = "admin_p6_ouvrier_autre_f")
    private String adminP6OuvrierAutreF;

    @Column(name = "admin_d6_directeur_h")
    private String adminD6DirecteurH;

    @Column(name = "admin_d6_directeur_f")
    private String adminD6DirecteurF;

    @Column(name = "admin_d6_directeur_adjoint_h")
    private String adminD6DirecteurAdjointH;

    @Column(name = "admin_d6_directeur_adjoint_f")
    private String adminD6DirecteurAdjointF;

    @Column(name = "admin_d6_surnumeraire_h")
    private String adminD6SurnumeraireH;

    @Column(name = "admin_d6_surnumeraire_f")
    private String adminD6SurnumeraireF;

    @Column(name = "admin_d6_surveillant_h")
    private String adminD6SurveillantH;

    @Column(name = "admin_d6_surveillant_f")
    private String adminD6SurveillantF;

    @Column(name = "admin_d6_ouvrier_autre_h")
    private String adminD6OuvrierAutreH;

    @Column(name = "admin_d6_ouvrier_autre_f")
    private String adminD6OuvrierAutreF;

    @Column(name = "admin_autres_directeur_h")
    private String adminAutresDirecteurH;

    @Column(name = "admin_autres_directeur_f")
    private String adminAutresDirecteurF;

    @Column(name = "admin_autres_directeur_adjoint_h")
    private String adminAutresDirecteurAdjointH;

    @Column(name = "admin_autres_directeur_adjoint_f")
    private String adminAutresDirecteurAdjointF;

    @Column(name = "admin_autres_surnumeraire_h")
    private String adminAutresSurnumeraireH;

    @Column(name = "admin_autres_surnumeraire_f")
    private String adminAutresSurnumeraireF;

    @Column(name = "admin_autres_surveillant_h")
    private String adminAutresSurveillantH;

    @Column(name = "admin_autres_surveillant_f")
    private String adminAutresSurveillantF;

    @Column(name = "admin_autres_ouvrier_autre_h")
    private String adminAutresOuvrierAutreH;

    @Column(name = "admin_autres_ouvrier_autre_f")
    private String adminAutresOuvrierAutreF;

    // Getters et Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
