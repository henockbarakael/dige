package org.epstesige.dto;

import org.epstesige.models.Proved;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ProvedDTO {
    public Long id;
    public String libelle;
    public List<TerritoireDTO> territoires;
    public List<SousProvedDTO> sousProved; // Ajouté

    public ProvedDTO(Proved pr) {
        this.id = pr.id;
        this.libelle = pr.libelle;
        this.territoires = pr.territoires.stream()
                .map(TerritoireDTO::new)
                .collect(Collectors.toList());
        this.sousProved = pr.sousProved.stream()
                .map(SousProvedDTO::new)
                .collect(Collectors.toList());
    }
}