package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_effectifs_par_age")
public class EffectifsParAge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // 1ère année
    @Column(name = "effectif_garcons_moins_3ans_1ere")
    private String effectifGarconsMoins3ans1ere;

    @Column(name = "effectif_filles_moins_3ans_1ere")
    private String effectifFillesMoins3ans1ere;

    @Column(name = "effectif_garcons_3ans_1ere")
    private String effectifGarcons3ans1ere;

    @Column(name = "effectif_filles_3ans_1ere")
    private String effectifFilles3ans1ere;

    @Column(name = "effectif_garcons_4ans_1ere")
    private String effectifGarcons4ans1ere;

    @Column(name = "effectif_filles_4ans_1ere")
    private String effectifFilles4ans1ere;

    @Column(name = "effectif_garcons_5ans_1ere")
    private String effectifGarcons5ans1ere;

    @Column(name = "effectif_filles_5ans_1ere")
    private String effectifFilles5ans1ere;

    @Column(name = "effectif_garcons_plus_5ans_1ere")
    private String effectifGarconsPlus5ans1ere;

    @Column(name = "effectif_filles_plus_5ans_1ere")
    private String effectifFillesPlus5ans1ere;

    // 2ème année
    @Column(name = "effectif_garcons_moins_3ans_2eme")
    private String effectifGarconsMoins3ans2eme;

    @Column(name = "effectif_filles_moins_3ans_2eme")
    private String effectifFillesMoins3ans2eme;

    @Column(name = "effectif_garcons_3ans_2eme")
    private String effectifGarcons3ans2eme;

    @Column(name = "effectif_filles_3ans_2eme")
    private String effectifFilles3ans2eme;

    @Column(name = "effectif_garcons_4ans_2eme")
    private String effectifGarcons4ans2eme;

    @Column(name = "effectif_filles_4ans_2eme")
    private String effectifFilles4ans2eme;

    @Column(name = "effectif_garcons_5ans_2eme")
    private String effectifGarcons5ans2eme;

    @Column(name = "effectif_filles_5ans_2eme")
    private String effectifFilles5ans2eme;

    @Column(name = "effectif_garcons_plus_5ans_2eme")
    private String effectifGarconsPlus5ans2eme;

    @Column(name = "effectif_filles_plus_5ans_2eme")
    private String effectifFillesPlus5ans2eme;

    // 3ème année
    @Column(name = "effectif_garcons_moins_3ans_3eme")
    private String effectifGarconsMoins3ans3eme;

    @Column(name = "effectif_filles_moins_3ans_3eme")
    private String effectifFillesMoins3ans3eme;

    @Column(name = "effectif_garcons_3ans_3eme")
    private String effectifGarcons3ans3eme;

    @Column(name = "effectif_filles_3ans_3eme")
    private String effectifFilles3ans3eme;

    @Column(name = "effectif_garcons_4ans_3eme")
    private String effectifGarcons4ans3eme;

    @Column(name = "effectif_filles_4ans_3eme")
    private String effectifFilles4ans3eme;

    @Column(name = "effectif_garcons_5ans_3eme")
    private String effectifGarcons5ans3eme;

    @Column(name = "effectif_filles_5ans_3eme")
    private String effectifFilles5ans3eme;

    @Column(name = "effectif_garcons_plus_5ans_3eme")
    private String effectifGarconsPlus5ans3eme;

    @Column(name = "effectif_filles_plus_5ans_3eme")
    private String effectifFillesPlus5ans3eme;

    // Getters et Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEffectifGarconsMoins3ans1ere() {
        return effectifGarconsMoins3ans1ere;
    }

    public void setEffectifGarconsMoins3ans1ere(String effectifGarconsMoins3ans1ere) {
        this.effectifGarconsMoins3ans1ere = effectifGarconsMoins3ans1ere;
    }

    public String getEffectifFillesMoins3ans1ere() {
        return effectifFillesMoins3ans1ere;
    }

    public void setEffectifFillesMoins3ans1ere(String effectifFillesMoins3ans1ere) {
        this.effectifFillesMoins3ans1ere = effectifFillesMoins3ans1ere;
    }

    public String getEffectifGarcons3ans1ere() {
        return effectifGarcons3ans1ere;
    }

    public void setEffectifGarcons3ans1ere(String effectifGarcons3ans1ere) {
        this.effectifGarcons3ans1ere = effectifGarcons3ans1ere;
    }

    public String getEffectifFilles3ans1ere() {
        return effectifFilles3ans1ere;
    }

    public void setEffectifFilles3ans1ere(String effectifFilles3ans1ere) {
        this.effectifFilles3ans1ere = effectifFilles3ans1ere;
    }

    public String getEffectifGarcons4ans1ere() {
        return effectifGarcons4ans1ere;
    }

    public void setEffectifGarcons4ans1ere(String effectifGarcons4ans1ere) {
        this.effectifGarcons4ans1ere = effectifGarcons4ans1ere;
    }

    public String getEffectifFilles4ans1ere() {
        return effectifFilles4ans1ere;
    }

    public void setEffectifFilles4ans1ere(String effectifFilles4ans1ere) {
        this.effectifFilles4ans1ere = effectifFilles4ans1ere;
    }

    public String getEffectifGarcons5ans1ere() {
        return effectifGarcons5ans1ere;
    }

    public void setEffectifGarcons5ans1ere(String effectifGarcons5ans1ere) {
        this.effectifGarcons5ans1ere = effectifGarcons5ans1ere;
    }

    public String getEffectifFilles5ans1ere() {
        return effectifFilles5ans1ere;
    }

    public void setEffectifFilles5ans1ere(String effectifFilles5ans1ere) {
        this.effectifFilles5ans1ere = effectifFilles5ans1ere;
    }

    public String getEffectifGarconsPlus5ans1ere() {
        return effectifGarconsPlus5ans1ere;
    }

    public void setEffectifGarconsPlus5ans1ere(String effectifGarconsPlus5ans1ere) {
        this.effectifGarconsPlus5ans1ere = effectifGarconsPlus5ans1ere;
    }

    public String getEffectifFillesPlus5ans1ere() {
        return effectifFillesPlus5ans1ere;
    }

    public void setEffectifFillesPlus5ans1ere(String effectifFillesPlus5ans1ere) {
        this.effectifFillesPlus5ans1ere = effectifFillesPlus5ans1ere;
    }

    public String getEffectifGarconsMoins3ans2eme() {
        return effectifGarconsMoins3ans2eme;
    }

    public void setEffectifGarconsMoins3ans2eme(String effectifGarconsMoins3ans2eme) {
        this.effectifGarconsMoins3ans2eme = effectifGarconsMoins3ans2eme;
    }

    public String getEffectifFillesMoins3ans2eme() {
        return effectifFillesMoins3ans2eme;
    }

    public void setEffectifFillesMoins3ans2eme(String effectifFillesMoins3ans2eme) {
        this.effectifFillesMoins3ans2eme = effectifFillesMoins3ans2eme;
    }

    public String getEffectifGarcons3ans2eme() {
        return effectifGarcons3ans2eme;
    }

    public void setEffectifGarcons3ans2eme(String effectifGarcons3ans2eme) {
        this.effectifGarcons3ans2eme = effectifGarcons3ans2eme;
    }

    public String getEffectifFilles3ans2eme() {
        return effectifFilles3ans2eme;
    }

    public void setEffectifFilles3ans2eme(String effectifFilles3ans2eme) {
        this.effectifFilles3ans2eme = effectifFilles3ans2eme;
    }

    public String getEffectifGarcons4ans2eme() {
        return effectifGarcons4ans2eme;
    }

    public void setEffectifGarcons4ans2eme(String effectifGarcons4ans2eme) {
        this.effectifGarcons4ans2eme = effectifGarcons4ans2eme;
    }

    public String getEffectifFilles4ans2eme() {
        return effectifFilles4ans2eme;
    }

    public void setEffectifFilles4ans2eme(String effectifFilles4ans2eme) {
        this.effectifFilles4ans2eme = effectifFilles4ans2eme;
    }

    public String getEffectifGarcons5ans2eme() {
        return effectifGarcons5ans2eme;
    }

    public void setEffectifGarcons5ans2eme(String effectifGarcons5ans2eme) {
        this.effectifGarcons5ans2eme = effectifGarcons5ans2eme;
    }

    public String getEffectifFilles5ans2eme() {
        return effectifFilles5ans2eme;
    }

    public void setEffectifFilles5ans2eme(String effectifFilles5ans2eme) {
        this.effectifFilles5ans2eme = effectifFilles5ans2eme;
    }

    public String getEffectifGarconsPlus5ans2eme() {
        return effectifGarconsPlus5ans2eme;
    }

    public void setEffectifGarconsPlus5ans2eme(String effectifGarconsPlus5ans2eme) {
        this.effectifGarconsPlus5ans2eme = effectifGarconsPlus5ans2eme;
    }

    public String getEffectifFillesPlus5ans2eme() {
        return effectifFillesPlus5ans2eme;
    }

    public void setEffectifFillesPlus5ans2eme(String effectifFillesPlus5ans2eme) {
        this.effectifFillesPlus5ans2eme = effectifFillesPlus5ans2eme;
    }

    public String getEffectifGarconsMoins3ans3eme() {
        return effectifGarconsMoins3ans3eme;
    }

    public void setEffectifGarconsMoins3ans3eme(String effectifGarconsMoins3ans3eme) {
        this.effectifGarconsMoins3ans3eme = effectifGarconsMoins3ans3eme;
    }

    public String getEffectifFillesMoins3ans3eme() {
        return effectifFillesMoins3ans3eme;
    }

    public void setEffectifFillesMoins3ans3eme(String effectifFillesMoins3ans3eme) {
        this.effectifFillesMoins3ans3eme = effectifFillesMoins3ans3eme;
    }

    public String getEffectifGarcons3ans3eme() {
        return effectifGarcons3ans3eme;
    }

    public void setEffectifGarcons3ans3eme(String effectifGarcons3ans3eme) {
        this.effectifGarcons3ans3eme = effectifGarcons3ans3eme;
    }

    public String getEffectifFilles3ans3eme() {
        return effectifFilles3ans3eme;
    }

    public void setEffectifFilles3ans3eme(String effectifFilles3ans3eme) {
        this.effectifFilles3ans3eme = effectifFilles3ans3eme;
    }

    public String getEffectifGarcons4ans3eme() {
        return effectifGarcons4ans3eme;
    }

    public void setEffectifGarcons4ans3eme(String effectifGarcons4ans3eme) {
        this.effectifGarcons4ans3eme = effectifGarcons4ans3eme;
    }

    public String getEffectifFilles4ans3eme() {
        return effectifFilles4ans3eme;
    }

    public void setEffectifFilles4ans3eme(String effectifFilles4ans3eme) {
        this.effectifFilles4ans3eme = effectifFilles4ans3eme;
    }

    public String getEffectifGarcons5ans3eme() {
        return effectifGarcons5ans3eme;
    }

    public void setEffectifGarcons5ans3eme(String effectifGarcons5ans3eme) {
        this.effectifGarcons5ans3eme = effectifGarcons5ans3eme;
    }

    public String getEffectifFilles5ans3eme() {
        return effectifFilles5ans3eme;
    }

    public void setEffectifFilles5ans3eme(String effectifFilles5ans3eme) {
        this.effectifFilles5ans3eme = effectifFilles5ans3eme;
    }

    public String getEffectifGarconsPlus5ans3eme() {
        return effectifGarconsPlus5ans3eme;
    }

    public void setEffectifGarconsPlus5ans3eme(String effectifGarconsPlus5ans3eme) {
        this.effectifGarconsPlus5ans3eme = effectifGarconsPlus5ans3eme;
    }

    public String getEffectifFillesPlus5ans3eme() {
        return effectifFillesPlus5ans3eme;
    }

    public void setEffectifFillesPlus5ans3eme(String effectifFillesPlus5ans3eme) {
        this.effectifFillesPlus5ans3eme = effectifFillesPlus5ans3eme;
    }
}
