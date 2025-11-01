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
@Table(name = "st3_reseaux_environnement")
public class ReseauxEnvironnement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st3_participation_rep")
    private Boolean st3ParticipationRep;

    @Column(name = "st3_reseaux_locaux_directeurs")
    private Boolean st3ReseauxLocauxDirecteurs;

    @Column(name = "st3_chef_participe_rld")
    private Boolean st3ChefParticipeRld;

    @Column(name = "st3_dispose_arbres")
    private Boolean st3DisposeArbres;

    @Column(name = "st3_nombre_arbres_plantes")
    private Integer st3NombreArbresPlantes;

    @Column(name = "st3_nombre_enseignant_formes_sur_administration_1_soin")
    private Integer st3NombreEnseignantFormesSurAdministration1Soin;

    @Column(name = "st3_coins_dechets")
    private Boolean st3CoinsDechets;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
