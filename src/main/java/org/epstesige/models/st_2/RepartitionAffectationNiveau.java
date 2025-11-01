package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "st2_repartition_affectation")
@Getter
@Setter
public class RepartitionAffectationNiveau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "form_st_id")
    private FormSt formSt;

    private Integer niveau;

    // --- NIVEAU 1 ---
    @Column(name = "st2_class_affectation_1f_pred4")
    private String affectation1HF_pred4;

    @Column(name = "st2_class_affectation_1f_d4")
    private String affectation1HF_d4;

    @Column(name = "st2_class_affectation_1f_d6")
    private String affectation1HF_d6;

    @Column(name = "st2_class_affectation_1f_p6")
    private String affectation1HF_p6;

    @Column(name = "st2_class_affectation_1f_autres")
    private String affectation1HF_autres;

    @Column(name = "st2_class_affectation_1h_pred4")
    private String affectation1HM_pred4;

    @Column(name = "st2_class_affectation_1h_d4")
    private String affectation1HM_d4;

    @Column(name = "st2_class_affectation_1h_d6")
    private String affectation1HM_d6;

    @Column(name = "st2_class_affectation_1h_p6")
    private String affectation1HM_p6;

    @Column(name = "st2_class_affectation_1h_autres")
    private String affectation1HM_autres;

    // --- NIVEAU 2 ---
    @Column(name = "st2_class_affectation_2f_pred4")
    private String affectation2HF_pred4;

    @Column(name = "st2_class_affectation_2f_d4")
    private String affectation2HF_d4;

    @Column(name = "st2_class_affectation_2f_d6")
    private String affectation2HF_d6;

    @Column(name = "st2_class_affectation_2f_p6")
    private String affectation2HF_p6;

    @Column(name = "st2_class_affectation_2f_autres")
    private String affectation2HF_autres;

    @Column(name = "st2_class_affectation_2h_pred4")
    private String affectation2HM_pred4;

    @Column(name = "st2_class_affectation_2h_d4")
    private String affectation2HM_d4;

    @Column(name = "st2_class_affectation_2h_d6")
    private String affectation2HM_d6;

    @Column(name = "st2_class_affectation_2h_p6")
    private String affectation2HM_p6;

    @Column(name = "st2_class_affectation_2h_autres")
    private String affectation2HM_autres;

    // --- NIVEAU 3 ---
    @Column(name = "st2_class_affectation_3f_pred4")
    private String affectation3HF_pred4;

    @Column(name = "st2_class_affectation_3f_d4")
    private String affectation3HF_d4;

    @Column(name = "st2_class_affectation_3f_d6")
    private String affectation3HF_d6;

    @Column(name = "st2_class_affectation_3f_p6")
    private String affectation3HF_p6;

    @Column(name = "st2_class_affectation_3f_autres")
    private String affectation3HF_autres;

    @Column(name = "st2_class_affectation_3h_pred4")
    private String affectation3HM_pred4;

    @Column(name = "st2_class_affectation_3h_d4")
    private String affectation3HM_d4;

    @Column(name = "st2_class_affectation_3h_d6")
    private String affectation3HM_d6;

    @Column(name = "st2_class_affectation_3h_p6")
    private String affectation3HM_p6;

    @Column(name = "st2_class_affectation_3h_autres")
    private String affectation3HM_autres;

    // --- NIVEAU 4 ---
    @Column(name = "st2_class_affectation_4f_pred4")
    private String affectation4HF_pred4;

    @Column(name = "st2_class_affectation_4f_d4")
    private String affectation4HF_d4;

    @Column(name = "st2_class_affectation_4f_d6")
    private String affectation4HF_d6;

    @Column(name = "st2_class_affectation_4f_p6")
    private String affectation4HF_p6;

    @Column(name = "st2_class_affectation_4f_autres")
    private String affectation4HF_autres;

    @Column(name = "st2_class_affectation_4h_pred4")
    private String affectation4HM_pred4;

    @Column(name = "st2_class_affectation_4h_d4")
    private String affectation4HM_d4;

    @Column(name = "st2_class_affectation_4h_d6")
    private String affectation4HM_d6;

    @Column(name = "st2_class_affectation_4h_p6")
    private String affectation4HM_p6;

    @Column(name = "st2_class_affectation_4h_autres")
    private String affectation4HM_autres;

    // --- NIVEAU 5 ---
    @Column(name = "st2_class_affectation_5f_pred4")
    private String affectation5HF_pred4;

    @Column(name = "st2_class_affectation_5f_d4")
    private String affectation5HF_d4;

    @Column(name = "st2_class_affectation_5f_d6")
    private String affectation5HF_d6;

    @Column(name = "st2_class_affectation_5f_p6")
    private String affectation5HF_p6;

    @Column(name = "st2_class_affectation_5f_autres")
    private String affectation5HF_autres;

    @Column(name = "st2_class_affectation_5h_pred4")
    private String affectation5HM_pred4;

    @Column(name = "st2_class_affectation_5h_d4")
    private String affectation5HM_d4;

    @Column(name = "st2_class_affectation_5h_d6")
    private String affectation5HM_d6;

    @Column(name = "st2_class_affectation_5h_p6")
    private String affectation5HM_p6;

    @Column(name = "st2_class_affectation_5h_autres")
    private String affectation5HM_autres;

    // --- NIVEAU 6 ---
    @Column(name = "st2_class_affectation_6f_pred4")
    private String affectation6HF_pred4;

    @Column(name = "st2_class_affectation_6f_d4")
    private String affectation6HF_d4;

    @Column(name = "st2_class_affectation_6f_d6")
    private String affectation6HF_d6;

    @Column(name = "st2_class_affectation_6f_p6")
    private String affectation6HF_p6;

    @Column(name = "st2_class_affectation_6f_autres")
    private String affectation6HF_autres;

    @Column(name = "st2_class_affectation_6h_pred4")
    private String affectation6HM_pred4;

    @Column(name = "st2_class_affectation_6h_d4")
    private String affectation6HM_d4;

    @Column(name = "st2_class_affectation_6h_d6")
    private String affectation6HM_d6;

    @Column(name = "st2_class_affectation_6h_p6")
    private String affectation6HM_p6;

    @Column(name = "st2_class_affectation_6h_autres")
    private String affectation6HM_autres;

    public void setValue(String sexe, String origine, String value) {
        String prefix = sexe.equalsIgnoreCase("f") ? "HF" : "HM";
        String fieldName = String.format("affectation%d%s_%s", niveau, prefix, origine.toLowerCase());
        try {
            java.lang.reflect.Field field = this.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(this, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Champ introuvable ou erreur d'accès : " + fieldName);
            e.printStackTrace();
        }
    }

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public void setNiveau(Integer niveau) {
        this.niveau = niveau;
    }
}
