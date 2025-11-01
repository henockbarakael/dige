package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Query;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "identification")
public class Identification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "fk_annee_id", nullable = true)
    public Long anneeId;

    @Column(name = "fk_etab_id", nullable = true)
    public Long etablissementId;

    @Column(name = "fk_centre_reg_id", nullable = true)
    public Long centreRegionalId;

    @Column(name = "fk_province_id", nullable = true)
    public Long provinceId;

    @Column(name = "fk_proved_id", nullable = true)
    public Long provedId;

    @Column(name = "fk_territoire_id", nullable = true)
    public Long territoireId;

    @Column(name = "fk_ville_id", nullable = true)
    public Long villeId;

    @Column(name = "sous_proved_id", nullable = true)
    public Long sousProvedId;

    @Column(name = "adresse", nullable = true, length = 191)
    public String adresse;

    @Column(name = "nom_chef_etab", nullable = true, length = 191)
    public String nomChefEtablissement;

    @Column(name = "latitude", nullable = true)
    public String latitude;

    @Column(name = "longitude", nullable = true)
    public String longitude;

    @Column(name = "milieu", nullable = true, length = 191)
    public String milieu;

    @Column(name = "ref_juridique", nullable = true, length = 191)
    public String referenceJuridique;

    @Column(name = "num_secope", nullable = true, length = 191)
    public String numeroSecope;

    @Column(name = "stat_occup_parcel", nullable = true, length = 191)
    public String statutOccupationParcelle;

    @Column(name = "etab_est", nullable = true, length = 191)
    public String etablissementEst;

    @Column(name = "tel_chef_etab", nullable = true, length = 150)
    public String telephoneChefEtablissement;

    @Column(name = "secteur_enseignement", nullable = true, length = 150)
    public String secteurEnseignement;

    @Column(name = "regime_gestion", nullable = true)
    public String regimeGestion;

    @Column(name = "type_enseignement", nullable = true)
    public String typeEnseignement;

    @Column(name = "download", nullable = true)
    public Boolean download;

    @Column(name = "submit", nullable = true)
    public Boolean submit;

    @Column(name = "finished", nullable = true)
    public Boolean finished;

    @Column(name = "released_at")
    public LocalDateTime releasedAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @Column(name = "slug")
    public String slug;

    @Column(name = "center")
    public String center;

    @Column(name = "user_id")
    public Long userId;

    @Column(name = "remplissage")
    public Integer remplissage;

    @Column(name = "code_centre_reg")
    public String codeCentreRegional;

    @Column(name = "denomination")
    public String nomEtab;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getters and Setters
    public Long getAnneeId() {
        return anneeId;
    }

    public void setAnneeId(Long anneeId) {
        this.anneeId = anneeId;
    }

    public Long getEtablissementId() {
        return etablissementId;
    }

    public void setEtablissementId(Long etablissementId) {
        this.etablissementId = etablissementId;
    }

    public Long getCentreRegionalId() {
        return centreRegionalId;
    }

    public void setCentreRegionalId(Long centreRegionalId) {
        this.centreRegionalId = centreRegionalId;
    }

    public Long getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(Long provinceId) {
        this.provinceId = provinceId;
    }

    public Long getProvedId() {
        return provedId;
    }

    public void setProvedId(Long provedId) {
        this.provedId = provedId;
    }

    public Long getTerritoireId() {
        return territoireId;
    }

    public void setTerritoireId(Long territoireId) {
        this.territoireId = territoireId;
    }

    public Long getVilleId() {
        return villeId;
    }

    public void setVilleId(Long villeId) {
        this.villeId = villeId;
    }

    public Long getSousProvedId() {
        return sousProvedId;
    }

    public void setSousProvedId(Long sousProvedId) {
        this.sousProvedId = sousProvedId;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getNomChefEtablissement() {
        return nomChefEtablissement;
    }

    public void setNomChefEtablissement(String nomChefEtablissement) {
        this.nomChefEtablissement = nomChefEtablissement;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getMilieu() {
        return milieu;
    }

    public void setMilieu(String milieu) {
        this.milieu = milieu;
    }

    public String getReferenceJuridique() {
        return referenceJuridique;
    }

    public void setReferenceJuridique(String referenceJuridique) {
        this.referenceJuridique = referenceJuridique;
    }

    public String getNumeroSecope() {
        return numeroSecope;
    }

    public void setNumeroSecope(String numeroSecope) {
        this.numeroSecope = numeroSecope;
    }

    public String getStatutOccupationParcelle() {
        return statutOccupationParcelle;
    }

    public void setStatutOccupationParcelle(String statutOccupationParcelle) {
        this.statutOccupationParcelle = statutOccupationParcelle;
    }

    public String getEtablissementEst() {
        return etablissementEst;
    }

    public void setEtablissementEst(String etablissementEst) {
        this.etablissementEst = etablissementEst;
    }

    public String getTelephoneChefEtablissement() {
        return telephoneChefEtablissement;
    }

    public void setTelephoneChefEtablissement(String telephoneChefEtablissement) {
        this.telephoneChefEtablissement = telephoneChefEtablissement;
    }

    public String getSecteurEnseignement() {
        return secteurEnseignement;
    }

    public void setSecteurEnseignement(String secteurEnseignement) {
        this.secteurEnseignement = secteurEnseignement;
    }

    public String getRegimeGestion() {
        return regimeGestion;
    }

    public void setRegimeGestion(String regimeGestion) {
        this.regimeGestion = regimeGestion;
    }

    public String getTypeEnseignement() {
        return typeEnseignement;
    }

    public void setTypeEnseignement(String typeEnseignement) {
        this.typeEnseignement = typeEnseignement;
    }

    public Boolean getDownload() {
        return download;
    }

    public void setDownload(Boolean download) {
        this.download = download;
    }

    public Boolean getSubmit() {
        return submit;
    }

    public void setSubmit(Boolean submit) {
        this.submit = submit;
    }

    public Boolean getFinished() {
        return finished;
    }

    public void setFinished(Boolean finished) {
        this.finished = finished;
    }

    public LocalDateTime getReleasedAt() {
        return releasedAt;
    }

    public void setReleasedAt(LocalDateTime releasedAt) {
        this.releasedAt = releasedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getCenter() {
        return center;
    }

    public void setCenter(String center) {
        this.center = center;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getRemplissage() {
        return remplissage;
    }

    public void setRemplissage(Integer remplissage) {
        this.remplissage = remplissage;
    }

    public String getCodeCentreRegional() {
        return codeCentreRegional;
    }

    public void setCodeCentreRegional(String codeCentreRegional) {
        this.codeCentreRegional = codeCentreRegional;
    }

    public String getNomEtab() {
        return nomEtab;
    }

    public void setNomEtab(String nomEtab) {
        this.nomEtab = nomEtab;
    }

    // Custom methods
    public static List<Identification> findByEtablissementId(EntityManager em, Long etabId) {
        Query query = em.createQuery("SELECT i FROM Identification i WHERE i.etablissementId = :etabId");
        query.setParameter("etabId", etabId);
        return query.getResultList();
    }

    public static List<Identification> findByAnneeId(EntityManager em, Long anneeId) {
        Query query = em.createQuery("SELECT i FROM Identification i WHERE i.anneeId = :anneeId");
        query.setParameter("anneeId", anneeId);
        return query.getResultList();
    }
}
