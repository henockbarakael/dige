package org.epstesige.dto;

import org.epstesige.models.Territoire;
import java.util.Set;
import java.util.stream.Collectors;

public class TerritoireDTO {
    public Long id;
    public String libelle;
    public Set<SousProvedDTO> sousProveds;

    public TerritoireDTO(Territoire t) {
        this.id = t.id;
        this.libelle = t.libelle;

        // Sous-proveds triés A→Z et ordre préservé (LinkedHashSet)
        this.sousProveds = t.sousProveds.stream()
                .sorted((a, b) -> ProvinceFullDTO.FR_COLLATOR
                        .compare(a.libelle == null ? "" : a.libelle.trim(), b.libelle == null ? "" : b.libelle.trim()))
                .map(SousProvedDTO::new)
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));
    }
}
