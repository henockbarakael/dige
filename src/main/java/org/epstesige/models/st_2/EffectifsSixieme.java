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
@Table(name = "st2_effectifs_eleves_sixieme")
@Getter
@Setter
public class EffectifsSixieme {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 6ème année
    @Column(name = "st2_nombre_sixieme_g_9")
    private String nombreSixiemeG9;

    @Column(name = "st2_nombre_sixieme_f_9")
    private String nombreSixiemeF9;

    @Column(name = "st2_nombre_sixieme_g_10")
    private String nombreSixiemeG10;

    @Column(name = "st2_nombre_sixieme_f_10")
    private String nombreSixiemeF10;

    @Column(name = "st2_nombre_sixieme_g_11")
    private String nombreSixiemeG11;

    @Column(name = "st2_nombre_sixieme_f_11")
    private String nombreSixiemeF11;

    @Column(name = "st2_nombre_sixieme_g_plus11")
    private String nombreSixiemeGPlus11;

    @Column(name = "st2_nombre_sixieme_f_plus11")
    private String nombreSixiemeFPlus11;

    @Column(name = "st2_nombre_sixieme_g_dont_redoublons")
    private String nombreSixiemeGRedoublons;

    @Column(name = "st2_nombre_sixieme_f_dont_redoublons")
    private String nombreSixiemeFRedoublons;

    @Column(name = "st2_nombre_sixieme_g_dont_internants")
    private String nombreSixiemeGInternants;

    @Column(name = "st2_nombre_sixieme_f_dont_internants")
    private String nombreSixiemeFInternants;

    @Column(name = "st2_nombre_sixieme_g_dont_orphelins")
    private String nombreSixiemeGOrphelins;

    @Column(name = "st2_nombre_sixieme_f_dont_orphelins")
    private String nombreSixiemeFOrphelins;

    @Column(name = "st2_nombre_sixieme_g_dont_autochtone")
    private String nombreSixiemeGAutochtone;

    @Column(name = "st2_nombre_sixieme_f_dont_autochtone")
    private String nombreSixiemeFAutochtone;

    @Column(name = "st2_nombre_sixieme_g_dont_etrangers")
    private String nombreSixiemeGEtrangers;

    @Column(name = "st2_nombre_sixieme_f_dont_etrangers")
    private String nombreSixiemeFEtrangers;

    @Column(name = "st2_nombre_sixieme_g_dont_refugies")
    private String nombreSixiemeGRefugies;

    @Column(name = "st2_nombre_sixieme_f_dont_refugies")
    private String nombreSixiemeFRefugies;

    @Column(name = "st2_nombre_sixieme_g_dont_deplaces")
    private String nombreSixiemeGDeplaces;

    @Column(name = "st2_nombre_sixieme_f_dont_deplaces")
    private String nombreSixiemeFDeplaces;

    @Column(name = "st2_nombre_sixieme_g_dont_reintegrants")
    private String nombreSixiemeGReintegrants;

    @Column(name = "st2_nombre_sixieme_f_dont_reintegrants")
    private String nombreSixiemeFReintegrants;

    @Column(name = "st2_nombre_sixieme_g_dont_avec_handicap")
    private String nombreSixiemeGAvecHandicap;

    @Column(name = "st2_nombre_sixieme_f_dont_avec_handicap")
    private String nombreSixiemeFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
