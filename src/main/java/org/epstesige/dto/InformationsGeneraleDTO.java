package org.epstesige.dto;


import org.epstesige.models.commun.InformationsGenerale;


public class InformationsGeneraleDTO {
    private Long id;
    private IdentificationsDto identification;
    private String nomSecondEtablissement;
    private String nombreCompartiments;
    private String compartimentsFilles;
    private String organismeProjet;
    private String reunionsPv;
    private String reunionsRapport;
    private String programmesOfficiels;
    private String copa;
    private String copaOperationnel;
    private String nbrFemmesDansCopa;
    private String nbrFemmesDansCoges;
    private String coges;
    private String cogesOperationnel;
    private String locauxUtilises;
    private String pointEau;
    private String typePointEau;
    private String sourcesEnergie;
    private String typeSourcesEnergie;
    private String latrines;
    private String courRecreation;
    private String terrainJeux;
    private String cloture;
    private String natureCloture;
    private String internat;
    private String etablissementPrisEnChargeProgrammeRefugies;
    private String parQuelOrganisme;
    private String projetEtablissement;
    private String previsionBudgetaire;
    private String planAction;
    private String tableauBord;
    private String revuePerformance;

    public static InformationsGeneraleDTO fromEntity(InformationsGenerale entity) {
        if (entity == null) return null;

        InformationsGeneraleDTO dto = new InformationsGeneraleDTO();
        dto.setId(entity.getId());
        // if (entity.getIdentification() != null) {
        //     dto.setIdentification(IdentificationsDto.fromEntity(entity.getIdentification()));
        // }
        dto.setNomSecondEtablissement(entity.getNomSecondEtablissement());
        dto.setNombreCompartiments(entity.getNombreCompartiments());
        dto.setCompartimentsFilles(entity.getCompartimentsFilles());
        dto.setOrganismeProjet(entity.getOrganismeProjet());
        dto.setReunionsPv(entity.getReunionsPv());
        dto.setReunionsRapport(entity.getReunionsRapport());
        dto.setProgrammesOfficiels(entity.getProgrammesOfficiels());
        dto.setCopa(entity.getCopa());
        dto.setCopaOperationnel(entity.getCopaOperationnel());
        dto.setNbrFemmesDansCopa(entity.getNbrFemmesDansCopa());
        dto.setNbrFemmesDansCoges(entity.getNbrFemmesDansCoges());
        dto.setCoges(entity.getCoges());
        dto.setCogesOperationnel(entity.getCogesOperationnel());
        dto.setLocauxUtilises(entity.getLocauxUtilises());
        dto.setPointEau(entity.getPointEau());
        dto.setTypePointEau(entity.getTypePointEau());
        dto.setSourcesEnergie(entity.getSourcesEnergie());
        dto.setTypeSourcesEnergie(entity.getTypeSourcesEnergie());
        dto.setLatrines(entity.getLatrines());
        dto.setCourRecreation(entity.getCourRecreation());
        dto.setTerrainJeux(entity.getTerrainJeux());
        dto.setCloture(entity.getCloture());
        dto.setNatureCloture(entity.getNatureCloture());
        dto.setInternat(entity.getInternat());
        dto.setEtablissementPrisEnChargeProgrammeRefugies(entity.getEtablissementPrisEnChargeProgrammeRefugies());
        dto.setParQuelOrganisme(entity.getParQuelOrganisme());
        dto.setProjetEtablissement(entity.getProjetEtablissement());
        dto.setPrevisionBudgetaire(entity.getPrevisionBudgetaire());
        dto.setPlanAction(entity.getPlanAction());
        dto.setTableauBord(entity.getTableauBord());
        dto.setRevuePerformance(entity.getRevuePerformance());

        return dto;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public IdentificationsDto getIdentification() { return identification; }
    public void setIdentification(IdentificationsDto identification) { this.identification = identification; }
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
}
