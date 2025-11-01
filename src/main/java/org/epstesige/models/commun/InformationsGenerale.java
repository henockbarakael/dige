package org.epstesige.models.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.Identification;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "informations_generale")
public class InformationsGenerale {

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

    @Column(name = "nom_second_etablissement")
    private String nomSecondEtablissement;

    @Column(name = "nombre_compartiments")
    private String nombreCompartiments;

    @Column(name = "compartiments_filles")
    private String compartimentsFilles;

    @Column(name = "organisme_projet")
    private String organismeProjet;

    @Column(name = "reunions_pv")
    private String reunionsPv;

    @Column(name = "reunions_rapport")
    private String reunionsRapport;

    @Column(name = "programmes_officiels")
    private String programmesOfficiels;

    @Column(name = "copa")
    private String copa;

    @Column(name = "copa_operationnel")
    private String copaOperationnel;

    @Column(name = "nbr_femmes_dans_copa")
    private String nbrFemmesDansCopa;

    @Column(name = "nbr_femmes_dans_coge")
    private String nbrFemmesDansCoges;

    @Column(name = "coges")
    private String coges;

    @Column(name = "coges_operationnel")
    private String cogesOperationnel;

    @Column(name = "locaux_utilises")
    private String locauxUtilises;

    @Column(name = "point_eau")
    private String pointEau;

    @Column(name = "type_point_eau")
    private String typePointEau;

    @Column(name = "sources_energie")
    private String sourcesEnergie;

    @Column(name = "type_sources_energie")
    private String typeSourcesEnergie;

    @Column(name = "latrines")
    private String latrines;

    @Column(name = "cour_recreation")
    private String courRecreation;

    @Column(name = "terrain_jeux")
    private String terrainJeux;

    @Column(name = "cloture")
    private String cloture;

    @Column(name = "nature_cloture")
    private String natureCloture;

    @Column(name = "internat")
    private String internat;

    @Column(name = "etablissement_pris_en_charge_programme_refugies")
    private String etablissementPrisEnChargeProgrammeRefugies;

    @Column(name = "par_quel_organisme")
    private String parQuelOrganisme;

    @Column(name = "projet_etablissement")
    private String projetEtablissement;

    @Column(name = "prevision_budgetaire")
    private String previsionBudgetaire;

    @Column(name = "plan_action")
    private String planAction;

    @Column(name = "tableau_bord")
    private String tableauBord;

    @Column(name = "revue_performance")
    private String revuePerformance;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public String getNomSecondEtablissement() { return nomSecondEtablissement; }
    public void setNomSecondEtablissement(String nomSecondEtablissement) { this.nomSecondEtablissement = nomSecondEtablissement; }
    public String getNombreCompartiments() { return nombreCompartiments; }
    public void setNombreCompartiments(String nombreCompartiments) { this.nombreCompartiments = nombreCompartiments; }
    public String getCompartimentsFilles() { return compartimentsFilles; }
    public void setCompartimentsFilles(String compartimentsFilles) { this.compartimentsFilles = compartimentsFilles; }
    public String getOrganismeProjet() { return organismeProjet; }
    public void setOrganismeProjet(String organismeProjet) { this.organismeProjet = organismeProjet; }
    public String getReunionsPv() { return reunionsPv; }
    public void setReunionsPv(String reunionsPv) { this.reunionsPv = reunionsPv; }
    public String getReunionsRapport() { return reunionsRapport; }
    public void setReunionsRapport(String reunionsRapport) { this.reunionsRapport = reunionsRapport; }
    public String getProgrammesOfficiels() { return programmesOfficiels; }
    public void setProgrammesOfficiels(String programmesOfficiels) { this.programmesOfficiels = programmesOfficiels; }
    public String getCopa() { return copa; }
    public void setCopa(String copa) { this.copa = copa; }
    public String getCopaOperationnel() { return copaOperationnel; }
    public void setCopaOperationnel(String copaOperationnel) { this.copaOperationnel = copaOperationnel; }
    public String getNbrFemmesDansCopa() { return nbrFemmesDansCopa; }
    public void setNbrFemmesDansCopa(String nbrFemmesDansCopa) { this.nbrFemmesDansCopa = nbrFemmesDansCopa; }

    public String getNbrFemmesDansCoges() {
        return nbrFemmesDansCoges;
    }

    public void setNbrFemmesDansCoges(String nbrFemmesDansCoges) {
        this.nbrFemmesDansCoges = nbrFemmesDansCoges;
    }
    public String getCoges() { return coges; }
    public void setCoges(String coges) { this.coges = coges; }
    public String getCogesOperationnel() { return cogesOperationnel; }
    public void setCogesOperationnel(String cogesOperationnel) { this.cogesOperationnel = cogesOperationnel; }
    public String getLocauxUtilises() { return locauxUtilises; }
    public void setLocauxUtilises(String locauxUtilises) { this.locauxUtilises = locauxUtilises; }
    public String getPointEau() { return pointEau; }
    public void setPointEau(String pointEau) { this.pointEau = pointEau; }
    public String getTypePointEau() { return typePointEau; }
    public void setTypePointEau(String typePointEau) { this.typePointEau = typePointEau; }
    public String getSourcesEnergie() { return sourcesEnergie; }
    public void setSourcesEnergie(String sourcesEnergie) { this.sourcesEnergie = sourcesEnergie; }
    public String getTypeSourcesEnergie() { return typeSourcesEnergie; }
    public void setTypeSourcesEnergie(String typeSourcesEnergie) { this.typeSourcesEnergie = typeSourcesEnergie; }
    public String getLatrines() { return latrines; }
    public void setLatrines(String latrines) { this.latrines = latrines; }
    public String getCourRecreation() { return courRecreation; }
    public void setCourRecreation(String courRecreation) { this.courRecreation = courRecreation; }
    public String getTerrainJeux() { return terrainJeux; }
    public void setTerrainJeux(String terrainJeux) { this.terrainJeux = terrainJeux; }
    public String getCloture() { return cloture; }
    public void setCloture(String cloture) { this.cloture = cloture; }
    public String getNatureCloture() { return natureCloture; }
    public void setNatureCloture(String natureCloture) { this.natureCloture = natureCloture; }
    public String getInternat() { return internat; }
    public void setInternat(String internat) { this.internat = internat; }
    public String getEtablissementPrisEnChargeProgrammeRefugies() { return etablissementPrisEnChargeProgrammeRefugies; }
    public void setEtablissementPrisEnChargeProgrammeRefugies(String etablissementPrisEnChargeProgrammeRefugies) { this.etablissementPrisEnChargeProgrammeRefugies = etablissementPrisEnChargeProgrammeRefugies; }
    public String getParQuelOrganisme() { return parQuelOrganisme; }
    public void setParQuelOrganisme(String parQuelOrganisme) { this.parQuelOrganisme = parQuelOrganisme; }
    public String getProjetEtablissement() { return projetEtablissement; }
    public void setProjetEtablissement(String projetEtablissement) { this.projetEtablissement = projetEtablissement; }
    public String getPrevisionBudgetaire() { return previsionBudgetaire; }
    public void setPrevisionBudgetaire(String previsionBudgetaire) { this.previsionBudgetaire = previsionBudgetaire; }
    public String getPlanAction() { return planAction; }
    public void setPlanAction(String planAction) { this.planAction = planAction; }
    public String getTableauBord() { return tableauBord; }
    public void setTableauBord(String tableauBord) { this.tableauBord = tableauBord; }
    public String getRevuePerformance() { return revuePerformance; }
    public void setRevuePerformance(String revuePerformance) { this.revuePerformance = revuePerformance; }
    // public Identification getIdentification() {
    // return identification;
    // }

    // public void setIdentification(Identification identification) {
    // this.identification = identification;
    // }
}
