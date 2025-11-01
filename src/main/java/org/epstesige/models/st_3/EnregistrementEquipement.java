package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Etablissement;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_enregistrement_equipement")
public class EnregistrementEquipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "TypeAtelierOuLabo")
    private String typeAtelierOuLabo;

    @Column(name = "NomEquipement")
    private String nomEquipement;

    @Column(name = "NombreEquipementsBon")
    private Integer nombreEquipementsBon;

    @Column(name = "NombreEquipementsMauvais")
    private Integer nombreEquipementsMauvais;

    // Getters and Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    
}