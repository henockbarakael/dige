package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.epstesige.models.FormSt;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_nombre_locaux_caracteristique_etat_nature_toillette")
public class NombreLocauxCaracteristiqueEtatNatureToillette {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // Salles de cours
    @Column(name = "st3_NLoc_Cours_PF_Bon")
    private Integer st3NombreLocauxSalleCoursPailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Cours_PF_Mauv")
    private Integer st3NombreLocauxSalleCoursPailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Cours_DetOcc")
    private Integer st3NombreLocauxSalleCoursDontDetruiteOccupees;

    // Locaux spécialisés
    @Column(name = "st3_NLoc_Spec_PF_Bon")
    private Integer st3NombreLocauxSpecialiseePailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Spec_PF_Mauv")
    private Integer st3NombreLocauxSpecialiseePailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Spec_DetOcc")
    private Integer st3NombreLocauxSpecialiseeDontDetruiteOccupees;

    // Bureaux administratifs
    @Column(name = "st3_NLoc_BurAdm_PF_Bon")
    private Integer st3NombreLocauxBureauAdministratifPailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_BurAdm_PF_Mauv")
    private Integer st3NombreLocauxBureauAdministratifPailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_BurAdm_DetOcc")
    private Integer st3NombreLocauxBureauAdministratifDontDetruiteOccupees;

    // Magasins
    @Column(name = "st3_NLoc_Mag_PF_Bon")
    private Integer st3NombreLocauxMagasinPailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Mag_PF_Mauv")
    private Integer st3NombreLocauxMagasinPailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Mag_DetOcc")
    private Integer st3NombreLocauxMagasinDontDetruiteOccupees;

    // Latrines / WC
    @Column(name = "st3_NLoc_Latrine_PF_Bon")
    private Integer st3NombreLocauxLatrineWCPailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Latrine_PF_Mauv")
    private Integer st3NombreLocauxLatrineWCPailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Latrine_DetOcc")
    private Integer st3NombreLocauxLatrineWCDontDetruiteOccupees;

    // Laboratoires
    @Column(name = "st3_NLoc_Labo_PF_Bon")
    private Integer st3NombreLocauxLaboratoirePailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Labo_PF_Mauv")
    private Integer st3NombreLocauxLaboratoirePailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Labo_DetOcc")
    private Integer st3NombreLocauxLaboratoireDontDetruiteOccupees;

    // Autres locaux
    @Column(name = "st3_NLoc_Autres_PF_Bon")
    private Integer st3NombreLocauxAutresPailleFeuillageBonEtat;

    @Column(name = "st3_NLoc_Autres_PF_Mauv")
    private Integer st3NombreLocauxAutresPailleFeuillageMauvaisEtat;

    @Column(name = "st3_NLoc_Autres_DetOcc")
    private Integer st3NombreLocauxAutresDontDetruiteOccupees;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
