package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_etat_des_locaux_specifiques")
public class EtatDesLocauxSpecifiques {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "locaux_activite_paille_feuillage_bon")
    private String locauxActivitePailleFeuillageBon;

    @Column(name = "locaux_activite_paille_feuillage_mauvais")
    private String locauxActivitePailleFeuillageMauvais;

    @Column(name = "locaux_activite_entole_bon")
    private String locauxActiviteEntoleBon;

    @Column(name = "locaux_activite_entole_mauvais")
    private String locauxActiviteEntoleMauvais;

    @Column(name = "locaux_salle_jeux_sport_paille_feuillage_bon")
    private String locauxSalleJeuxSportPailleFeuillageBon;

    @Column(name = "locaux_salle_jeux_sport_paille_feuillage_mauvais")
    private String locauxSalleJeuxSportPailleFeuillageMauvais;

    @Column(name = "locaux_salle_jeux_sport_entole_bon")
    private String locauxSalleJeuxSportEntoleBon;

    @Column(name = "locaux_salle_jeux_sport_entole_mauvais")
    private String locauxSalleJeuxSportEntoleMauvais;

    @Column(name = "locaux_salle_repos_paille_feuillage_bon")
    private String locauxSalleReposPailleFeuillageBon;

    @Column(name = "locaux_salle_repos_paille_feuillage_mauvais")
    private String locauxSalleReposPailleFeuillageMauvais;

    @Column(name = "locaux_salle_repos_entole_bon")
    private String locauxSalleReposEntoleBon;

    @Column(name = "locaux_salle_repos_entole_mauvais")
    private String locauxSalleReposEntoleMauvais;

    @Column(name = "locaux_salle_attente_paille_feuillage_bon")
    private String locauxSalleAttentePailleFeuillageBon;

    @Column(name = "locaux_salle_attente_paille_feuillage_mauvais")
    private String locauxSalleAttentePailleFeuillageMauvais;

    @Column(name = "locaux_bureau_paille_feuillage_bon")
    private String locauxBureauPailleFeuillageBon;

    @Column(name = "locaux_bureau_paille_feuillage_mauvais")
    private String locauxBureauPailleFeuillageMauvais;

    @Column(name = "locaux_bureau_entole_bon")
    private String locauxBureauEntoleBon;

    @Column(name = "locaux_bureau_entole_mauvais")
    private String locauxBureauEntoleMauvais;

    @Column(name = "locaux_magasin_paille_feuillage_bon")
    private String locauxMagasinPailleFeuillageBon;

    @Column(name = "locaux_magasin_paille_feuillage_mauvais")
    private String locauxMagasinPailleFeuillageMauvais;

    @Column(name = "locaux_magasin_entole_bon")
    private String locauxMagasinEntoleBon;

    @Column(name = "locaux_magasin_entole_mauvais")
    private String locauxMagasinEntoleMauvais;

    // Getters et Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
