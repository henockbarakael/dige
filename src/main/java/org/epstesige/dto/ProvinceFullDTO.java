package org.epstesige.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.LocalDateTime;
import java.text.Collator;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.epstesige.models.Proved;
import org.epstesige.models.Province;

@JsonPropertyOrder({
  "provinceId","userId","provinceName","provinceChefLieu","slug","provinceCreation","isDeleted","provedList"
})
public class ProvinceFullDTO {

    // --- Tri FR insensible aux accents/casse ---
    public static final Collator FR_COLLATOR = Collator.getInstance(Locale.FRENCH);
    static { FR_COLLATOR.setStrength(Collator.PRIMARY); }

    private static final Comparator<String> BY_LABEL =
        (a, b) -> FR_COLLATOR.compare(a == null ? "" : a.trim(), b == null ? "" : b.trim());

    @JsonProperty("provinceId")
    public Long id;

    @JsonProperty("userId")
    public Long userId;

    @JsonProperty("provinceName")
    public String libelle;

    @JsonProperty("provinceChefLieu")
    public String chefLieu;

    @JsonProperty("slug")
    public String slug;

    @JsonProperty("provinceCreation")
    public LocalDateTime createdAt;

    @JsonProperty("isDeleted")
    public Boolean isDeleted;

    @JsonProperty("provedList")
    public List<ProvedFullDTO> proveds;

    public ProvinceFullDTO(Province p) {
        this.id = p.id;
        this.userId = p.userId;
        this.libelle = p.libelle;
        this.chefLieu = p.chefLieu;
        this.slug = p.slug;
        this.createdAt = p.createdAt;
        this.isDeleted = p.isDeleted;

        // Proveds triés A→Z
        this.proveds = p.proveds.stream()
            .sorted(Comparator.comparing(pr -> pr.libelle, BY_LABEL))
            .map(ProvedFullDTO::new)
            .collect(Collectors.toList());
    }

    @JsonPropertyOrder({ "provedId","provedName","territoires","sous_proveds" })
    public static class ProvedFullDTO {
        @JsonProperty("provedId")
        public Long id;

        @JsonProperty("provedName")
        public String libelle;

        @JsonProperty("territoires")
        public List<TerritoireDTO> territoires;

        @JsonProperty("sous_proveds")
        public List<SousProvedDTO> sousProved;

        public ProvedFullDTO(Proved pr) {
            this.id = pr.id;
            this.libelle = pr.libelle;

            // Territoires triés A→Z
            this.territoires = pr.territoires.stream()
                .sorted(Comparator.comparing(t -> t.libelle, ProvinceFullDTO.BY_LABEL))
                .map(TerritoireDTO::new)
                .collect(Collectors.toList());

            // Option 2 anti-doublons : seulement ceux SANS territoire, triés A→Z
            this.sousProved = pr.sousProved.stream()
                .filter(sp -> sp.territoire == null)
                .sorted(Comparator.comparing(sp -> sp.libelle, ProvinceFullDTO.BY_LABEL))
                .map(SousProvedDTO::new)
                .collect(Collectors.toList());
        }
    }
}
