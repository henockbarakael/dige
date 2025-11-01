package org.epstesige.dto;

import org.epstesige.models.Proved;
import java.util.List;
import java.util.stream.Collectors;

public class ProvedWithSousProvedsDTO {
    public ProvedDTO proved;
    public List<SousProvedDTO> sousProved;
    public List<TerritoireDTO> territoires;

    public ProvedWithSousProvedsDTO(Proved proved) {
        this.proved = new ProvedDTO(proved);
        this.sousProved = proved.sousProved.stream()
                .map(SousProvedDTO::new)
                .collect(Collectors.toList());
        this.territoires = proved.territoires.stream()
                .map(TerritoireDTO::new)
                .collect(Collectors.toList());
    }
}