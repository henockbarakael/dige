package org.epstesige.dto;

import org.epstesige.models.Province;
import org.epstesige.dto.ProvinceFullHierarchyDTO.ProvedWithSousProvedDTO;
import org.epstesige.models.Proved;
import org.epstesige.models.Territoire;

import java.util.List;
import java.util.stream.Collectors;

public class ProvinceFullHierarchyDTO {

    public ProvinceDTO province;
    public List<ProvedWithSousProvedDTO> proveds;

    public ProvinceFullHierarchyDTO(Province province) {
        this.province = new ProvinceDTO(province);
        this.proveds = province.proveds.stream()
                .map(ProvedWithSousProvedDTO::new)
                .collect(Collectors.toList());
    }

    // public static class ProvedWithTerritoiresDTO {
    // public ProvedDTO proved;
    // public List<TerritoireFullDTO> territoires;

    // public ProvedWithTerritoiresDTO(Proved proved) {
    // this.proved = new ProvedDTO(proved);
    // this.territoires = proved.territoires.stream()
    // .map(TerritoireFullDTO::new)
    // .collect(Collectors.toList());
    // }
    // }

    public static class ProvedWithSousProvedDTO {
        public ProvedDTO proved;
        public List<SousProvedDTO> sousProved; // Changed from territoires to sousProveds

        public ProvedWithSousProvedDTO(Proved proved) {
            this.proved = new ProvedDTO(proved);
            this.sousProved = proved.sousProved.stream()
                    .map(SousProvedDTO::new)
                    .collect(Collectors.toList());
        }
    }
}