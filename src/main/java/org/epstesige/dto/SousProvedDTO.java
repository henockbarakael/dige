package org.epstesige.dto;

import org.epstesige.models.SousProved;
import java.time.LocalDateTime;

public class SousProvedDTO {
    public Long id;
    public String libelle;
    public String lieuImplantation;
    public String slug;
    public LocalDateTime createdAt;

    public SousProvedDTO(SousProved sp) {
        this.id = sp.id;
        this.libelle = sp.libelle;
        this.lieuImplantation = sp.lieuImplantation;
        this.slug = sp.slug;
        this.createdAt = sp.createdAt;
    }
}