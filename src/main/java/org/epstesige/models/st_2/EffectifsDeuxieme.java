package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st2_effectifs_eleves_deuxieme")
@Getter
@Setter
public class EffectifsDeuxieme {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 2ème année
    @Column(name = "st2_nombre_deuxieme_g_moins6")
    private String nombreDeuxiemeGMoins6;

    @Column(name = "st2_nombre_deuxieme_f_moins6")
    private String nombreDeuxiemeFMoins6;

    @Column(name = "st2_nombre_deuxieme_g_6")
    private String nombreDeuxiemeG6;

    @Column(name = "st2_nombre_deuxieme_f_6")
    private String nombreDeuxiemeF6;

    @Column(name = "st2_nombre_deuxieme_g_7")
    private String nombreDeuxiemeG7;

    @Column(name = "st2_nombre_deuxieme_f_7")
    private String nombreDeuxiemeF7;

    @Column(name = "st2_nombre_deuxieme_g_8")
    private String nombreDeuxiemeG8;

    @Column(name = "st2_nombre_deuxieme_f_8")
    private String nombreDeuxiemeF8;

    @Column(name = "st2_nombre_deuxieme_g_9")
    private String nombreDeuxiemeG9;

    @Column(name = "st2_nombre_deuxieme_f_9")
    private String nombreDeuxiemeF9;

    @Column(name = "st2_nombre_deuxieme_g_10")
    private String nombreDeuxiemeG10;

    @Column(name = "st2_nombre_deuxieme_f_10")
    private String nombreDeuxiemeF10;

    @Column(name = "st2_nombre_deuxieme_g_11")
    private String nombreDeuxiemeG11;

    @Column(name = "st2_nombre_deuxieme_f_11")
    private String nombreDeuxiemeF11;

    @Column(name = "st2_nombre_deuxieme_g_plus11")
    private String nombreDeuxiemeGPlus11;

    @Column(name = "st2_nombre_deuxieme_f_plus11")
    private String nombreDeuxiemeFPlus11;

    @Column(name = "st2_nombre_deuxieme_g_dont_redoublons")
    private String nombreDeuxiemeGRedoublons;

    @Column(name = "st2_nombre_deuxieme_f_dont_redoublons")
    private String nombreDeuxiemeFRedoublons;

    @Column(name = "st2_nombre_deuxieme_g_dont_internants")
    private String nombreDeuxiemeGInternants;

    @Column(name = "st2_nombre_deuxieme_f_dont_internants")
    private String nombreDeuxiemeFInternants;

    @Column(name = "st2_nombre_deuxieme_g_dont_orphelins")
    private String nombreDeuxiemeGOrphelins;

    @Column(name = "st2_nombre_deuxieme_f_dont_orphelins")
    private String nombreDeuxiemeFOrphelins;

    @Column(name = "st2_nombre_deuxieme_g_dont_autochtone")
    private String nombreDeuxiemeGAutochtone;

    @Column(name = "st2_nombre_deuxieme_f_dont_autochtone")
    private String nombreDeuxiemeFAutochtone;

    @Column(name = "st2_nombre_deuxieme_g_dont_etrangers")
    private String nombreDeuxiemeGEtrangers;

    @Column(name = "st2_nombre_deuxieme_f_dont_etrangers")
    private String nombreDeuxiemeFEtrangers;

    @Column(name = "st2_nombre_deuxieme_g_dont_refugies")
    private String nombreDeuxiemeGRefugies;

    @Column(name = "st2_nombre_deuxieme_f_dont_refugies")
    private String nombreDeuxiemeFRefugies;

    @Column(name = "st2_nombre_deuxieme_g_dont_deplaces")
    private String nombreDeuxiemeGDeplaces;

    @Column(name = "st2_nombre_deuxieme_f_dont_deplaces")
    private String nombreDeuxiemeFDeplaces;

    @Column(name = "st2_nombre_deuxieme_g_dont_reintegrants")
    private String nombreDeuxiemeGReintegrants;

    @Column(name = "st2_nombre_deuxieme_f_dont_reintegrants")
    private String nombreDeuxiemeFReintegrants;

    @Column(name = "st2_nombre_deuxieme_g_dont_avec_handicap")
    private String nombreDeuxiemeGAvecHandicap;

    @Column(name = "st2_nombre_deuxieme_f_dont_avec_handicap")
    private String nombreDeuxiemeFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
