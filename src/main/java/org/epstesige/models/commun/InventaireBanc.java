package org.epstesige.models.commun;

import jakarta.persistence.*;
import org.epstesige.models.FormSt;

import com.fasterxml.jackson.annotation.JsonIgnore;

// @Entity
// @Table(name = "inventaire_banc")
// public class InventaireBanc {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne
//     @JoinColumn(name = "form_st_id", nullable = false)
//     @JsonIgnore
//     private FormSt formSt;

//     @Column(name = "banc_1_place_bon_etat")
//     private Integer banc1PlaceBon;

//     @Column(name = "banc_1_place_mauvais_etat")
//     private Integer banc1PlaceMauvais;

//     @Column(name = "banc_2_places_bon_etat")
//     private Integer banc2PlaceBon;

//     @Column(name = "banc_2_places_mauvais_etat")
//     private Integer banc2PlaceMauvais;

//     @Column(name = "banc_3_places_bon_etat")
//     private Integer banc3PlaceBon;

//     @Column(name = "banc_3_places_mauvais_etat")
//     private Integer banc3PlaceMauvais;

//     @Column(name = "banc_4_places_bon_etat")
//     private Integer banc4PlaceBon;

//     @Column(name = "banc_4_places_mauvais_etat")
//     private Integer banc4PlaceMauvais;

//     @Column(name = "banc_plus_4_places_bon_etat")
//     private Integer bancPlus4PlaceBon;

//     @Column(name = "banc_plus_4_places_mauvais_etat")
//     private Integer bancPlus4PlaceMauvais;

//     @Column(name = "total_bon_etat")
//     private Integer totalBonEtat;

//     @Column(name = "total_mauvais_etat")
//     private Integer totalMauvaisEtat;

//     @Column(name = "total_general")
//     private Integer totalGeneral;

//     // Getters et Setters

@Entity
@Table(name = "inventaire_banc")
public class InventaireBanc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true) // ✅ unique
    @JsonIgnore
    private FormSt formSt;

    @Column(name = "banc_1_place_bon_etat")
    private Integer banc1PlaceBon;

    @Column(name = "banc_1_place_mauvais_etat")
    private Integer banc1PlaceMauvais;

    @Column(name = "banc_2_places_bon_etat")
    private Integer banc2PlaceBon;

    @Column(name = "banc_2_places_mauvais_etat")
    private Integer banc2PlaceMauvais;

    @Column(name = "banc_3_places_bon_etat")
    private Integer banc3PlaceBon;

    @Column(name = "banc_3_places_mauvais_etat")
    private Integer banc3PlaceMauvais;

    @Column(name = "banc_4_places_bon_etat")
    private Integer banc4PlaceBon;

    @Column(name = "banc_4_places_mauvais_etat")
    private Integer banc4PlaceMauvais;

    @Column(name = "banc_plus_4_places_bon_etat")
    private Integer bancPlus4PlaceBon;

    @Column(name = "banc_plus_4_places_mauvais_etat")
    private Integer bancPlus4PlaceMauvais;

    @Column(name = "total_bon_etat")
    private Integer totalBonEtat;

    @Column(name = "total_mauvais_etat")
    private Integer totalMauvaisEtat;

    @Column(name = "total_general")
    private Integer totalGeneral;

    // Getters / Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public Integer getBanc1PlaceBon() { return banc1PlaceBon; }
    public void setBanc1PlaceBon(Integer val) { this.banc1PlaceBon = val; }

    public Integer getBanc1PlaceMauvais() { return banc1PlaceMauvais; }
    public void setBanc1PlaceMauvais(Integer val) { this.banc1PlaceMauvais = val; }

    public Integer getBanc2PlaceBon() { return banc2PlaceBon; }
    public void setBanc2PlaceBon(Integer val) { this.banc2PlaceBon = val; }

    public Integer getBanc2PlaceMauvais() { return banc2PlaceMauvais; }
    public void setBanc2PlaceMauvais(Integer val) { this.banc2PlaceMauvais = val; }

    public Integer getBanc3PlaceBon() { return banc3PlaceBon; }
    public void setBanc3PlaceBon(Integer val) { this.banc3PlaceBon = val; }

    public Integer getBanc3PlaceMauvais() { return banc3PlaceMauvais; }
    public void setBanc3PlaceMauvais(Integer val) { this.banc3PlaceMauvais = val; }

    public Integer getBanc4PlaceBon() { return banc4PlaceBon; }
    public void setBanc4PlaceBon(Integer val) { this.banc4PlaceBon = val; }

    public Integer getBanc4PlaceMauvais() { return banc4PlaceMauvais; }
    public void setBanc4PlaceMauvais(Integer val) { this.banc4PlaceMauvais = val; }

    public Integer getBancPlus4PlaceBon() { return bancPlus4PlaceBon; }
    public void setBancPlus4PlaceBon(Integer val) { this.bancPlus4PlaceBon = val; }

    public Integer getBancPlus4PlaceMauvais() { return bancPlus4PlaceMauvais; }
    public void setBancPlus4PlaceMauvais(Integer val) { this.bancPlus4PlaceMauvais = val; }

    public Integer getTotalBonEtat() { return totalBonEtat; }
    public void setTotalBonEtat(Integer totalBonEtat) { this.totalBonEtat = totalBonEtat; }

    public Integer getTotalMauvaisEtat() { return totalMauvaisEtat; }
    public void setTotalMauvaisEtat(Integer totalMauvaisEtat) { this.totalMauvaisEtat = totalMauvaisEtat; }

    public Integer getTotalGeneral() { return totalGeneral; }
    public void setTotalGeneral(Integer totalGeneral) { this.totalGeneral = totalGeneral; }
}
