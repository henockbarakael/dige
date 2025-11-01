package org.epstesige.models.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.Identification;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "localisation_administrative")
public class LocalisationAdministrative {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    // @ManyToOne
    // @JoinColumn(name = "identification_id", nullable = true)
    // private Identification identification;

    @Column(name = "annee")
    private String annee;

    @Column(name = "province")
    private String province;

    @Column(name = "ville")
    private String ville;

    @Column(name = "territoire_commune")
    private String territoireCommune;

    @Column(name = "secteur")
    private String secteur;

    @Column(name = "territoire")
    private String territoire;

    @Column(name = "village")
    private String village;

    @Column(name = "province_educationnelle")
    private String provinceEducationnelle;

    @Column(name = "sous_division")
    private String sousDivision;

    @Column(name = "code_adm_ets")
    private String codeAdmEts;

    @Column(name = "code_adm_ets_auto")
    private String codeAdmEtsAuto;

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public String getAnnee() { return annee; }
    public void setAnnee(String annee) { this.annee = annee; }
    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }
    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }
    public String getTerritoireCommune() { return territoireCommune; }
    public void setTerritoireCommune(String territoireCommune) { this.territoireCommune = territoireCommune; }
    public String getSecteur() { return secteur; }
    public void setSecteur(String secteur) { this.secteur = secteur; }
    public String getTerritoire() { return territoire; }
    public void setTerritoire(String territoire) { this.territoire = territoire; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getProvinceEducationnelle() { return provinceEducationnelle; }
    public void setProvinceEducationnelle(String provinceEducationnelle) { this.provinceEducationnelle = provinceEducationnelle; }
    public String getSousDivision() { return sousDivision; }
    public void setSousDivision(String sousDivision) { this.sousDivision = sousDivision; }
    public String getCodeAdmEts() { return codeAdmEts; }
    public void setCodeAdmEts(String codeAdmEts) { this.codeAdmEts = codeAdmEts; }
    public String getCodeAdmEtsAuto() { return codeAdmEtsAuto; }
    public void setCodeAdmEtsAuto(String codeAdmEtsAuto) { this.codeAdmEtsAuto = codeAdmEtsAuto; }
    // public Identification getIdentification() {
    // return identification;
    // }

    // public void setIdentification(Identification identification) {
    // this.identification = identification;
    // }
}
