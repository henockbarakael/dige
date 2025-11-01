package org.epstesige.models.st_1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_locaux")
@Getter
@Setter
public class Locaux {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    private FormSt formSt;

    @Column(name = "salle_activites_dur_bon")
    private String salleActivitesDurBon;

    @Column(name = "salle_activites_dur_mauvais")
    private String salleActivitesDurMauvais;

    @Column(name = "salle_activites_semidur_bon")
    private String salleActivitesSemidurBon;

    @Column(name = "salle_activites_semidur_mauvais")
    private String salleActivitesSemidurMauvais;

    @Column(name = "salle_activites_terre_bon")
    private String salleActivitesTerreBon;

    @Column(name = "salle_activites_terre_mauvais")
    private String salleActivitesTerreMauvais;

    @Column(name = "salle_activites_paille_bon")
    private String salleActivitesPailleBon;

    @Column(name = "salle_activites_paille_mauvais")
    private String salleActivitesPailleMauvais;

    @Column(name = "salle_activites_detruits")
    private String salleActivitesDetruits;

    @Column(name = "salle_repos_dur_bon")
    private String salleReposDurBon;

    @Column(name = "salle_repos_dur_mauvais")
    private String salleReposDurMauvais;

    @Column(name = "salle_repos_semidur_bon")
    private String salleReposSemidurBon;

    @Column(name = "salle_repos_semidur_mauvais")
    private String salleReposSemidurMauvais;

    @Column(name = "salle_repos_terre_bon")
    private String salleReposTerreBon;

    @Column(name = "salle_repos_terre_mauvais")
    private String salleReposTerreMauvais;

    @Column(name = "salle_repos_paille_bon")
    private String salleReposPailleBon;

    @Column(name = "salle_repos_paille_mauvais")
    private String salleReposPailleMauvais;

    @Column(name = "salle_jeux_dur_bon")
    private String salleJeuxDurBon;

    @Column(name = "salle_jeux_dur_mauvais")
    private String salleJeuxDurMauvais;

    @Column(name = "salle_jeux_semidur_bon")
    private String salleJeuxSemidurBon;

    @Column(name = "salle_jeux_semidur_mauvais")
    private String salleJeuxSemidurMauvais;

    @Column(name = "salle_jeux_terre_bon")
    private String salleJeuxTerreBon;

    @Column(name = "salle_jeux_terre_mauvais")
    private String salleJeuxTerreMauvais;

    @Column(name = "salle_jeux_paille_bon")
    private String salleJeuxPailleBon;

    @Column(name = "salle_jeux_paille_mauvais")
    private String salleJeuxPailleMauvais;

    @Column(name = "salle_attente_dur_bon")
    private String salleAttenteDurBon;

    @Column(name = "salle_attente_dur_mauvais")
    private String salleAttenteDurMauvais;

    @Column(name = "salle_attente_semidur_bon")
    private String salleAttenteSemidurBon;

    @Column(name = "salle_attente_semidur_mauvais")
    private String salleAttenteSemidurMauvais;

    @Column(name = "salle_attente_terre_bon")
    private String salleAttenteTerreBon;

    @Column(name = "salle_attente_terre_mauvais")
    private String salleAttenteTerreMauvais;

    @Column(name = "salle_attente_paille_bon")
    private String salleAttentePailleBon;

    @Column(name = "salle_attente_paille_mauvais")
    private String salleAttentePailleMauvais;

    @Column(name = "bureau_dur_bon")
    private String bureauDurBon;

    @Column(name = "bureau_dur_mauvais")
    private String bureauDurMauvais;

    @Column(name = "bureau_semidur_bon")
    private String bureauSemidurBon;

    @Column(name = "bureau_semidur_mauvais")
    private String bureauSemidurMauvais;

    @Column(name = "bureau_terre_bon")
    private String bureauTerreBon;

    @Column(name = "bureau_terre_mauvais")
    private String bureauTerreMauvais;

    @Column(name = "bureau_paille_bon")
    private String bureauPailleBon;

    @Column(name = "bureau_paille_mauvais")
    private String bureauPailleMauvais;

    @Column(name = "magasin_dur_bon")
    private String magasinDurBon;

    @Column(name = "magasin_dur_mauvais")
    private String magasinDurMauvais;

    @Column(name = "magasin_semidur_bon")
    private String magasinSemidurBon;

    @Column(name = "magasin_semidur_mauvais")
    private String magasinSemidurMauvais;

    @Column(name = "magasin_terre_bon")
    private String magasinTerreBon;

    @Column(name = "magasin_terre_mauvais")
    private String magasinTerreMauvais;

    @Column(name = "magasin_paille_bon")
    private String magasinPailleBon;

    @Column(name = "magasin_paille_mauvais")
    private String magasinPailleMauvais;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
