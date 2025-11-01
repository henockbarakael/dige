package org.epstesige.dto;

import java.time.LocalDateTime;

import org.epstesige.models.Province;

public class ProvinceDTO {
    public Long id;
    public Long userId;
    public String libelle;
    public String chefLieu;
    public String slug;
    public LocalDateTime createdAt;
    public boolean isDeleted;

    public ProvinceDTO(Province province) {
        this.id = province.id;
        this.userId = province.userId;
        this.libelle = province.libelle;
        this.chefLieu = province.chefLieu;
        this.slug = province.slug;
        this.createdAt = province.createdAt;
        this.isDeleted = province.isDeleted;
    }
}