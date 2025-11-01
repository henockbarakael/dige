package org.epstesige.dto;

import java.time.LocalDateTime;

import org.epstesige.models.Territoire;
import org.epstesige.models.Proved;
import org.epstesige.models.Province;

public class TerritoireFullDTO {
    public Long id;
    public Long fkProvedId;
    public Long fkProvinceId;
    public String libelle;
    public String slug;
    public LocalDateTime createdAt;
    public ProvedDTO proved;
    public ProvinceDTO province;

    public TerritoireFullDTO(Territoire territoire) {
        this.id = territoire.id;
        this.fkProvedId = territoire.fkProvedId;
        this.fkProvinceId = territoire.fkProvinceId;
        this.libelle = territoire.libelle;
        this.slug = territoire.slug;
        this.createdAt = territoire.createdAt;
        this.proved = new ProvedDTO(territoire.proved);
        this.province = new ProvinceDTO(territoire.province);
    }
}