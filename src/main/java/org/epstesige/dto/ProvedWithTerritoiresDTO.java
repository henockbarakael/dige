package org.epstesige.dto;

import java.util.ArrayList;
import java.util.List;

import org.epstesige.models.Proved;
import org.epstesige.models.Territoire;

public class ProvedWithTerritoiresDTO {
    public ProvedDTO proved;
    public List<TerritoireDTO> territoires = new ArrayList<>();

    public ProvedWithTerritoiresDTO(Proved proved) {
        this.proved = new ProvedDTO(proved);
        for (Territoire territoire : proved.territoires) {
            this.territoires.add(new TerritoireDTO(territoire));
        }
    }
}
