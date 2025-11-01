package org.epstesige.dto;

import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.dto.IdentificationsDto;

public class LocalisationScolaireDTO {
    private Long id;
    private IdentificationsDto identification;
    private String latitude;
    private String longitude;
    private String altitude;
    private String centreRegroupement;
    private String milieu;

    public static LocalisationScolaireDTO fromEntity(LocalisationScolaire entity) {
        if (entity == null) return null;

        LocalisationScolaireDTO dto = new LocalisationScolaireDTO();
        dto.setId(entity.getId());
        dto.setLatitude(entity.getLatitude());
        dto.setLongitude(entity.getLongitude());
        dto.setAltitude(entity.getAltitude());
        dto.setCentreRegroupement(entity.getCentreRegroupement());
        dto.setMilieu(entity.getMilieu());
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

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getAltitude() {
        return altitude;
    }

    public void setAltitude(String altitude) {
        this.altitude = altitude;
    }

    public String getCentreRegroupement() {
        return centreRegroupement;
    }

    public void setCentreRegroupement(String centreRegroupement) {
        this.centreRegroupement = centreRegroupement;
    }

    public String getMilieu() {
        return milieu;
    }

    public void setMilieu(String milieu) {
        this.milieu = milieu;
    }
}
