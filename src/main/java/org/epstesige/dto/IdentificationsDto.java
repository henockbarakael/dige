package org.epstesige.dto;

import org.epstesige.models.Identification;

public class IdentificationsDto {
    private Long id;
    private Long anneeId;
    private Long etablissementId;
    private Long centreRegionalId;
    private Long provinceId;
    private Long provedId;
    private Long territoireId;
    private Long villeId;
    private Long sousProvedId;
    private String adresse;
    private String nomChefEtablissement;
    private String latitude;
    private String longitude;
    private String milieu;
    private String referenceJuridique;
    private String numeroSecope;
    private String statutOccupationParcelle;
    private String etablissementEst;
    private String telephoneChefEtablissement;
    private String secteurEnseignement;
    private String regimeGestion;
    private String typeEnseignement;
    private boolean download;
    private boolean submit;
    private boolean finished;
    private String releasedAt;
    private String updatedAt;
    private String slug;
    private String center;
    private Long userId;

    // Dénominations
    private String province;
    private String proved;
    private String territoire;
    private String territoire_commune_ville;
    private String sousProved;
    private String anneeScolaireLabel;
    private String centreRegroupement;

    public static IdentificationsDto fromEntity(Identification identification) {
        if (identification == null)
            return null;

        IdentificationsDto dto = new IdentificationsDto();
        dto.setId(identification.id);
        dto.setAnneeId(identification.anneeId);
        dto.setEtablissementId(identification.etablissementId);
        dto.setCentreRegionalId(identification.centreRegionalId);
        dto.setProvinceId(identification.provinceId);
        dto.setProvedId(identification.provedId);
        dto.setTerritoireId(identification.territoireId);
        dto.setVilleId(identification.villeId);
        dto.setSousProvedId(identification.sousProvedId);
        dto.setAdresse(identification.adresse);
        dto.setNomChefEtablissement(identification.nomChefEtablissement);
        dto.setLatitude(identification.latitude);
        dto.setLongitude(identification.longitude);
        dto.setMilieu(identification.milieu);
        dto.setReferenceJuridique(identification.referenceJuridique);
        dto.setNumeroSecope(identification.numeroSecope);
        dto.setStatutOccupationParcelle(identification.statutOccupationParcelle);
        dto.setEtablissementEst(identification.etablissementEst);
        dto.setTelephoneChefEtablissement(identification.telephoneChefEtablissement);
        dto.setSecteurEnseignement(identification.secteurEnseignement);
        dto.setRegimeGestion(identification.regimeGestion);
        dto.setTypeEnseignement(identification.typeEnseignement);
        dto.setDownload(identification.download != null ? identification.download : false);
        dto.setSubmit(identification.submit != null ? identification.submit : false);
        dto.setFinished(identification.finished != null ? identification.finished : false);
        dto.setReleasedAt(identification.releasedAt != null ? identification.releasedAt.toString() : null);
        dto.setUpdatedAt(identification.updatedAt != null ? identification.updatedAt.toString() : null);
        dto.setSlug(identification.slug);
        dto.setCenter(identification.center);
        dto.setUserId(identification.userId);

        return dto;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public boolean isDownload() {
        return download;
    }

    public void setDownload(boolean download) {
        this.download = download;
    }

    public boolean isSubmit() {
        return submit;
    }

    public void setSubmit(boolean submit) {
        this.submit = submit;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public String getReleasedAt() {
        return releasedAt;
    }

    public void setReleasedAt(String releasedAt) {
        this.releasedAt = releasedAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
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

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getProved() {
        return proved;
    }

    public void setProved(String proved) {
        this.proved = proved;
    }

    public String getTerritoire() {
        return territoire;
    }

    public void setTerritoire(String territoire) {
        this.territoire = territoire;
    }

    public String getTerritoire_commune_ville() {
        return territoire_commune_ville;
    }

    public void setTerritoire_commune_ville(String territoire_commune_ville) {
        this.territoire_commune_ville = territoire_commune_ville;
    }

    public String getSousProved() {
        return sousProved;
    }

    public void setSousProved(String sousProved) {
        this.sousProved = sousProved;
    }

    public String getAnneeScolaireLabel() {
        return anneeScolaireLabel;
    }

    public void setAnneeScolaireLabel(String anneeScolaireLabel) {
        this.anneeScolaireLabel = anneeScolaireLabel;
    }

    public String getCentreRegroupement() {
        return centreRegroupement;
    }

    public void setCentreRegroupement(String centreRegroupement) {
        this.centreRegroupement = centreRegroupement;
    }
}
