package org.epstesige.dto;

import java.time.LocalDateTime;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class FullFormResponse {
    @JsonIgnore
    private FormSt form;

    private InformationsGenerale informationsGenerales;
    private ReferenceJuridique referenceJuridique;
    private LocalisationAdministrative localisationAdministrative;
    private LocalisationScolaire localisationScolaire;
    private ReglementVigueur reglementVigueur;
    private SanteSexuelleReproductive santeSexuelle;
    private VihSida vihSida;
    private Violences violences;
    private StatistiqueEnseignantsForme statistiquesEnseignants;
    private EducationEnvironnementale educationEnvironnementale;
    private SensibilisationContreAbus sensibilisationAbus;
    private InformationRelativePersonnel infoPersonnel;
    private CelluleOrientationFormation celluleOrientation;
    private PersonnelEnseignant personnel;
    private InventaireBanc inventaireBanc;

    // --- Getters & Setters ---
    public FormSt getForm() { return form; }
    public void setForm(FormSt form) { this.form = form; }

    public InformationsGenerale getInformationsGenerales() { return informationsGenerales; }
    public void setInformationsGenerales(InformationsGenerale informationsGenerales) { this.informationsGenerales = informationsGenerales; }

    public ReferenceJuridique getReferenceJuridique() { return referenceJuridique; }
    public void setReferenceJuridique(ReferenceJuridique referenceJuridique) { this.referenceJuridique = referenceJuridique; }

    public LocalisationAdministrative getLocalisationAdministrative() { return localisationAdministrative; }
    public void setLocalisationAdministrative(LocalisationAdministrative localisationAdministrative) { this.localisationAdministrative = localisationAdministrative; }

    public LocalisationScolaire getLocalisationScolaire() { return localisationScolaire; }
    public void setLocalisationScolaire(LocalisationScolaire localisationScolaire) { this.localisationScolaire = localisationScolaire; }

    public ReglementVigueur getReglementVigueur() { return reglementVigueur; }
    public void setReglementVigueur(ReglementVigueur reglementVigueur) { this.reglementVigueur = reglementVigueur; }

    public SanteSexuelleReproductive getSanteSexuelle() { return santeSexuelle; }
    public void setSanteSexuelle(SanteSexuelleReproductive santeSexuelle) { this.santeSexuelle = santeSexuelle; }

    public VihSida getVihSida() { return vihSida; }
    public void setVihSida(VihSida vihSida) { this.vihSida = vihSida; }

    public Violences getViolences() { return violences; }
    public void setViolences(Violences violences) { this.violences = violences; }

    public StatistiqueEnseignantsForme getStatistiquesEnseignants() { return statistiquesEnseignants; }
    public void setStatistiquesEnseignants(StatistiqueEnseignantsForme statistiquesEnseignants) { this.statistiquesEnseignants = statistiquesEnseignants; }

    public EducationEnvironnementale getEducationEnvironnementale() { return educationEnvironnementale; }
    public void setEducationEnvironnementale(EducationEnvironnementale educationEnvironnementale) { this.educationEnvironnementale = educationEnvironnementale; }

    public SensibilisationContreAbus getSensibilisationAbus() { return sensibilisationAbus; }
    public void setSensibilisationAbus(SensibilisationContreAbus sensibilisationAbus) { this.sensibilisationAbus = sensibilisationAbus; }

    public InformationRelativePersonnel getInfoPersonnel() { return infoPersonnel; }
    public void setInfoPersonnel(InformationRelativePersonnel infoPersonnel) { this.infoPersonnel = infoPersonnel; }

    public CelluleOrientationFormation getCelluleOrientation() { return celluleOrientation; }
    public void setCelluleOrientation(CelluleOrientationFormation celluleOrientation) { this.celluleOrientation = celluleOrientation; }

    public PersonnelEnseignant getPersonnel() { return personnel; }
    public void setPersonnel(PersonnelEnseignant personnel) { this.personnel = personnel; }

    public InventaireBanc getInventaireBanc() {
        return inventaireBanc;
    }

    public void setInventaireBanc(InventaireBanc inventaireBanc) {
        this.inventaireBanc = inventaireBanc;
    }

    public static class FormMetadata {
        private Long id;
        private String type;
        private String date;
        private String nomEtab;
        private Long etablissement_id;
        private Long idUtilisateur;
        private Long idannee;
        private Long sousProvedId;
        private Long provedId;
        private Long provinceId;
        private boolean validated;
        private Long validatedBy;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        // Getters et Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getNomEtab() {
            return nomEtab;
        }

        public void setNomEtab(String nomEtab) {
            this.nomEtab = nomEtab;
        }

        public Long getEtablissementId() {
            return etablissement_id;
        }

        public void setEtablissementId(Long etablissement_id) {
            this.etablissement_id = etablissement_id;
        }

        public Long getIdUtilisateur() {
            return idUtilisateur;
        }

        public void setIdUtilisateur(Long idUtilisateur) {
            this.idUtilisateur = idUtilisateur;
        }

        public Long getIdannee() {
            return idannee;
        }

        public void setIdannee(Long idannee) {
            this.idannee = idannee;
        }

        public Long getSousProvedId() {
            return sousProvedId;
        }

        public void setSousProvedId(Long sousProvedId) {
            this.sousProvedId = sousProvedId;
        }

        public Long getProvedId() {
            return provedId;
        }

        public void setProvedId(Long provedId) {
            this.provedId = provedId;
        }

        public Long getProvinceId() {
            return provinceId;
        }

        public void setProvinceId(Long provinceId) {
            this.provinceId = provinceId;
        }

        public boolean isValidated() {
            return validated;
        }

        public void setValidated(boolean validated) {
            this.validated = validated;
        }

        public Long getValidatedBy() {
            return validatedBy;
        }

        public void setValidatedBy(Long validatedBy) {
            this.validatedBy = validatedBy;
        }

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }

        public LocalDateTime getUpdatedAt() {
            return updatedAt;
        }

        public void setUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
        }
    }

}
