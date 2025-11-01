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
@Table(name = "st2_effectifs_eleves_preprimaire")
@Getter
@Setter
public class EffectifsPreprimaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // Préprimaire
    @Column(name = "st2_nombre_preprimaire_g_moins6")
    private String nombrePreprimaireGMoins6;

    @Column(name = "st2_nombre_preprimaire_f_moins6")
    private String nombrePreprimaireFMoins6;

    @Column(name = "st2_nombre_preprimaire_g_6")
    private String nombrePreprimaireG6;

    @Column(name = "st2_nombre_preprimaire_f_6")
    private String nombrePreprimaireF6;

    @Column(name = "st2_nombre_preprimaire_g_7")
    private String nombrePreprimaireG7;

    @Column(name = "st2_nombre_preprimaire_f_7")
    private String nombrePreprimaireF7;

    @Column(name = "st2_nombre_preprimaire_g_8")
    private String nombrePreprimaireG8;

    @Column(name = "st2_nombre_preprimaire_f_8")
    private String nombrePreprimaireF8;

    @Column(name = "st2_nombre_preprimaire_g_9")
    private String nombrePreprimaireG9;

    @Column(name = "st2_nombre_preprimaire_f_9")
    private String nombrePreprimaireF9;

    @Column(name = "st2_nombre_preprimaire_g_10")
    private String nombrePreprimaireG10;

    @Column(name = "st2_nombre_preprimaire_f_10")
    private String nombrePreprimaireF10;

    @Column(name = "st2_nombre_preprimaire_g_11")
    private String nombrePreprimaireG11;

    @Column(name = "st2_nombre_preprimaire_f_11")
    private String nombrePreprimaireF11;

    @Column(name = "st2_nombre_preprimaire_g_plus11")
    private String nombrePreprimaireGPlus11;

    @Column(name = "st2_nombre_preprimaire_f_plus11")
    private String nombrePreprimaireFPlus11;

    @Column(name = "st2_nombre_preprimaire_g_dont_redoublons")
    private String nombrePreprimaireGRedoublons;

    @Column(name = "st2_nombre_preprimaire_f_dont_redoublons")
    private String nombrePreprimaireFRedoublons;

    @Column(name = "st2_nombre_preprimaire_g_dont_internants")
    private String nombrePreprimaireGInternants;

    @Column(name = "st2_nombre_preprimaire_f_dont_internants")
    private String nombrePreprimaireFInternants;

    @Column(name = "st2_nombre_preprimaire_g_dont_orphelins")
    private String nombrePreprimaireGOrphelins;

    @Column(name = "st2_nombre_preprimaire_f_dont_orphelins")
    private String nombrePreprimaireFOrphelins;

    @Column(name = "st2_nombre_preprimaire_g_dont_autochtone")
    private String nombrePreprimaireGAutochtone;

    @Column(name = "st2_nombre_preprimaire_f_dont_autochtone")
    private String nombrePreprimaireFAutochtone;

    @Column(name = "st2_nombre_preprimaire_g_dont_etrangers")
    private String nombrePreprimaireGEtrangers;

    @Column(name = "st2_nombre_preprimaire_f_dont_etrangers")
    private String nombrePreprimaireFEtrangers;

    @Column(name = "st2_nombre_preprimaire_g_dont_refugies")
    private String nombrePreprimaireGRefugies;

    @Column(name = "st2_nombre_preprimaire_f_dont_refugies")
    private String nombrePreprimaireFRefugies;

    @Column(name = "st2_nombre_preprimaire_g_dont_deplaces")
    private String nombrePreprimaireGDeplaces;

    @Column(name = "st2_nombre_preprimaire_f_dont_deplaces")
    private String nombrePreprimaireFDeplaces;

    @Column(name = "st2_nombre_preprimaire_g_dont_reintegrants")
    private String nombrePreprimaireGReintegrants;

    @Column(name = "st2_nombre_preprimaire_f_dont_reintegrants")
    private String nombrePreprimaireFReintegrants;

    @Column(name = "st2_nombre_preprimaire_g_dont_avec_handicap")
    private String nombrePreprimaireGAvecHandicap;

    @Column(name = "st2_nombre_preprimaire_f_dont_avec_handicap")
    private String nombrePreprimaireFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
