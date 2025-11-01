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
@Table(name = "st2_effectifs_eleves_quatrieme")
@Getter
@Setter
public class EffectifsQuatrieme {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;
    // 4ème année
    @Column(name = "st2_nombre_quatrieme_g_7")
    private String nombreQuatriemeG7;

    @Column(name = "st2_nombre_quatrieme_f_7")
    private String nombreQuatriemeF7;

    @Column(name = "st2_nombre_quatrieme_g_8")
    private String nombreQuatriemeG8;

    @Column(name = "st2_nombre_quatrieme_f_8")
    private String nombreQuatriemeF8;

    @Column(name = "st2_nombre_quatrieme_g_9")
    private String nombreQuatriemeG9;

    @Column(name = "st2_nombre_quatrieme_f_9")
    private String nombreQuatriemeF9;

    @Column(name = "st2_nombre_quatrieme_g_10")
    private String nombreQuatriemeG10;

    @Column(name = "st2_nombre_quatrieme_f_10")
    private String nombreQuatriemeF10;

    @Column(name = "st2_nombre_quatrieme_g_11")
    private String nombreQuatriemeG11;

    @Column(name = "st2_nombre_quatrieme_f_11")
    private String nombreQuatriemeF11;

    @Column(name = "st2_nombre_quatrieme_g_plus11")
    private String nombreQuatriemeGPlus11;

    @Column(name = "st2_nombre_quatrieme_f_plus11")
    private String nombreQuatriemeFPlus11;

    @Column(name = "st2_nombre_quatrieme_g_dont_redoublons")
    private String nombreQuatriemeGRedoublons;

    @Column(name = "st2_nombre_quatrieme_f_dont_redoublons")
    private String nombreQuatriemeFRedoublons;

    @Column(name = "st2_nombre_quatrieme_g_dont_internants")
    private String nombreQuatriemeGInternants;

    @Column(name = "st2_nombre_quatrieme_f_dont_internants")
    private String nombreQuatriemeFInternants;

    @Column(name = "st2_nombre_quatrieme_g_dont_orphelins")
    private String nombreQuatriemeGOrphelins;

    @Column(name = "st2_nombre_quatrieme_f_dont_orphelins")
    private String nombreQuatriemeFOrphelins;

    @Column(name = "st2_nombre_quatrieme_g_dont_autochtone")
    private String nombreQuatriemeGAutochtone;

    @Column(name = "st2_nombre_quatrieme_f_dont_autochtone")
    private String nombreQuatriemeFAutochtone;

    @Column(name = "st2_nombre_quatrieme_g_dont_etrangers")
    private String nombreQuatriemeGEtrangers;

    @Column(name = "st2_nombre_quatrieme_f_dont_etrangers")
    private String nombreQuatriemeFEtrangers;

    @Column(name = "st2_nombre_quatrieme_g_dont_refugies")
    private String nombreQuatriemeGRefugies;

    @Column(name = "st2_nombre_quatrieme_f_dont_refugies")
    private String nombreQuatriemeFRefugies;

    @Column(name = "st2_nombre_quatrieme_g_dont_deplaces")
    private String nombreQuatriemeGDeplaces;

    @Column(name = "st2_nombre_quatrieme_f_dont_deplaces")
    private String nombreQuatriemeFDeplaces;

    @Column(name = "st2_nombre_quatrieme_g_dont_reintegrants")
    private String nombreQuatriemeGReintegrants;

    @Column(name = "st2_nombre_quatrieme_f_dont_reintegrants")
    private String nombreQuatriemeFReintegrants;

    @Column(name = "st2_nombre_quatrieme_g_dont_avec_handicap")
    private String nombreQuatriemeGAvecHandicap;

    @Column(name = "st2_nombre_quatrieme_f_dont_avec_handicap")
    private String nombreQuatriemeFAvecHandicap;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
