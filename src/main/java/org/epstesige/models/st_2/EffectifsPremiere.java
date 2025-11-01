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
@Table(name = "st2_effectifs_eleves_premiere")
@Getter
@Setter
public class EffectifsPremiere {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 1ère année
    @Column(name = "st2_nombre_premiere_g_moins6")
    private String nombrePremiereGMoins6;

    @Column(name = "st2_nombre_premiere_f_moins6")
    private String nombrePremiereFMoins6;

    @Column(name = "st2_nombre_premiere_g_6")
    private String nombrePremiereG6;

    @Column(name = "st2_nombre_premiere_f_6")
    private String nombrePremiereF6;

    @Column(name = "st2_nombre_premiere_g_7")
    private String nombrePremiereG7;

    @Column(name = "st2_nombre_premiere_f_7")
    private String nombrePremiereF7;

    @Column(name = "st2_nombre_premiere_g_8")
    private String nombrePremiereG8;

    @Column(name = "st2_nombre_premiere_f_8")
    private String nombrePremiereF8;

    @Column(name = "st2_nombre_premiere_g_9")
    private String nombrePremiereG9;

    @Column(name = "st2_nombre_premiere_f_9")
    private String nombrePremiereF9;

    @Column(name = "st2_nombre_premiere_g_10")
    private String nombrePremiereG10;

    @Column(name = "st2_nombre_premiere_f_10")
    private String nombrePremiereF10;

    @Column(name = "st2_nombre_premiere_g_11")
    private String nombrePremiereG11;

    @Column(name = "st2_nombre_premiere_f_11")
    private String nombrePremiereF11;

    @Column(name = "st2_nombre_premiere_g_plus11")
    private String nombrePremiereGPlus11;

    @Column(name = "st2_nombre_premiere_f_plus11")
    private String nombrePremiereFPlus11;

    @Column(name = "st2_nombre_premiere_g_dont_redoublons")
    private String nombrePremiereGRedoublons;

    @Column(name = "st2_nombre_premiere_f_dont_redoublons")
    private String nombrePremiereFRedoublons;

    @Column(name = "st2_nombre_premiere_g_dont_internants")
    private String nombrePremiereGInternants;

    @Column(name = "st2_nombre_premiere_f_dont_internants")
    private String nombrePremiereFInternants;

    @Column(name = "st2_nombre_premiere_g_dont_orphelins")
    private String nombrePremiereGOrphelins;

    @Column(name = "st2_nombre_premiere_f_dont_orphelins")
    private String nombrePremiereFOrphelins;

    @Column(name = "st2_nombre_premiere_g_dont_autochtone")
    private String nombrePremiereGAutochtone;

    @Column(name = "st2_nombre_premiere_f_dont_autochtone")
    private String nombrePremiereFAutochtone;

    @Column(name = "st2_nombre_premiere_g_dont_etrangers")
    private String nombrePremiereGEtrangers;

    @Column(name = "st2_nombre_premiere_f_dont_etrangers")
    private String nombrePremiereFEtrangers;

    @Column(name = "st2_nombre_premiere_g_dont_refugies")
    private String nombrePremiereGRefugies;

    @Column(name = "st2_nombre_premiere_f_dont_refugies")
    private String nombrePremiereFRefugies;

    @Column(name = "st2_nombre_premiere_g_dont_deplaces")
    private String nombrePremiereGDeplaces;

    @Column(name = "st2_nombre_premiere_f_dont_deplaces")
    private String nombrePremiereFDeplaces;

    @Column(name = "st2_nombre_premiere_g_dont_reintegrants")
    private String nombrePremiereGReintegrants;

    @Column(name = "st2_nombre_premiere_f_dont_reintegrants")
    private String nombrePremiereFReintegrants;

    @Column(name = "st2_nombre_premiere_g_dont_avec_handicap")
    private String nombrePremiereGAvecHandicap;

    @Column(name = "st2_nombre_premiere_f_dont_avec_handicap")
    private String nombrePremiereFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
