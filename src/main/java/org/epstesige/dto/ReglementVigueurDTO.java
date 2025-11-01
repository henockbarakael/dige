package org.epstesige.dto;

import org.epstesige.models.commun.ReglementVigueur;

public class ReglementVigueurDTO {
    private Long id;
    private Boolean reglementSecuritePhysique;
    private Boolean reglementDiscrimination;
    private Boolean reglementHarcelement;

    public static ReglementVigueurDTO fromEntity(ReglementVigueur entity) {
        if (entity == null) return null;

        ReglementVigueurDTO dto = new ReglementVigueurDTO();
        dto.setId(entity.getId());
        dto.setReglementSecuritePhysique(entity.getReglementSecuritePhysique());
        dto.setReglementDiscrimination(entity.getReglementDiscrimination());
        dto.setReglementHarcelement(entity.getReglementHarcelement());
        return dto;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getReglementSecuritePhysique() {
        return reglementSecuritePhysique;
    }

    public void setReglementSecuritePhysique(Boolean reglementSecuritePhysique) {
        this.reglementSecuritePhysique = reglementSecuritePhysique;
    }

    public Boolean getReglementDiscrimination() {
        return reglementDiscrimination;
    }

    public void setReglementDiscrimination(Boolean reglementDiscrimination) {
        this.reglementDiscrimination = reglementDiscrimination;
    }

    public Boolean getReglementHarcelement() {
        return reglementHarcelement;
    }

    public void setReglementHarcelement(Boolean reglementHarcelement) {
        this.reglementHarcelement = reglementHarcelement;
    }
}
