package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_environnement_et_developpement")
public class EnvironnementEtDeveloppement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st2_activites_parascolaires")
    private String activitesParascolaires;

    @Column(name = "st2_unite_pedagogique")
    private String unitePedagogique;

    @Column(name = "st2_gouvernement_eleves")
    private String gouvernementEleves;

    @Column(name = "st2_pv_eleves")
    private String pvEleves;

    @Column(name = "st2_manuel_procedure")
    private String manuelProcedure;

    @Column(name = "st2_plan_communication")
    private String planCommunication;

    @Column(name = "st2_participation_rep")
    private String participationRep;

    @Column(name = "st2_reseaux_locaux_directeurs")
    private String reseauxLocauxDirecteurs;

    @Column(name = "st2_etablissement_locaux_directeurs_rld")
    private String etablissementLocauxDirecteursRld;

    @Column(name = "st2_dispose_arbres")
    private String disposeArbres;

    @Column(name = "st2_nombre_arbres_plantes")
    private String nombreArbresPlantes;

    @Column(name = "st2_enseignants_formes_premiers_soins")
    private String enseignantsFormesPremiersSoins;

    @Column(name = "st2_coins_dechets")
    private String coinsDechets;

    @Column(name = "st2_femmes_enseignantes_recrutees")
    private String femmesEnseignantesRecrutees;

    @Column(name = "st2_enseignants_formes_genre")
    private String enseignantsFormesGenre;

    // Getters et Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
