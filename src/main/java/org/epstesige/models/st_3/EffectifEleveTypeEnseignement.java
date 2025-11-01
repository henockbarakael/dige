package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_effectif_eleve_type_enseignement")
public class EffectifEleveTypeEnseignement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // Général
    @Column private Integer st_3_EnseignementGeneral1HNombreClass;
    @Column private Integer st_3_EnseignementGeneral1HG;
    @Column private Integer st_3_EnseignementGeneral1HF;
    @Column private Integer st_3_EnseignementGeneral1HG_Redoublant;
    @Column private Integer st_3_EnseignementGeneral1HF_Redoublant;

    @Column private Integer st_3_EnseignementGeneral2HNombreClass;
    @Column private Integer st_3_EnseignementGeneral2HG;
    @Column private Integer st_3_EnseignementGeneral2HF;
    @Column private Integer st_3_EnseignementGeneral2HG_Redoublant;
    @Column private Integer st_3_EnseignementGeneral2HF_Redoublant;

    @Column private Integer st_3_EnseignementGeneral3HNombreClass;
    @Column private Integer st_3_EnseignementGeneral3HG;
    @Column private Integer st_3_EnseignementGeneral3HF;
    @Column private Integer st_3_EnseignementGeneral3HG_Redoublant;
    @Column private Integer st_3_EnseignementGeneral3HF_Redoublant;

    @Column private Integer st_3_EnseignementGeneral4HNombreClass;
    @Column private Integer st_3_EnseignementGeneral4HG;
    @Column private Integer st_3_EnseignementGeneral4HF;
    @Column private Integer st_3_EnseignementGeneral4HG_Redoublant;
    @Column private Integer st_3_EnseignementGeneral4HF_Redoublant;

    // Normal
    @Column private Integer st_3_EnseignementNormal1HNombreClass;
    @Column private Integer st_3_EnseignementNormal1HG;
    @Column private Integer st_3_EnseignementNormal1HF;
    @Column private Integer st_3_EnseignementNormal1HG_Redoublant;
    @Column private Integer st_3_EnseignementNormal1HF_Redoublant;

    @Column private Integer st_3_EnseignementNormal2HNombreClass;
    @Column private Integer st_3_EnseignementNormal2HG;
    @Column private Integer st_3_EnseignementNormal2HF;
    @Column private Integer st_3_EnseignementNormal2HG_Redoublant;
    @Column private Integer st_3_EnseignementNormal2HF_Redoublant;

    @Column private Integer st_3_EnseignementNormal3HNombreClass;
    @Column private Integer st_3_EnseignementNormal3HG;
    @Column private Integer st_3_EnseignementNormal3HF;
    @Column private Integer st_3_EnseignementNormal3HG_Redoublant;
    @Column private Integer st_3_EnseignementNormal3HF_Redoublant;

    @Column private Integer st_3_EnseignementNormal4HNombreClass;
    @Column private Integer st_3_EnseignementNormal4HG;
    @Column private Integer st_3_EnseignementNormal4HF;
    @Column private Integer st_3_EnseignementNormal4HG_Redoublant;
    @Column private Integer st_3_EnseignementNormal4HF_Redoublant;

    // Technique
    @Column private Integer st_3_EnseignementTechnique1HNombreClass;
    @Column private Integer st_3_EnseignementTechnique1HG;
    @Column private Integer st_3_EnseignementTechnique1HF;
    @Column private Integer st_3_EnseignementTechnique1HG_Redoublant;
    @Column private Integer st_3_EnseignementTechnique1HF_Redoublant;

    @Column private Integer st_3_EnseignementTechnique2HNombreClass;
    @Column private Integer st_3_EnseignementTechnique2HG;
    @Column private Integer st_3_EnseignementTechnique2HF;
    @Column private Integer st_3_EnseignementTechnique2HG_Redoublant;
    @Column private Integer st_3_EnseignementTechnique2HF_Redoublant;

    @Column private Integer st_3_EnseignementTechnique3HNombreClass;
    @Column private Integer st_3_EnseignementTechnique3HG;
    @Column private Integer st_3_EnseignementTechnique3HF;
    @Column private Integer st_3_EnseignementTechnique3HG_Redoublant;
    @Column private Integer st_3_EnseignementTechnique3HF_Redoublant;

    @Column private Integer st_3_EnseignementTechnique4HNombreClass;
    @Column private Integer st_3_EnseignementTechnique4HG;
    @Column private Integer st_3_EnseignementTechnique4HF;
    @Column private Integer st_3_EnseignementTechnique4HG_Redoublant;
    @Column private Integer st_3_EnseignementTechnique4HF_Redoublant;

    // Arts et Métiers
    @Column private Integer st_3_EnseignementArtsEtMetiers1HNombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers1HG;
    @Column private Integer st_3_EnseignementArtsEtMetiers1HF;
    @Column private Integer st_3_EnseignementArtsEtMetiers1HG_Redoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers1HF_Redoublant;

    @Column private Integer st_3_EnseignementArtsEtMetiers2HNombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers2HG;
    @Column private Integer st_3_EnseignementArtsEtMetiers2HF;
    @Column private Integer st_3_EnseignementArtsEtMetiers2HG_Redoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers2HF_Redoublant;

    @Column private Integer st_3_EnseignementArtsEtMetiers3HNombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers3HG;
    @Column private Integer st_3_EnseignementArtsEtMetiers3HF;
    @Column private Integer st_3_EnseignementArtsEtMetiers3HG_Redoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers3HF_Redoublant;

    @Column private Integer st_3_EnseignementArtsEtMetiers4HNombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers4HG;
    @Column private Integer st_3_EnseignementArtsEtMetiers4HF;
    @Column private Integer st_3_EnseignementArtsEtMetiers4HG_Redoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers4HF_Redoublant;

    // 7e et 8e pour tous les types (General, Normal, Technique, Arts et Métiers)
    @Column private Integer st_3_EnseignementGeneral7NombreClass;
    @Column private Integer st_3_EnseignementGeneral7G;
    @Column private Integer st_3_EnseignementGeneral7F;
    @Column private Integer st_3_EnseignementGeneral7GRedoublant;
    @Column private Integer st_3_EnseignementGeneral7FRedoublant;

    @Column private Integer st_3_EnseignementGeneral8NombreClass;
    @Column private Integer st_3_EnseignementGeneral8G;
    @Column private Integer st_3_EnseignementGeneral8F;
    @Column private Integer st_3_EnseignementGeneral8GRedoublant;
    @Column private Integer st_3_EnseignementGeneral8FRedoublant;

    @Column private Integer st_3_EnseignementNormal7NombreClass;
    @Column private Integer st_3_EnseignementNormal7G;
    @Column private Integer st_3_EnseignementNormal7F;
    @Column private Integer st_3_EnseignementNormal7GRedoublant;
    @Column private Integer st_3_EnseignementNormal7FRedoublant;

    @Column private Integer st_3_EnseignementNormal8NombreClass;
    @Column private Integer st_3_EnseignementNormal8G;
    @Column private Integer st_3_EnseignementNormal8F;
    @Column private Integer st_3_EnseignementNormal8GRedoublant;
    @Column private Integer st_3_EnseignementNormal8FRedoublant;

    @Column private Integer st_3_EnseignementTechnique7NombreClass;
    @Column private Integer st_3_EnseignementTechnique7G;
    @Column private Integer st_3_EnseignementTechnique7F;
    @Column private Integer st_3_EnseignementTechnique7GRedoublant;
    @Column private Integer st_3_EnseignementTechnique7FRedoublant;

    @Column private Integer st_3_EnseignementTechnique8NombreClass;
    @Column private Integer st_3_EnseignementTechnique8G;
    @Column private Integer st_3_EnseignementTechnique8F;
    @Column private Integer st_3_EnseignementTechnique8GRedoublant;
    @Column private Integer st_3_EnseignementTechnique8FRedoublant;

    @Column private Integer st_3_EnseignementArtsEtMetiers7NombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers7G;
    @Column private Integer st_3_EnseignementArtsEtMetiers7F;
    @Column private Integer st_3_EnseignementArtsEtMetiers7GRedoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers7FRedoublant;

    @Column private Integer st_3_EnseignementArtsEtMetiers8NombreClass;
    @Column private Integer st_3_EnseignementArtsEtMetiers8G;
    @Column private Integer st_3_EnseignementArtsEtMetiers8F;
    @Column private Integer st_3_EnseignementArtsEtMetiers8GRedoublant;
    @Column private Integer st_3_EnseignementArtsEtMetiers8FRedoublant;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
} 
