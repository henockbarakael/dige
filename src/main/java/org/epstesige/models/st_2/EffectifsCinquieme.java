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
@Table(name = "st2_effectifs_eleves_cinquieme")
@Getter
@Setter
public class EffectifsCinquieme {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 5ème année
    @Column(name = "st2_nombre_cinquieme_g_8")
    private String nombreCinquiemeG8;

    @Column(name = "st2_nombre_cinquieme_f_8")
    private String nombreCinquiemeF8;

    @Column(name = "st2_nombre_cinquieme_g_9")
    private String nombreCinquiemeG9;

    @Column(name = "st2_nombre_cinquieme_f_9")
    private String nombreCinquiemeF9;

    @Column(name = "st2_nombre_cinquieme_g_10")
    private String nombreCinquiemeG10;

    @Column(name = "st2_nombre_cinquieme_f_10")
    private String nombreCinquiemeF10;

    @Column(name = "st2_nombre_cinquieme_g_11")
    private String nombreCinquiemeG11;

    @Column(name = "st2_nombre_cinquieme_f_11")
    private String nombreCinquiemeF11;

    @Column(name = "st2_nombre_cinquieme_g_plus11")
    private String nombreCinquiemeGPlus11;

    @Column(name = "st2_nombre_cinquieme_f_plus11")
    private String nombreCinquiemeFPlus11;

    @Column(name = "st2_nombre_cinquieme_g_dont_redoublons")
    private String nombreCinquiemeGRedoublons;

    @Column(name = "st2_nombre_cinquieme_f_dont_redoublons")
    private String nombreCinquiemeFRedoublons;

    @Column(name = "st2_nombre_cinquieme_g_dont_internants")
    private String nombreCinquiemeGInternants;

    @Column(name = "st2_nombre_cinquieme_f_dont_internants")
    private String nombreCinquiemeFInternants;

    @Column(name = "st2_nombre_cinquieme_g_dont_orphelins")
    private String nombreCinquiemeGOrphelins;

    @Column(name = "st2_nombre_cinquieme_f_dont_orphelins")
    private String nombreCinquiemeFOrphelins;

    @Column(name = "st2_nombre_cinquieme_g_dont_autochtone")
    private String nombreCinquiemeGAutochtone;

    @Column(name = "st2_nombre_cinquieme_f_dont_autochtone")
    private String nombreCinquiemeFAutochtone;

    @Column(name = "st2_nombre_cinquieme_g_dont_etrangers")
    private String nombreCinquiemeGEtrangers;

    @Column(name = "st2_nombre_cinquieme_f_dont_etrangers")
    private String nombreCinquiemeFEtrangers;

    @Column(name = "st2_nombre_cinquieme_g_dont_refugies")
    private String nombreCinquiemeGRefugies;

    @Column(name = "st2_nombre_cinquieme_f_dont_refugies")
    private String nombreCinquiemeFRefugies;

    @Column(name = "st2_nombre_cinquieme_g_dont_deplaces")
    private String nombreCinquiemeGDeplaces;

    @Column(name = "st2_nombre_cinquieme_f_dont_deplaces")
    private String nombreCinquiemeFDeplaces;

    @Column(name = "st2_nombre_cinquieme_g_dont_reintegrants")
    private String nombreCinquiemeGReintegrants;

    @Column(name = "st2_nombre_cinquieme_f_dont_reintegrants")
    private String nombreCinquiemeFReintegrants;

    @Column(name = "st2_nombre_cinquieme_g_dont_avec_handicap")
    private String nombreCinquiemeGAvecHandicap;

    @Column(name = "st2_nombre_cinquieme_f_dont_avec_handicap")
    private String nombreCinquiemeFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
