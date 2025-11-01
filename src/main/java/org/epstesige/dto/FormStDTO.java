package org.epstesige.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.*;

public class FormStDTO {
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
    
    // Nested DTOs for related entities
    private InformationsGeneraleDTO informationsGenerale;
    private LocalisationAdministrativeDTO localisationAdministrative;
    private LocalisationScolaireDTO localisationScolaire;
    private ReferenceJuridiqueDTO referenceJuridique;
    private ReglementVigueurDTO reglementVigueur;
    private EtablissementDto etablissement;

    // Static factory method to create DTO from entity
    public static FormStDTO fromEntity(FormSt form) {
        if (form == null) {
            return null;
        }

        FormStDTO dto = new FormStDTO();
        dto.setId(form.getId());
        dto.setType(form.getType());
        dto.setDate(form.getDate());
        dto.setNomEtab(form.getNomEtab());
        dto.setEtablissementId(form.getEtablissementId());
        dto.setIdUtilisateur(form.getIdUtilisateur());
        dto.setIdannee(form.getIdannee());
        dto.setSousProvedId(form.getSousProvedId());
        dto.setProvedId(form.getProvedId());
        dto.setProvinceId(form.getProvinceId());
        dto.setValidated(form.isValidated());
        dto.setValidatedBy(form.getValidatedBy());
        dto.setCreatedAt(form.getCreatedAt());
        dto.setUpdatedAt(form.getUpdatedAt());

        // Convert nested entities to DTOs
        if (form.getInformationsGenerale() != null) {
            dto.setInformationsGenerale(InformationsGeneraleDTO.fromEntity(form.getInformationsGenerale()));
        }
        if (form.getLocalisationAdministrative() != null) {
            dto.setLocalisationAdministrative(LocalisationAdministrativeDTO.fromEntity(form.getLocalisationAdministrative()));
        }
        if (form.getLocalisationScolaire() != null) {
            dto.setLocalisationScolaire(LocalisationScolaireDTO.fromEntity(form.getLocalisationScolaire()));
        }
        if (form.getReferenceJuridique() != null) {
            dto.setReferenceJuridique(ReferenceJuridiqueDTO.fromEntity(form.getReferenceJuridique()));
        }
        if (form.getReglementVigueur() != null) {
            dto.setReglementVigueur(ReglementVigueurDTO.fromEntity(form.getReglementVigueur()));
        }
        if (form.getEtablissement() != null) {
            dto.setEtablissement(EtablissementDto.fromEntity(form.getEtablissement()));
        }

        return dto;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getNomEtab() { return nomEtab; }
    public void setNomEtab(String nomEtab) { this.nomEtab = nomEtab; }

    public Long getEtablissementId() {
        return etablissement_id;
    }

    public void setEtablissementId(Long etablissement_id) {
        this.etablissement_id = etablissement_id;
    }
    public Long getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(Long idUtilisateur) { this.idUtilisateur = idUtilisateur; }
    public Long getIdannee() { return idannee; }
    public void setIdannee(Long idannee) { this.idannee = idannee; }
    public Long getSousProvedId() { return sousProvedId; }
    public void setSousProvedId(Long sousProvedId) { this.sousProvedId = sousProvedId; }
    public Long getProvedId() { return provedId; }
    public void setProvedId(Long provedId) { this.provedId = provedId; }
    public Long getProvinceId() { return provinceId; }
    public void setProvinceId(Long provinceId) { this.provinceId = provinceId; }
    public boolean isValidated() { return validated; }
    public void setValidated(boolean validated) { this.validated = validated; }
    public Long getValidatedBy() { return validatedBy; }
    public void setValidatedBy(Long validatedBy) { this.validatedBy = validatedBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public InformationsGeneraleDTO getInformationsGenerale() { return informationsGenerale; }
    public void setInformationsGenerale(InformationsGeneraleDTO informationsGenerale) { this.informationsGenerale = informationsGenerale; }
    public LocalisationAdministrativeDTO getLocalisationAdministrative() { return localisationAdministrative; }
    public void setLocalisationAdministrative(LocalisationAdministrativeDTO localisationAdministrative) { this.localisationAdministrative = localisationAdministrative; }
    public LocalisationScolaireDTO getLocalisationScolaire() { return localisationScolaire; }
    public void setLocalisationScolaire(LocalisationScolaireDTO localisationScolaire) { this.localisationScolaire = localisationScolaire; }
    public ReferenceJuridiqueDTO getReferenceJuridique() { return referenceJuridique; }
    public void setReferenceJuridique(ReferenceJuridiqueDTO referenceJuridique) { this.referenceJuridique = referenceJuridique; }
    public ReglementVigueurDTO getReglementVigueur() { return reglementVigueur; }
    public void setReglementVigueur(ReglementVigueurDTO reglementVigueur) { this.reglementVigueur = reglementVigueur; }
    public EtablissementDto getEtablissement() { return etablissement; }
    public void setEtablissement(EtablissementDto etablissement) { this.etablissement = etablissement; }
}