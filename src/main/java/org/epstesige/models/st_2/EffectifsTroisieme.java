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
@Table(name = "st2_effectifs_eleves_troisieme")
@Getter
@Setter
public class EffectifsTroisieme {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 3ème année
    @Column(name = "st2_nombre_troisieme_g_moins6")
    private String nombreTroisiemeGMoins6;

    @Column(name = "st2_nombre_troisieme_f_moins6")
    private String nombreTroisiemeFMoins6;

    @Column(name = "st2_nombre_troisieme_g_6")
    private String nombreTroisiemeG6;

    @Column(name = "st2_nombre_troisieme_f_6")
    private String nombreTroisiemeF6;

    @Column(name = "st2_nombre_troisieme_g_7")
    private String nombreTroisiemeG7;

    @Column(name = "st2_nombre_troisieme_f_7")
    private String nombreTroisiemeF7;

    @Column(name = "st2_nombre_troisieme_g_8")
    private String nombreTroisiemeG8;

    @Column(name = "st2_nombre_troisieme_f_8")
    private String nombreTroisiemeF8;

    @Column(name = "st2_nombre_troisieme_g_9")
    private String nombreTroisiemeG9;

    @Column(name = "st2_nombre_troisieme_f_9")
    private String nombreTroisiemeF9;

    @Column(name = "st2_nombre_troisieme_g_10")
    private String nombreTroisiemeG10;

    @Column(name = "st2_nombre_troisieme_f_10")
    private String nombreTroisiemeF10;

    @Column(name = "st2_nombre_troisieme_g_11")
    private String nombreTroisiemeG11;

    @Column(name = "st2_nombre_troisieme_f_11")
    private String nombreTroisiemeF11;

    @Column(name = "st2_nombre_troisieme_g_plus11")
    private String nombreTroisiemeGPlus11;

    @Column(name = "st2_nombre_troisieme_f_plus11")
    private String nombreTroisiemeFPlus11;

    @Column(name = "st2_nombre_troisieme_g_dont_redoublons")
    private String nombreTroisiemeGRedoublons;

    @Column(name = "st2_nombre_troisieme_f_dont_redoublons")
    private String nombreTroisiemeFRedoublons;

    @Column(name = "st2_nombre_troisieme_g_dont_internants")
    private String nombreTroisiemeGInternants;

    @Column(name = "st2_nombre_troisieme_f_dont_internants")
    private String nombreTroisiemeFInternants;

    @Column(name = "st2_nombre_troisieme_g_dont_orphelins")
    private String nombreTroisiemeGOrphelins;

    @Column(name = "st2_nombre_troisieme_f_dont_orphelins")
    private String nombreTroisiemeFOrphelins;

    @Column(name = "st2_nombre_troisieme_g_dont_autochtone")
    private String nombreTroisiemeGAutochtone;

    @Column(name = "st2_nombre_troisieme_f_dont_autochtone")
    private String nombreTroisiemeFAutochtone;

    @Column(name = "st2_nombre_troisieme_g_dont_etrangers")
    private String nombreTroisiemeGEtrangers;

    @Column(name = "st2_nombre_troisieme_f_dont_etrangers")
    private String nombreTroisiemeFEtrangers;

    @Column(name = "st2_nombre_troisieme_g_dont_refugies")
    private String nombreTroisiemeGRefugies;

    @Column(name = "st2_nombre_troisieme_f_dont_refugies")
    private String nombreTroisiemeFRefugies;

    @Column(name = "st2_nombre_troisieme_g_dont_deplaces")
    private String nombreTroisiemeGDeplaces;

    @Column(name = "st2_nombre_troisieme_f_dont_deplaces")
    private String nombreTroisiemeFDeplaces;

    @Column(name = "st2_nombre_troisieme_g_dont_reintegrants")
    private String nombreTroisiemeGReintegrants;

    @Column(name = "st2_nombre_troisieme_f_dont_reintegrants")
    private String nombreTroisiemeFReintegrants;

    @Column(name = "st2_nombre_troisieme_g_dont_avec_handicap")
    private String nombreTroisiemeGAvecHandicap;

    @Column(name = "st2_nombre_troisieme_f_dont_avec_handicap")
    private String nombreTroisiemeFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
