package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st2_equipements_ateliers_ou_laboratoires")
public class EquipementsAteliersOuLaboratoires {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st2_NomEquipement")
    private String nomEquipement;

    @Column(name = "st2_TypeAtelierOuLabo")
    private String typeAtelierOuLabo;

    @Column(name = "st2_NombreEquipementsBon")
    private String nombreEquipementsBon;

    @Column(name = "st2_NombreEquipemenstMauvais")
    private String nombreEquipemenstMauvais;

    // Getters et Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
