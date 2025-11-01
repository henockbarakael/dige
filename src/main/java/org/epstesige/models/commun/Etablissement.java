package org.epstesige.models.commun;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import org.epstesige.models.*;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

@Entity
@Table(name = "etablissement")
public class Etablissement extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nomEtablissement")
    public String libelle;

    public String adresseEtablissement;
    public String telephoneEtablissement;
    public String nomChefEtablissement;

    public Long anneeId;
    public Long provinceId;
    public Long provedId;
    public Long sousProvedId;
    public Long territoireId;

    @Column(name = "type_enseignement")
    public String typeEnseignement;

    @Column(name = "identification_id")
    public Long identificationId;

    @Column(name = "isActive")
    public Boolean isActive = Boolean.TRUE; // <-- optionnel mais aligné au DDL

    @Column(name = "isDeleted")
    public Boolean isDeleted = Boolean.FALSE;

    @Column(name = "createdAt")
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null)
            createdAt = LocalDateTime.now();
        if (isActive == null)
            isActive = Boolean.TRUE;
        if (isDeleted == null)
            isDeleted = Boolean.FALSE;
    }

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "informations_generale_id")
    private InformationsGenerale informationsGenerale;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "localisation_administrative_id")
    private LocalisationAdministrative localisationAdministrative;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "localisation_scolaire_id")
    private LocalisationScolaire localisationScolaire;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "reference_juridique_id")
    private ReferenceJuridique referenceJuridique;


    @OneToOne(mappedBy = "etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private FormSt formSt;

    // Getters & Setters
    public Long getId() { return id; }

    public String getTypeEnseignement() {
        return typeEnseignement;
    }

    public void setTypeEnseignement(String typeEnseignement) {
        this.typeEnseignement = typeEnseignement;
    }

    public String getNomChefEtablissement() {
        return nomChefEtablissement;
    }

    public void setNomChefEtablissement(String nomChefEtablissement) {
        this.nomChefEtablissement = nomChefEtablissement;
    }

    public String getNomEtablissement() { return libelle; }
    public void setNomEtablissement(String nomEtablissement) { this.libelle = nomEtablissement; }

    public String getAdresseEtablissement() { return adresseEtablissement; }
    public void setAdresseEtablissement(String adresseEtablissement) { this.adresseEtablissement = adresseEtablissement; }

    public String getTelephoneEtablissement() { return telephoneEtablissement; }
    public void setTelephoneEtablissement(String telephoneEtablissement) { this.telephoneEtablissement = telephoneEtablissement; }

    public Long getAnneeId() { return anneeId; }
    public void setAnneeId(Long anneeId) { this.anneeId = anneeId; }

    public Long getProvinceId() { return provinceId; }
    public void setProvinceId(Long provinceId) { this.provinceId = provinceId; }

    public Long getTerritoireId() { return territoireId; }
    public void setTerritoireId(Long territoireId) { this.territoireId = territoireId; }

    public Long getProvedId() { return provedId; }
    public void setProvedId(Long provedId) { this.provedId = provedId; }

    public Long getSousProvedId() { return sousProvedId; }
    public void setSousProvedId(Long sousProvedId) { this.sousProvedId = sousProvedId; }

    public InformationsGenerale getInformationsGenerale() { return informationsGenerale; }
    public void setInformationsGenerale(InformationsGenerale informationsGenerale) { this.informationsGenerale = informationsGenerale; }

    public LocalisationAdministrative getLocalisationAdministrative() { return localisationAdministrative; }
    public void setLocalisationAdministrative(LocalisationAdministrative localisationAdministrative) { this.localisationAdministrative = localisationAdministrative; }

    public LocalisationScolaire getLocalisationScolaire() { return localisationScolaire; }
    public void setLocalisationScolaire(LocalisationScolaire localisationScolaire) { this.localisationScolaire = localisationScolaire; }

    public ReferenceJuridique getReferenceJuridique() { return referenceJuridique; }
    public void setReferenceJuridique(ReferenceJuridique referenceJuridique) { this.referenceJuridique = referenceJuridique; }

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

}
