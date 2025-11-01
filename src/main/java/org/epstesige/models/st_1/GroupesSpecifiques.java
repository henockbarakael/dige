package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_groupes_specifiques")
public class GroupesSpecifiques {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    // 1ère année
    @Column(name = "autochtones_garcons_1ere")
    private String autochtonesGarcons1ere;

    @Column(name = "autochtones_filles_1ere")
    private String autochtonesFilles1ere;

    @Column(name = "etrangers_garcons_1ere")
    private String etrangersGarcons1ere;

    @Column(name = "etrangers_filles_1ere")
    private String etrangersFilles1ere;

    @Column(name = "orphelins_garcons_1ere")
    private String orphelinsGarcons1ere;

    @Column(name = "orphelins_filles_1ere")
    private String orphelinsFilles1ere;

    @Column(name = "refugies_garcons_1ere")
    private String refugiesGarcons1ere;

    @Column(name = "refugies_filles_1ere")
    private String refugiesFilles1ere;

    @Column(name = "deplaces_internes_garcons_1ere")
    private String deplacesInternesGarcons1ere;

    @Column(name = "deplaces_internes_filles_1ere")
    private String deplacesInternesFilles1ere;

    @Column(name = "deplaces_externes_garcons_1ere")
    private String deplacesExternesGarcons1ere;

    @Column(name = "deplaces_externes_filles_1ere")
    private String deplacesExternesFilles1ere;

    @Column(name = "reintegrants_garcons_1ere")
    private String reintegrantsGarcons1ere;

    @Column(name = "reintegrants_filles_1ere")
    private String reintegrantsFilles1ere;

    @Column(name = "handicaps_garcons_1ere")
    private String handicapsGarcons1ere;

    @Column(name = "handicaps_filles_1ere")
    private String handicapsFilles1ere;

    // 2ème année
    @Column(name = "autochtones_garcons_2eme")
    private String autochtonesGarcons2eme;

    @Column(name = "autochtones_filles_2eme")
    private String autochtonesFilles2eme;

    @Column(name = "etrangers_garcons_2eme")
    private String etrangersGarcons2eme;

    @Column(name = "etrangers_filles_2eme")
    private String etrangersFilles2eme;

    @Column(name = "orphelins_garcons_2eme")
    private String orphelinsGarcons2eme;

    @Column(name = "orphelins_filles_2eme")
    private String orphelinsFilles2eme;

    @Column(name = "refugies_garcons_2eme")
    private String refugiesGarcons2eme;

    @Column(name = "refugies_filles_2eme")
    private String refugiesFilles2eme;

    @Column(name = "deplaces_internes_garcons_2eme")
    private String deplacesInternesGarcons2eme;

    @Column(name = "deplaces_internes_filles_2eme")
    private String deplacesInternesFilles2eme;

    @Column(name = "deplaces_externes_garcons_2eme")
    private String deplacesExternesGarcons2eme;

    @Column(name = "deplaces_externes_filles_2eme")
    private String deplacesExternesFilles2eme;

    @Column(name = "reintegrants_garcons_2eme")
    private String reintegrantsGarcons2eme;

    @Column(name = "reintegrants_filles_2eme")
    private String reintegrantsFilles2eme;

    @Column(name = "handicaps_garcons_2eme")
    private String handicapsGarcons2eme;

    @Column(name = "handicaps_filles_2eme")
    private String handicapsFilles2eme;

    // 3ème année
    @Column(name = "autochtones_garcons_3eme")
    private String autochtonesGarcons3eme;

    @Column(name = "autochtones_filles_3eme")
    private String autochtonesFilles3eme;

    @Column(name = "etrangers_garcons_3eme")
    private String etrangersGarcons3eme;

    @Column(name = "etrangers_filles_3eme")
    private String etrangersFilles3eme;

    @Column(name = "orphelins_garcons_3eme")
    private String orphelinsGarcons3eme;

    @Column(name = "orphelins_filles_3eme")
    private String orphelinsFilles3eme;

    @Column(name = "refugies_garcons_3eme")
    private String refugiesGarcons3eme;

    @Column(name = "refugies_filles_3eme")
    private String refugiesFilles3eme;

    @Column(name = "deplaces_internes_garcons_3eme")
    private String deplacesInternesGarcons3eme;

    @Column(name = "deplaces_internes_filles_3eme")
    private String deplacesInternesFilles3eme;

    @Column(name = "deplaces_externes_garcons_3eme")
    private String deplacesExternesGarcons3eme;

    @Column(name = "deplaces_externes_filles_3eme")
    private String deplacesExternesFilles3eme;

    @Column(name = "reintegrants_garcons_3eme")
    private String reintegrantsGarcons3eme;

    @Column(name = "reintegrants_filles_3eme")
    private String reintegrantsFilles3eme;

    @Column(name = "handicaps_garcons_3eme")
    private String handicapsGarcons3eme;

    @Column(name = "handicaps_filles_3eme")
    private String handicapsFilles3eme;

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAutochtonesGarcons1ere() {
        return autochtonesGarcons1ere;
    }

    public void setAutochtonesGarcons1ere(String autochtonesGarcons1ere) {
        this.autochtonesGarcons1ere = autochtonesGarcons1ere;
    }

    public String getAutochtonesFilles1ere() {
        return autochtonesFilles1ere;
    }

    public void setAutochtonesFilles1ere(String autochtonesFilles1ere) {
        this.autochtonesFilles1ere = autochtonesFilles1ere;
    }

    public String getEtrangersGarcons1ere() {
        return etrangersGarcons1ere;
    }

    public void setEtrangersGarcons1ere(String etrangersGarcons1ere) {
        this.etrangersGarcons1ere = etrangersGarcons1ere;
    }

    public String getEtrangersFilles1ere() {
        return etrangersFilles1ere;
    }

    public void setEtrangersFilles1ere(String etrangersFilles1ere) {
        this.etrangersFilles1ere = etrangersFilles1ere;
    }

    public String getOrphelinsGarcons1ere() {
        return orphelinsGarcons1ere;
    }

    public void setOrphelinsGarcons1ere(String orphelinsGarcons1ere) {
        this.orphelinsGarcons1ere = orphelinsGarcons1ere;
    }

    public String getOrphelinsFilles1ere() {
        return orphelinsFilles1ere;
    }

    public void setOrphelinsFilles1ere(String orphelinsFilles1ere) {
        this.orphelinsFilles1ere = orphelinsFilles1ere;
    }

    public String getRefugiesGarcons1ere() {
        return refugiesGarcons1ere;
    }

    public void setRefugiesGarcons1ere(String refugiesGarcons1ere) {
        this.refugiesGarcons1ere = refugiesGarcons1ere;
    }

    public String getRefugiesFilles1ere() {
        return refugiesFilles1ere;
    }

    public void setRefugiesFilles1ere(String refugiesFilles1ere) {
        this.refugiesFilles1ere = refugiesFilles1ere;
    }

    public String getDeplacesInternesGarcons1ere() {
        return deplacesInternesGarcons1ere;
    }

    public void setDeplacesInternesGarcons1ere(String deplacesInternesGarcons1ere) {
        this.deplacesInternesGarcons1ere = deplacesInternesGarcons1ere;
    }

    public String getDeplacesInternesFilles1ere() {
        return deplacesInternesFilles1ere;
    }

    public void setDeplacesInternesFilles1ere(String deplacesInternesFilles1ere) {
        this.deplacesInternesFilles1ere = deplacesInternesFilles1ere;
    }

    public String getDeplacesExternesGarcons1ere() {
        return deplacesExternesGarcons1ere;
    }

    public void setDeplacesExternesGarcons1ere(String deplacesExternesGarcons1ere) {
        this.deplacesExternesGarcons1ere = deplacesExternesGarcons1ere;
    }

    public String getDeplacesExternesFilles1ere() {
        return deplacesExternesFilles1ere;
    }

    public void setDeplacesExternesFilles1ere(String deplacesExternesFilles1ere) {
        this.deplacesExternesFilles1ere = deplacesExternesFilles1ere;
    }

    public String getReintegrantsGarcons1ere() {
        return reintegrantsGarcons1ere;
    }

    public void setReintegrantsGarcons1ere(String reintegrantsGarcons1ere) {
        this.reintegrantsGarcons1ere = reintegrantsGarcons1ere;
    }

    public String getReintegrantsFilles1ere() {
        return reintegrantsFilles1ere;
    }

    public void setReintegrantsFilles1ere(String reintegrantsFilles1ere) {
        this.reintegrantsFilles1ere = reintegrantsFilles1ere;
    }

    public String getHandicapsGarcons1ere() {
        return handicapsGarcons1ere;
    }

    public void setHandicapsGarcons1ere(String handicapsGarcons1ere) {
        this.handicapsGarcons1ere = handicapsGarcons1ere;
    }

    public String getHandicapsFilles1ere() {
        return handicapsFilles1ere;
    }

    public void setHandicapsFilles1ere(String handicapsFilles1ere) {
        this.handicapsFilles1ere = handicapsFilles1ere;
    }

    public String getAutochtonesGarcons2eme() {
        return autochtonesGarcons2eme;
    }

    public void setAutochtonesGarcons2eme(String autochtonesGarcons2eme) {
        this.autochtonesGarcons2eme = autochtonesGarcons2eme;
    }

    public String getAutochtonesFilles2eme() {
        return autochtonesFilles2eme;
    }

    public void setAutochtonesFilles2eme(String autochtonesFilles2eme) {
        this.autochtonesFilles2eme = autochtonesFilles2eme;
    }

    public String getEtrangersGarcons2eme() {
        return etrangersGarcons2eme;
    }

    public void setEtrangersGarcons2eme(String etrangersGarcons2eme) {
        this.etrangersGarcons2eme = etrangersGarcons2eme;
    }

    public String getEtrangersFilles2eme() {
        return etrangersFilles2eme;
    }

    public void setEtrangersFilles2eme(String etrangersFilles2eme) {
        this.etrangersFilles2eme = etrangersFilles2eme;
    }

    public String getOrphelinsGarcons2eme() {
        return orphelinsGarcons2eme;
    }

    public void setOrphelinsGarcons2eme(String orphelinsGarcons2eme) {
        this.orphelinsGarcons2eme = orphelinsGarcons2eme;
    }

    public String getOrphelinsFilles2eme() {
        return orphelinsFilles2eme;
    }

    public void setOrphelinsFilles2eme(String orphelinsFilles2eme) {
        this.orphelinsFilles2eme = orphelinsFilles2eme;
    }

    public String getRefugiesGarcons2eme() {
        return refugiesGarcons2eme;
    }

    public void setRefugiesGarcons2eme(String refugiesGarcons2eme) {
        this.refugiesGarcons2eme = refugiesGarcons2eme;
    }

    public String getRefugiesFilles2eme() {
        return refugiesFilles2eme;
    }

    public void setRefugiesFilles2eme(String refugiesFilles2eme) {
        this.refugiesFilles2eme = refugiesFilles2eme;
    }

    public String getDeplacesInternesGarcons2eme() {
        return deplacesInternesGarcons2eme;
    }

    public void setDeplacesInternesGarcons2eme(String deplacesInternesGarcons2eme) {
        this.deplacesInternesGarcons2eme = deplacesInternesGarcons2eme;
    }

    public String getDeplacesInternesFilles2eme() {
        return deplacesInternesFilles2eme;
    }

    public void setDeplacesInternesFilles2eme(String deplacesInternesFilles2eme) {
        this.deplacesInternesFilles2eme = deplacesInternesFilles2eme;
    }

    public String getDeplacesExternesGarcons2eme() {
        return deplacesExternesGarcons2eme;
    }

    public void setDeplacesExternesGarcons2eme(String deplacesExternesGarcons2eme) {
        this.deplacesExternesGarcons2eme = deplacesExternesGarcons2eme;
    }

    public String getDeplacesExternesFilles2eme() {
        return deplacesExternesFilles2eme;
    }

    public void setDeplacesExternesFilles2eme(String deplacesExternesFilles2eme) {
        this.deplacesExternesFilles2eme = deplacesExternesFilles2eme;
    }

    public String getReintegrantsGarcons2eme() {
        return reintegrantsGarcons2eme;
    }

    public void setReintegrantsGarcons2eme(String reintegrantsGarcons2eme) {
        this.reintegrantsGarcons2eme = reintegrantsGarcons2eme;
    }

    public String getReintegrantsFilles2eme() {
        return reintegrantsFilles2eme;
    }

    public void setReintegrantsFilles2eme(String reintegrantsFilles2eme) {
        this.reintegrantsFilles2eme = reintegrantsFilles2eme;
    }

    public String getHandicapsGarcons2eme() {
        return handicapsGarcons2eme;
    }

    public void setHandicapsGarcons2eme(String handicapsGarcons2eme) {
        this.handicapsGarcons2eme = handicapsGarcons2eme;
    }

    public String getHandicapsFilles2eme() {
        return handicapsFilles2eme;
    }

    public void setHandicapsFilles2eme(String handicapsFilles2eme) {
        this.handicapsFilles2eme = handicapsFilles2eme;
    }

    public String getAutochtonesGarcons3eme() {
        return autochtonesGarcons3eme;
    }

    public void setAutochtonesGarcons3eme(String autochtonesGarcons3eme) {
        this.autochtonesGarcons3eme = autochtonesGarcons3eme;
    }

    public String getAutochtonesFilles3eme() {
        return autochtonesFilles3eme;
    }

    public void setAutochtonesFilles3eme(String autochtonesFilles3eme) {
        this.autochtonesFilles3eme = autochtonesFilles3eme;
    }

    public String getEtrangersGarcons3eme() {
        return etrangersGarcons3eme;
    }

    public void setEtrangersGarcons3eme(String etrangersGarcons3eme) {
        this.etrangersGarcons3eme = etrangersGarcons3eme;
    }

    public String getEtrangersFilles3eme() {
        return etrangersFilles3eme;
    }

    public void setEtrangersFilles3eme(String etrangersFilles3eme) {
        this.etrangersFilles3eme = etrangersFilles3eme;
    }

    public String getOrphelinsGarcons3eme() {
        return orphelinsGarcons3eme;
    }

    public void setOrphelinsGarcons3eme(String orphelinsGarcons3eme) {
        this.orphelinsGarcons3eme = orphelinsGarcons3eme;
    }

    public String getOrphelinsFilles3eme() {
        return orphelinsFilles3eme;
    }

    public void setOrphelinsFilles3eme(String orphelinsFilles3eme) {
        this.orphelinsFilles3eme = orphelinsFilles3eme;
    }

    public String getRefugiesGarcons3eme() {
        return refugiesGarcons3eme;
    }

    public void setRefugiesGarcons3eme(String refugiesGarcons3eme) {
        this.refugiesGarcons3eme = refugiesGarcons3eme;
    }

    public String getRefugiesFilles3eme() {
        return refugiesFilles3eme;
    }

    public void setRefugiesFilles3eme(String refugiesFilles3eme) {
        this.refugiesFilles3eme = refugiesFilles3eme;
    }

    public String getDeplacesInternesGarcons3eme() {
        return deplacesInternesGarcons3eme;
    }

    public void setDeplacesInternesGarcons3eme(String deplacesInternesGarcons3eme) {
        this.deplacesInternesGarcons3eme = deplacesInternesGarcons3eme;
    }

    public String getDeplacesInternesFilles3eme() {
        return deplacesInternesFilles3eme;
    }

    public void setDeplacesInternesFilles3eme(String deplacesInternesFilles3eme) {
        this.deplacesInternesFilles3eme = deplacesInternesFilles3eme;
    }

    public String getDeplacesExternesGarcons3eme() {
        return deplacesExternesGarcons3eme;
    }

    public void setDeplacesExternesGarcons3eme(String deplacesExternesGarcons3eme) {
        this.deplacesExternesGarcons3eme = deplacesExternesGarcons3eme;
    }

    public String getDeplacesExternesFilles3eme() {
        return deplacesExternesFilles3eme;
    }

    public void setDeplacesExternesFilles3eme(String deplacesExternesFilles3eme) {
        this.deplacesExternesFilles3eme = deplacesExternesFilles3eme;
    }

    public String getReintegrantsGarcons3eme() {
        return reintegrantsGarcons3eme;
    }

    public void setReintegrantsGarcons3eme(String reintegrantsGarcons3eme) {
        this.reintegrantsGarcons3eme = reintegrantsGarcons3eme;
    }

    public String getReintegrantsFilles3eme() {
        return reintegrantsFilles3eme;
    }

    public void setReintegrantsFilles3eme(String reintegrantsFilles3eme) {
        this.reintegrantsFilles3eme = reintegrantsFilles3eme;
    }

    public String getHandicapsGarcons3eme() {
        return handicapsGarcons3eme;
    }

    public void setHandicapsGarcons3eme(String handicapsGarcons3eme) {
        this.handicapsGarcons3eme = handicapsGarcons3eme;
    }

    public String getHandicapsFilles3eme() {
        return handicapsFilles3eme;
    }

    public void setHandicapsFilles3eme(String handicapsFilles3eme) {
        this.handicapsFilles3eme = handicapsFilles3eme;
    }
}
