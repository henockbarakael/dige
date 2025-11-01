package org.epstesige.dto;

import org.epstesige.models.commun.ReferenceJuridique;
import org.epstesige.dto.IdentificationsDto;

public class ReferenceJuridiqueDTO {
    private Long id;
    private IdentificationsDto identification;
    private String referenceJuridique;
    private String matriculeSecope;
    private String etatEtablissement;
    private String regimeGestion;
    private String statutOccupation;

    public static ReferenceJuridiqueDTO fromEntity(ReferenceJuridique entity) {
        if (entity == null) return null;

        ReferenceJuridiqueDTO dto = new ReferenceJuridiqueDTO();
        dto.setId(entity.getId());
        dto.setReferenceJuridique(entity.getReferenceJuridique());
        dto.setMatriculeSecope(entity.getMatriculeSecope());
        dto.setEtatEtablissement(entity.getEtatEtablissement());
        dto.setRegimeGestion(entity.getRegimeGestion());
        dto.setStatutOccupation(entity.getStatutOccupation());
        // if (entity.getIdentification() != null) {
        //     dto.setIdentification(IdentificationsDto.fromEntity(entity.getIdentification()));
        // }
        return dto;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public IdentificationsDto getIdentification() {
        return identification;
    }

    public void setIdentification(IdentificationsDto identification) {
        this.identification = identification;
    }

    public String getReferenceJuridique() {
        return referenceJuridique;
    }

    public void setReferenceJuridique(String referenceJuridique) {
        this.referenceJuridique = referenceJuridique;
    }

    public String getMatriculeSecope() {
        return matriculeSecope;
    }

    public void setMatriculeSecope(String matriculeSecope) {
        this.matriculeSecope = matriculeSecope;
    }

    public String getEtatEtablissement() {
        return etatEtablissement;
    }

    public void setEtatEtablissement(String etatEtablissement) {
        this.etatEtablissement = etatEtablissement;
    }

    public String getRegimeGestion() {
        return regimeGestion;
    }

    public void setRegimeGestion(String regimeGestion) {
        this.regimeGestion = regimeGestion;
    }

    public String getStatutOccupation() {
        return statutOccupation;
    }

    public void setStatutOccupation(String statutOccupation) {
        this.statutOccupation = statutOccupation;
    }
}
