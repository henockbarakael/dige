package org.epstesige.dto;


import org.epstesige.models.commun.LocalisationAdministrative;

public class LocalisationAdministrativeDTO {
    private Long id;
    private IdentificationsDto identification;
    private String annee;
    // Include all other fields from LocalisationAdministrative
    
    public static LocalisationAdministrativeDTO fromEntity(LocalisationAdministrative entity) {
        if (entity == null) return null;
        
        LocalisationAdministrativeDTO dto = new LocalisationAdministrativeDTO();
        dto.setId(entity.getId());
        // if (entity.getIdentification() != null) {
        //     dto.setIdentification(IdentificationsDto.fromEntity(entity.getIdentification()));
        // }
        dto.setAnnee(entity.getAnnee());
        // Set all other fields
        return dto;
    }
    
    // Getters and setters

    // Getters and setters
   public Long getId() {
        return id;
    }
    public void setId(Long id) { this.id = id; }

    public String getAnnee() {
        return annee;
    }

        public IdentificationsDto getIdentification() {
        return identification;
    }

    public void setIdentification(IdentificationsDto identification) {
        this.identification = identification;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }
}