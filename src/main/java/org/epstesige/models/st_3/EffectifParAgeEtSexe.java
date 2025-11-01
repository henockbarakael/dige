package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Getter
@Setter
@Table(name = "st3_effectif_par_age_sexe")
public class EffectifParAgeEtSexe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    // 7ème année
    @JsonProperty("EffectifEleves7G_Moins12")
    @Column(name = "effectifEleves7GMoins12")
    private Integer effectifEleves7GMoins12;

    @JsonProperty("EffectifEleves7F_Moins12")
    @Column(name = "effectifEleves7FMoins12")
    private Integer effectifEleves7FMoins12;

    @JsonProperty("EffectifEleves7G_12")
    @Column(name = "effectifEleves7G12")
    private Integer effectifEleves7G12;

    @JsonProperty("EffectifEleves7F_12")
    @Column(name = "effectifEleves7F12")
    private Integer effectifEleves7F12;

    @JsonProperty("EffectifEleves7G_13")
    @Column(name = "effectifEleves7G13")
    private Integer effectifEleves7G13;

    @JsonProperty("EffectifEleves7F_13")
    @Column(name = "effectifEleves7F13")
    private Integer effectifEleves7F13;

    @JsonProperty("EffectifEleves7G_14")
    @Column(name = "effectifEleves7G14")
    private Integer effectifEleves7G14;

    @JsonProperty("EffectifEleves7F_14")
    @Column(name = "effectifEleves7F14")
    private Integer effectifEleves7F14;

    @JsonProperty("EffectifEleves7G_15")
    @Column(name = "effectifEleves7G15")
    private Integer effectifEleves7G15;

    @JsonProperty("EffectifEleves7F_15")
    @Column(name = "effectifEleves7F15")
    private Integer effectifEleves7F15;

    @JsonProperty("EffectifEleves7G_16")
    @Column(name = "effectifEleves7G16")
    private Integer effectifEleves7G16;

    @JsonProperty("EffectifEleves7F_16")
    @Column(name = "effectifEleves7F16")
    private Integer effectifEleves7F16;

    @JsonProperty("EffectifEleves7G_17")
    @Column(name = "effectifEleves7G17")
    private Integer effectifEleves7G17;

    @JsonProperty("EffectifEleves7F_17")
    @Column(name = "effectifEleves7F17")
    private Integer effectifEleves7F17;

    @JsonProperty("EffectifEleves7G_Plus17")
    @Column(name = "effectifEleves7GPlus17")
    private Integer effectifEleves7GPlus17;

    @JsonProperty("EffectifEleves7F_Plus17")
    @Column(name = "effectifEleves7FPlus17")
    private Integer effectifEleves7FPlus17;

    // 8ème année
    @JsonProperty("EffectifEleves8G_Moins12")
    @Column(name = "effectifEleves8GMoins12")
    private Integer effectifEleves8GMoins12;

    @JsonProperty("EffectifEleves8F_Moins12")
    @Column(name = "effectifEleves8FMoins12")
    private Integer effectifEleves8FMoins12;

    @JsonProperty("EffectifEleves8G_12")
    @Column(name = "effectifEleves8G12")
    private Integer effectifEleves8G12;

    @JsonProperty("EffectifEleves8F_12")
    @Column(name = "effectifEleves8F12")
    private Integer effectifEleves8F12;

    @JsonProperty("EffectifEleves8G_13")
    @Column(name = "effectifEleves8G13")
    private Integer effectifEleves8G13;

    @JsonProperty("EffectifEleves8F_13")
    @Column(name = "effectifEleves8F13")
    private Integer effectifEleves8F13;

    @JsonProperty("EffectifEleves8G_14")
    @Column(name = "effectifEleves8G14")
    private Integer effectifEleves8G14;

    @JsonProperty("EffectifEleves8F_14")
    @Column(name = "effectifEleves8F14")
    private Integer effectifEleves8F14;

    @JsonProperty("EffectifEleves8G_15")
    @Column(name = "effectifEleves8G15")
    private Integer effectifEleves8G15;

    @JsonProperty("EffectifEleves8F_15")
    @Column(name = "effectifEleves8F15")
    private Integer effectifEleves8F15;

    @JsonProperty("EffectifEleves8G_16")
    @Column(name = "effectifEleves8G16")
    private Integer effectifEleves8G16;

    @JsonProperty("EffectifEleves8F_16")
    @Column(name = "effectifEleves8F16")
    private Integer effectifEleves8F16;

    @JsonProperty("EffectifEleves8G_17")
    @Column(name = "effectifEleves8G17")
    private Integer effectifEleves8G17;

    @JsonProperty("EffectifEleves8F_17")
    @Column(name = "effectifEleves8F17")
    private Integer effectifEleves8F17;

    @JsonProperty("EffectifEleves8G_Plus17")
    @Column(name = "effectifEleves8GPlus17")
    private Integer effectifEleves8GPlus17;

    @JsonProperty("EffectifEleves8F_Plus17")
    @Column(name = "effectifEleves8FPlus17")
    private Integer effectifEleves8FPlus17;

    // 1ère H
    @JsonProperty("EffectifEleves1HG_Moins12")
    @Column(name = "effectifEleves1HGMoins12")
    private Integer effectifEleves1HGMoins12;

    @JsonProperty("EffectifEleves1HF_Moins12")
    @Column(name = "effectifEleves1HFMoins12")
    private Integer effectifEleves1HFMoins12;

    @JsonProperty("EffectifEleves1HG_12")
    @Column(name = "effectifEleves1HG12")
    private Integer effectifEleves1HG12;

    @JsonProperty("EffectifEleves1HF_12")
    @Column(name = "effectifEleves1HF12")
    private Integer effectifEleves1HF12;

    @JsonProperty("EffectifEleves1HG_13")
    @Column(name = "effectifEleves1HG13")
    private Integer effectifEleves1HG13;

    @JsonProperty("EffectifEleves1HF_13")
    @Column(name = "effectifEleves1HF13")
    private Integer effectifEleves1HF13;

    @JsonProperty("EffectifEleves1HG_14")
    @Column(name = "effectifEleves1HG14")
    private Integer effectifEleves1HG14;

    @JsonProperty("EffectifEleves1HF_14")
    @Column(name = "effectifEleves1HF14")
    private Integer effectifEleves1HF14;

    @JsonProperty("EffectifEleves1HG_15")
    @Column(name = "effectifEleves1HG15")
    private Integer effectifEleves1HG15;

    @JsonProperty("EffectifEleves1HF_15")
    @Column(name = "effectifEleves1HF15")
    private Integer effectifEleves1HF15;

    @JsonProperty("EffectifEleves1HG_16")
    @Column(name = "effectifEleves1HG16")
    private Integer effectifEleves1HG16;

    @JsonProperty("EffectifEleves1HF_16")
    @Column(name = "effectifEleves1HF16")
    private Integer effectifEleves1HF16;

    @JsonProperty("EffectifEleves1HG_17")
    @Column(name = "effectifEleves1HG17")
    private Integer effectifEleves1HG17;

    @JsonProperty("EffectifEleves1HF_17")
    @Column(name = "effectifEleves1HF17")
    private Integer effectifEleves1HF17;

    @JsonProperty("EffectifEleves1HG_Plus17")
    @Column(name = "effectifEleves1HGPlus17")
    private Integer effectifEleves1HGPlus17;

    @JsonProperty("EffectifEleves1HF_Plus17")
    @Column(name = "effectifEleves1HFPlus17")
    private Integer effectifEleves1HFPlus17;

    // 2ème H
    @JsonProperty("EffectifEleves2HG_Moins12")
    @Column(name = "effectifEleves2HGMoins12")
    private Integer effectifEleves2HGMoins12;

    @JsonProperty("EffectifEleves2HF_Moins12")
    @Column(name = "effectifEleves2HFMoins12")
    private Integer effectifEleves2HFMoins12;

    @JsonProperty("EffectifEleves2HG_12")
    @Column(name = "effectifEleves2HG12")
    private Integer effectifEleves2HG12;

    @JsonProperty("EffectifEleves2HF_12")
    @Column(name = "effectifEleves2HF12")
    private Integer effectifEleves2HF12;

    @JsonProperty("EffectifEleves2HG_13")
    @Column(name = "effectifEleves2HG13")
    private Integer effectifEleves2HG13;

    @JsonProperty("EffectifEleves2HF_13")
    @Column(name = "effectifEleves2HF13")
    private Integer effectifEleves2HF13;

    @JsonProperty("EffectifEleves2HG_14")
    @Column(name = "effectifEleves2HG14")
    private Integer effectifEleves2HG14;

    @JsonProperty("EffectifEleves2HF_14")
    @Column(name = "effectifEleves2HF14")
    private Integer effectifEleves2HF14;

    @JsonProperty("EffectifEleves2HG_15")
    @Column(name = "effectifEleves2HG15")
    private Integer effectifEleves2HG15;

    @JsonProperty("EffectifEleves2HF_15")
    @Column(name = "effectifEleves2HF15")
    private Integer effectifEleves2HF15;

    @JsonProperty("EffectifEleves2HG_16")
    @Column(name = "effectifEleves2HG16")
    private Integer effectifEleves2HG16;

    @JsonProperty("EffectifEleves2HF_16")
    @Column(name = "effectifEleves2HF16")
    private Integer effectifEleves2HF16;

    @JsonProperty("EffectifEleves2HG_17")
    @Column(name = "effectifEleves2HG17")
    private Integer effectifEleves2HG17;

    @JsonProperty("EffectifEleves2HF_17")
    @Column(name = "effectifEleves2HF17")
    private Integer effectifEleves2HF17;

    @JsonProperty("EffectifEleves2HG_Plus17")
    @Column(name = "effectifEleves2HGPlus17")
    private Integer effectifEleves2HGPlus17;

    @JsonProperty("EffectifEleves2HF_Plus17")
    @Column(name = "effectifEleves2HFPlus17")
    private Integer effectifEleves2HFPlus17;

    // 3ème H
    @JsonProperty("EffectifEleves3HG_Moins12")
    @Column(name = "effectifEleves3HGMoins12")
    private Integer effectifEleves3HGMoins12;

    @JsonProperty("EffectifEleves3HF_Moins12")
    @Column(name = "effectifEleves3HFMoins12")
    private Integer effectifEleves3HFMoins12;

    @JsonProperty("EffectifEleves3HG_12")
    @Column(name = "effectifEleves3HG12")
    private Integer effectifEleves3HG12;

    @JsonProperty("EffectifEleves3HF_12")
    @Column(name = "effectifEleves3HF12")
    private Integer effectifEleves3HF12;

    @JsonProperty("EffectifEleves3HG_13")
    @Column(name = "effectifEleves3HG13")
    private Integer effectifEleves3HG13;

    @JsonProperty("EffectifEleves3HF_13")
    @Column(name = "effectifEleves3HF13")
    private Integer effectifEleves3HF13;

    @JsonProperty("EffectifEleves3HG_14")
    @Column(name = "effectifEleves3HG14")
    private Integer effectifEleves3HG14;

    @JsonProperty("EffectifEleves3HF_14")
    @Column(name = "effectifEleves3HF14")
    private Integer effectifEleves3HF14;

    @JsonProperty("EffectifEleves3HG_15")
    @Column(name = "effectifEleves3HG15")
    private Integer effectifEleves3HG15;

    @JsonProperty("EffectifEleves3HF_15")
    @Column(name = "effectifEleves3HF15")
    private Integer effectifEleves3HF15;

    @JsonProperty("EffectifEleves3HG_16")
    @Column(name = "effectifEleves3HG16")
    private Integer effectifEleves3HG16;

    @JsonProperty("EffectifEleves3HF_16")
    @Column(name = "effectifEleves3HF16")
    private Integer effectifEleves3HF16;

    @JsonProperty("EffectifEleves3HG_17")
    @Column(name = "effectifEleves3HG17")
    private Integer effectifEleves3HG17;

    @JsonProperty("EffectifEleves3HF_17")
    @Column(name = "effectifEleves3HF17")
    private Integer effectifEleves3HF17;

    @JsonProperty("EffectifEleves3HG_Plus17")
    @Column(name = "effectifEleves3HGPlus17")
    private Integer effectifEleves3HGPlus17;

    @JsonProperty("EffectifEleves3HF_Plus17")
    @Column(name = "effectifEleves3HFPlus17")
    private Integer effectifEleves3HFPlus17;

    // 4ème H
    @JsonProperty("EffectifEleves4HG_Moins12")
    @Column(name = "effectifEleves4HGMoins12")
    private Integer effectifEleves4HGMoins12;

    @JsonProperty("EffectifEleves4HF_Moins12")
    @Column(name = "effectifEleves4HFMoins12")
    private Integer effectifEleves4HFMoins12;

    @JsonProperty("EffectifEleves4HG_12")
    @Column(name = "effectifEleves4HG12")
    private Integer effectifEleves4HG12;

    @JsonProperty("EffectifEleves4HF_12")
    @Column(name = "effectifEleves4HF12")
    private Integer effectifEleves4HF12;

    @JsonProperty("EffectifEleves4HG_13")
    @Column(name = "effectifEleves4HG13")
    private Integer effectifEleves4HG13;

    @JsonProperty("EffectifEleves4HF_13")
    @Column(name = "effectifEleves4HF13")
    private Integer effectifEleves4HF13;

    @JsonProperty("EffectifEleves4HG_14")
    @Column(name = "effectifEleves4HG14")
    private Integer effectifEleves4HG14;

    @JsonProperty("EffectifEleves4HF_14")
    @Column(name = "effectifEleves4HF14")
    private Integer effectifEleves4HF14;

    @JsonProperty("EffectifEleves4HG_15")
    @Column(name = "effectifEleves4HG15")
    private Integer effectifEleves4HG15;

    @JsonProperty("EffectifEleves4HF_15")
    @Column(name = "effectifEleves4HF15")
    private Integer effectifEleves4HF15;

    @JsonProperty("EffectifEleves4HG_16")
    @Column(name = "effectifEleves4HG16")
    private Integer effectifEleves4HG16;

    @JsonProperty("EffectifEleves4HF_16")
    @Column(name = "effectifEleves4HF16")
    private Integer effectifEleves4HF16;

    @JsonProperty("EffectifEleves4HG_17")
    @Column(name = "effectifEleves4HG17")
    private Integer effectifEleves4HG17;

    @JsonProperty("EffectifEleves4HF_17")
    @Column(name = "effectifEleves4HF17")
    private Integer effectifEleves4HF17;

    @JsonProperty("EffectifEleves4HG_Plus17")
    @Column(name = "effectifEleves4HGPlus17")
    private Integer effectifEleves4HGPlus17;

    @JsonProperty("EffectifEleves4HF_Plus17")
    @Column(name = "effectifEleves4HFPlus17")
    private Integer effectifEleves4HFPlus17;

    public FormSt getFormSt() {
        return formSt;
    }

    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }
}
