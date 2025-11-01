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
@Table(name = "st3_effectif_par_categorie_particuliere")
public class EffectifParCategorieParticuliere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    // 7ème année
    @JsonProperty("EffectifEleves7G_Redoublons")
    @Column(name = "effectifEleves7GRedoublons")
    private Integer effectifEleves7GRedoublons;

    @JsonProperty("EffectifEleves7F_Redoublons")
    @Column(name = "effectifEleves7FRedoublons")
    private Integer effectifEleves7FRedoublons;

    @JsonProperty("EffectifEleves7G_Autochtone")
    @Column(name = "effectifEleves7GAutochtone")
    private Integer effectifEleves7GAutochtone;

    @JsonProperty("EffectifEleves7F_Autochtone")
    @Column(name = "effectifEleves7FAutochtone")
    private Integer effectifEleves7FAutochtone;

    @JsonProperty("EffectifEleves7G_Orphelins")
    @Column(name = "effectifEleves7GOrphelins")
    private Integer effectifEleves7GOrphelins;

    @JsonProperty("EffectifEleves7F_Orphelins")
    @Column(name = "effectifEleves7FOrphelins")
    private Integer effectifEleves7FOrphelins;

    @JsonProperty("EffectifEleves7G_Internat")
    @Column(name = "effectifEleves7GInternat")
    private Integer effectifEleves7GInternat;

    @JsonProperty("EffectifEleves7F_Internat")
    @Column(name = "effectifEleves7FInternat")
    private Integer effectifEleves7FInternat;

    @JsonProperty("EffectifEleves7G_Etrangers")
    @Column(name = "effectifEleves7GEtrangers")
    private Integer effectifEleves7GEtrangers;

    @JsonProperty("EffectifEleves7F_Etrangers")
    @Column(name = "effectifEleves7FEtrangers")
    private Integer effectifEleves7FEtrangers;

    @JsonProperty("EffectifEleves7G_Refugies")
    @Column(name = "effectifEleves7GRefugies")
    private Integer effectifEleves7GRefugies;

    @JsonProperty("EffectifEleves7F_Refugies")
    @Column(name = "effectifEleves7FRefugies")
    private Integer effectifEleves7FRefugies;

    @JsonProperty("EffectifEleves7G_DeplacesInternes")
    @Column(name = "effectifEleves7GDeplacesInternes")
    private Integer effectifEleves7GDeplacesInternes;

    @JsonProperty("EffectifEleves7F_DeplacesInternes")
    @Column(name = "effectifEleves7FDeplacesInternes")
    private Integer effectifEleves7FDeplacesInternes;

    @JsonProperty("EffectifEleves7G_DeplacesExternes")
    @Column(name = "effectifEleves7GDeplacesExternes")
    private Integer effectifEleves7GDeplacesExternes;

    @JsonProperty("EffectifEleves7F_DeplacesExternes")
    @Column(name = "effectifEleves7FDeplacesExternes")
    private Integer effectifEleves7FDeplacesExternes;

    @JsonProperty("EffectifEleves7G_ReIntegrant")
    @Column(name = "effectifEleves7GReIntegrant")
    private Integer effectifEleves7GReIntegrant;

    @JsonProperty("EffectifEleves7F_ReIntegrant")
    @Column(name = "effectifEleves7FReIntegrant")
    private Integer effectifEleves7FReIntegrant;

    @JsonProperty("EffectifEleves7G_AvecHandicap")
    @Column(name = "effectifEleves7GAvecHandicap")
    private Integer effectifEleves7GAvecHandicap;

    @JsonProperty("EffectifEleves7F_AvecHandicap")
    @Column(name = "effectifEleves7FAvecHandicap")
    private Integer effectifEleves7FAvecHandicap;

    // 8ème année
    @JsonProperty("EffectifEleves8G_Redoublons")
    @Column(name = "effectifEleves8GRedoublons")
    private Integer effectifEleves8GRedoublons;

    @JsonProperty("EffectifEleves8F_Redoublons")
    @Column(name = "effectifEleves8FRedoublons")
    private Integer effectifEleves8FRedoublons;

    @JsonProperty("EffectifEleves8G_Autochtone")
    @Column(name = "effectifEleves8GAutochtone")
    private Integer effectifEleves8GAutochtone;

    @JsonProperty("EffectifEleves8F_Autochtone")
    @Column(name = "effectifEleves8FAutochtone")
    private Integer effectifEleves8FAutochtone;

    @JsonProperty("EffectifEleves8G_Orphelins")
    @Column(name = "effectifEleves8GOrphelins")
    private Integer effectifEleves8GOrphelins;

    @JsonProperty("EffectifEleves8F_Orphelins")
    @Column(name = "effectifEleves8FOrphelins")
    private Integer effectifEleves8FOrphelins;

    @JsonProperty("EffectifEleves8G_Internat")
    @Column(name = "effectifEleves8GInternat")
    private Integer effectifEleves8GInternat;

    @JsonProperty("EffectifEleves8F_Internat")
    @Column(name = "effectifEleves8FInternat")
    private Integer effectifEleves8FInternat;

    @JsonProperty("EffectifEleves8G_Etrangers")
    @Column(name = "effectifEleves8GEtrangers")
    private Integer effectifEleves8GEtrangers;

    @JsonProperty("EffectifEleves8F_Etrangers")
    @Column(name = "effectifEleves8FEtrangers")
    private Integer effectifEleves8FEtrangers;

    @JsonProperty("EffectifEleves8G_Refugies")
    @Column(name = "effectifEleves8GRefugies")
    private Integer effectifEleves8GRefugies;

    @JsonProperty("EffectifEleves8F_Refugies")
    @Column(name = "effectifEleves8FRefugies")
    private Integer effectifEleves8FRefugies;

    @JsonProperty("EffectifEleves8G_DeplacesInternes")
    @Column(name = "effectifEleves8GDeplacesInternes")
    private Integer effectifEleves8GDeplacesInternes;

    @JsonProperty("EffectifEleves8F_DeplacesInternes")
    @Column(name = "effectifEleves8FDeplacesInternes")
    private Integer effectifEleves8FDeplacesInternes;

    @JsonProperty("EffectifEleves8G_DeplacesExternes")
    @Column(name = "effectifEleves8GDeplacesExternes")
    private Integer effectifEleves8GDeplacesExternes;

    @JsonProperty("EffectifEleves8F_DeplacesExternes")
    @Column(name = "effectifEleves8FDeplacesExternes")
    private Integer effectifEleves8FDeplacesExternes;

    @JsonProperty("EffectifEleves8G_ReIntegrant")
    @Column(name = "effectifEleves8GReIntegrant")
    private Integer effectifEleves8GReIntegrant;

    @JsonProperty("EffectifEleves8F_ReIntegrant")
    @Column(name = "effectifEleves8FReIntegrant")
    private Integer effectifEleves8FReIntegrant;

    @JsonProperty("EffectifEleves8G_AvecHandicap")
    @Column(name = "effectifEleves8GAvecHandicap")
    private Integer effectifEleves8GAvecHandicap;

    @JsonProperty("EffectifEleves8F_AvecHandicap")
    @Column(name = "effectifEleves8FAvecHandicap")
    private Integer effectifEleves8FAvecHandicap;

    // 1ère H
    @JsonProperty("EffectifEleves1HG_Redoublons")
    @Column(name = "effectifEleves1HGRedoublons")
    private Integer effectifEleves1HGRedoublons;

    @JsonProperty("EffectifEleves1HF_Redoublons")
    @Column(name = "effectifEleves1HFRedoublons")
    private Integer effectifEleves1HFRedoublons;

    @JsonProperty("EffectifEleves1HG_Autochtone")
    @Column(name = "effectifEleves1HGAutochtone")
    private Integer effectifEleves1HGAutochtone;

    @JsonProperty("EffectifEleves1HF_Autochtone")
    @Column(name = "effectifEleves1HFAutochtone")
    private Integer effectifEleves1HFAutochtone;

    @JsonProperty("EffectifEleves1HG_Orphelins")
    @Column(name = "effectifEleves1HGOrphelins")
    private Integer effectifEleves1HGOrphelins;

    @JsonProperty("EffectifEleves1HF_Orphelins")
    @Column(name = "effectifEleves1HFOrphelins")
    private Integer effectifEleves1HFOrphelins;

    @JsonProperty("EffectifEleves1HG_Internat")
    @Column(name = "effectifEleves1HGInternat")
    private Integer effectifEleves1HGInternat;

    @JsonProperty("EffectifEleves1HF_Internat")
    @Column(name = "effectifEleves1HFInternat")
    private Integer effectifEleves1HFInternat;

    @JsonProperty("EffectifEleves1HG_Etrangers")
    @Column(name = "effectifEleves1HGEtrangers")
    private Integer effectifEleves1HGEtrangers;

    @JsonProperty("EffectifEleves1HF_Etrangers")
    @Column(name = "effectifEleves1HFEtrangers")
    private Integer effectifEleves1HFEtrangers;

    @JsonProperty("EffectifEleves1HG_Refugies")
    @Column(name = "effectifEleves1HGRefugies")
    private Integer effectifEleves1HGRefugies;

    @JsonProperty("EffectifEleves1HF_Refugies")
    @Column(name = "effectifEleves1HFRefugies")
    private Integer effectifEleves1HFRefugies;

    @JsonProperty("EffectifEleves1HG_DeplacesInternes")
    @Column(name = "effectifEleves1HGDeplacesInternes")
    private Integer effectifEleves1HGDeplacesInternes;

    @JsonProperty("EffectifEleves1HF_DeplacesInternes")
    @Column(name = "effectifEleves1HFDeplacesInternes")
    private Integer effectifEleves1HFDeplacesInternes;

    @JsonProperty("EffectifEleves1HG_DeplacesExternes")
    @Column(name = "effectifEleves1HGDeplacesExternes")
    private Integer effectifEleves1HGDeplacesExternes;

    @JsonProperty("EffectifEleves1HF_DeplacesExternes")
    @Column(name = "effectifEleves1HFDeplacesExternes")
    private Integer effectifEleves1HFDeplacesExternes;

    @JsonProperty("EffectifEleves1HG_ReIntegrant")
    @Column(name = "effectifEleves1HGReIntegrant")
    private Integer effectifEleves1HGReIntegrant;

    @JsonProperty("EffectifEleves1HF_ReIntegrant")
    @Column(name = "effectifEleves1HFReIntegrant")
    private Integer effectifEleves1HFReIntegrant;

    @JsonProperty("EffectifEleves1HG_AvecHandicap")
    @Column(name = "effectifEleves1HGAvecHandicap")
    private Integer effectifEleves1HGAvecHandicap;

    @JsonProperty("EffectifEleves1HF_AvecHandicap")
    @Column(name = "effectifEleves1HFAvecHandicap")
    private Integer effectifEleves1HFAvecHandicap;

    // 2ème H
    @JsonProperty("EffectifEleves2HG_Redoublons")
    @Column(name = "effectifEleves2HGRedoublons")
    private Integer effectifEleves2HGRedoublons;

    @JsonProperty("EffectifEleves2HF_Redoublons")
    @Column(name = "effectifEleves2HFRedoublons")
    private Integer effectifEleves2HFRedoublons;

    @JsonProperty("EffectifEleves2HG_Autochtone")
    @Column(name = "effectifEleves2HGAutochtone")
    private Integer effectifEleves2HGAutochtone;

    @JsonProperty("EffectifEleves2HF_Autochtone")
    @Column(name = "effectifEleves2HFAutochtone")
    private Integer effectifEleves2HFAutochtone;

    @JsonProperty("EffectifEleves2HG_Orphelins")
    @Column(name = "effectifEleves2HGOrphelins")
    private Integer effectifEleves2HGOrphelins;

    @JsonProperty("EffectifEleves2HF_Orphelins")
    @Column(name = "effectifEleves2HFOrphelins")
    private Integer effectifEleves2HFOrphelins;

    @JsonProperty("EffectifEleves2HG_Internat")
    @Column(name = "effectifEleves2HGInternat")
    private Integer effectifEleves2HGInternat;

    @JsonProperty("EffectifEleves2HF_Internat")
    @Column(name = "effectifEleves2HFInternat")
    private Integer effectifEleves2HFInternat;

    @JsonProperty("EffectifEleves2HG_Etrangers")
    @Column(name = "effectifEleves2HGEtrangers")
    private Integer effectifEleves2HGEtrangers;

    @JsonProperty("EffectifEleves2HF_Etrangers")
    @Column(name = "effectifEleves2HFEtrangers")
    private Integer effectifEleves2HFEtrangers;

    @JsonProperty("EffectifEleves2HG_Refugies")
    @Column(name = "effectifEleves2HGRefugies")
    private Integer effectifEleves2HGRefugies;

    @JsonProperty("EffectifEleves2HF_Refugies")
    @Column(name = "effectifEleves2HFRefugies")
    private Integer effectifEleves2HFRefugies;

    @JsonProperty("EffectifEleves2HG_DeplacesInternes")
    @Column(name = "effectifEleves2HGDeplacesInternes")
    private Integer effectifEleves2HGDeplacesInternes;

    @JsonProperty("EffectifEleves2HF_DeplacesInternes")
    @Column(name = "effectifEleves2HFDeplacesInternes")
    private Integer effectifEleves2HFDeplacesInternes;

    @JsonProperty("EffectifEleves2HG_DeplacesExternes")
    @Column(name = "effectifEleves2HGDeplacesExternes")
    private Integer effectifEleves2HGDeplacesExternes;

    @JsonProperty("EffectifEleves2HF_DeplacesExternes")
    @Column(name = "effectifEleves2HFDeplacesExternes")
    private Integer effectifEleves2HFDeplacesExternes;

    @JsonProperty("EffectifEleves2HG_ReIntegrant")
    @Column(name = "effectifEleves2HGReIntegrant")
    private Integer effectifEleves2HGReIntegrant;

    @JsonProperty("EffectifEleves2HF_ReIntegrant")
    @Column(name = "effectifEleves2HFReIntegrant")
    private Integer effectifEleves2HFReIntegrant;

    @JsonProperty("EffectifEleves2HG_AvecHandicap")
    @Column(name = "effectifEleves2HGAvecHandicap")
    private Integer effectifEleves2HGAvecHandicap;

    @JsonProperty("EffectifEleves2HF_AvecHandicap")
    @Column(name = "effectifEleves2HFAvecHandicap")
    private Integer effectifEleves2HFAvecHandicap;

    // 3ème H
    @JsonProperty("EffectifEleves3HG_Redoublons")
    @Column(name = "effectifEleves3HGRedoublons")
    private Integer effectifEleves3HGRedoublons;

    @JsonProperty("EffectifEleves3HF_Redoublons")
    @Column(name = "effectifEleves3HFRedoublons")
    private Integer effectifEleves3HFRedoublons;

    @JsonProperty("EffectifEleves3HG_Autochtone")
    @Column(name = "effectifEleves3HGAutochtone")
    private Integer effectifEleves3HGAutochtone;

    @JsonProperty("EffectifEleves3HF_Autochtone")
    @Column(name = "effectifEleves3HFAutochtone")
    private Integer effectifEleves3HFAutochtone;

    @JsonProperty("EffectifEleves3HG_Orphelins")
    @Column(name = "effectifEleves3HGOrphelins")
    private Integer effectifEleves3HGOrphelins;

    @JsonProperty("EffectifEleves3HF_Orphelins")
    @Column(name = "effectifEleves3HFOrphelins")
    private Integer effectifEleves3HFOrphelins;

    @JsonProperty("EffectifEleves3HG_Internat")
    @Column(name = "effectifEleves3HGInternat")
    private Integer effectifEleves3HGInternat;

    @JsonProperty("EffectifEleves3HF_Internat")
    @Column(name = "effectifEleves3HFInternat")
    private Integer effectifEleves3HFInternat;

    @JsonProperty("EffectifEleves3HG_Etrangers")
    @Column(name = "effectifEleves3HGEtrangers")
    private Integer effectifEleves3HGEtrangers;

    @JsonProperty("EffectifEleves3HF_Etrangers")
    @Column(name = "effectifEleves3HFEtrangers")
    private Integer effectifEleves3HFEtrangers;

    @JsonProperty("EffectifEleves3HG_Refugies")
    @Column(name = "effectifEleves3HGRefugies")
    private Integer effectifEleves3HGRefugies;

    @JsonProperty("EffectifEleves3HF_Refugies")
    @Column(name = "effectifEleves3HFRefugies")
    private Integer effectifEleves3HFRefugies;

    @JsonProperty("EffectifEleves3HG_DeplacesInternes")
    @Column(name = "effectifEleves3HGDeplacesInternes")
    private Integer effectifEleves3HGDeplacesInternes;

    @JsonProperty("EffectifEleves3HF_DeplacesInternes")
    @Column(name = "effectifEleves3HFDeplacesInternes")
    private Integer effectifEleves3HFDeplacesInternes;

    @JsonProperty("EffectifEleves3HG_DeplacesExternes")
    @Column(name = "effectifEleves3HGDeplacesExternes")
    private Integer effectifEleves3HGDeplacesExternes;

    @JsonProperty("EffectifEleves3HF_DeplacesExternes")
    @Column(name = "effectifEleves3HFDeplacesExternes")
    private Integer effectifEleves3HFDeplacesExternes;

    @JsonProperty("EffectifEleves3HG_ReIntegrant")
    @Column(name = "effectifEleves3HGReIntegrant")
    private Integer effectifEleves3HGReIntegrant;

    @JsonProperty("EffectifEleves3HF_ReIntegrant")
    @Column(name = "effectifEleves3HFReIntegrant")
    private Integer effectifEleves3HFReIntegrant;

    @JsonProperty("EffectifEleves3HG_AvecHandicap")
    @Column(name = "effectifEleves3HGAvecHandicap")
    private Integer effectifEleves3HGAvecHandicap;

    @JsonProperty("EffectifEleves3HF_AvecHandicap")
    @Column(name = "effectifEleves3HFAvecHandicap")
    private Integer effectifEleves3HFAvecHandicap;

    // 4ème H
    @JsonProperty("EffectifEleves4HG_Redoublons")
    @Column(name = "effectifEleves4HGRedoublons")
    private Integer effectifEleves4HGRedoublons;

    @JsonProperty("EffectifEleves4HF_Redoublons")
    @Column(name = "effectifEleves4HFRedoublons")
    private Integer effectifEleves4HFRedoublons;

    @JsonProperty("EffectifEleves4HG_Autochtone")
    @Column(name = "effectifEleves4HGAutochtone")
    private Integer effectifEleves4HGAutochtone;

    @JsonProperty("EffectifEleves4HF_Autochtone")
    @Column(name = "effectifEleves4HFAutochtone")
    private Integer effectifEleves4HFAutochtone;

    @JsonProperty("EffectifEleves4HG_Orphelins")
    @Column(name = "effectifEleves4HGOrphelins")
    private Integer effectifEleves4HGOrphelins;

    @JsonProperty("EffectifEleves4HF_Orphelins")
    @Column(name = "effectifEleves4HFOrphelins")
    private Integer effectifEleves4HFOrphelins;

    @JsonProperty("EffectifEleves4HG_Internat")
    @Column(name = "effectifEleves4HGInternat")
    private Integer effectifEleves4HGInternat;

    @JsonProperty("EffectifEleves4HF_Internat")
    @Column(name = "effectifEleves4HFInternat")
    private Integer effectifEleves4HFInternat;

    @JsonProperty("EffectifEleves4HG_Etrangers")
    @Column(name = "effectifEleves4HGEtrangers")
    private Integer effectifEleves4HGEtrangers;

    @JsonProperty("EffectifEleves4HF_Etrangers")
    @Column(name = "effectifEleves4HFEtrangers")
    private Integer effectifEleves4HFEtrangers;

    @JsonProperty("EffectifEleves4HG_Refugies")
    @Column(name = "effectifEleves4HGRefugies")
    private Integer effectifEleves4HGRefugies;

    @JsonProperty("EffectifEleves4HF_Refugies")
    @Column(name = "effectifEleves4HFRefugies")
    private Integer effectifEleves4HFRefugies;

    @JsonProperty("EffectifEleves4HG_DeplacesInternes")
    @Column(name = "effectifEleves4HGDeplacesInternes")
    private Integer effectifEleves4HGDeplacesInternes;

    @JsonProperty("EffectifEleves4HF_DeplacesInternes")
    @Column(name = "effectifEleves4HFDeplacesInternes")
    private Integer effectifEleves4HFDeplacesInternes;

    @JsonProperty("EffectifEleves4HG_DeplacesExternes")
    @Column(name = "effectifEleves4HGDeplacesExternes")
    private Integer effectifEleves4HGDeplacesExternes;

    @JsonProperty("EffectifEleves4HF_DeplacesExternes")
    @Column(name = "effectifEleves4HFDeplacesExternes")
    private Integer effectifEleves4HFDeplacesExternes;

    @JsonProperty("EffectifEleves4HG_ReIntegrant")
    @Column(name = "effectifEleves4HGReIntegrant")
    private Integer effectifEleves4HGReIntegrant;

    @JsonProperty("EffectifEleves4HF_ReIntegrant")
    @Column(name = "effectifEleves4HFReIntegrant")
    private Integer effectifEleves4HFReIntegrant;

    @JsonProperty("EffectifEleves4HG_AvecHandicap")
    @Column(name = "effectifEleves4HGAvecHandicap")
    private Integer effectifEleves4HGAvecHandicap;

    @JsonProperty("EffectifEleves4HF_AvecHandicap")
    @Column(name = "effectifEleves4HFAvecHandicap")
    private Integer effectifEleves4HFAvecHandicap;

    public FormSt getFormSt() {
        return formSt;
    }

    public void setFormSt(FormSt formSt) {
        this.formSt = formSt;
    }
}
