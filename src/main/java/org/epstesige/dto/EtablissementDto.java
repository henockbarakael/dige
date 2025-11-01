package org.epstesige.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.sql.Timestamp;

import org.epstesige.controller.EtablissementResource;
import org.epstesige.models.AnneeScolaire;
import org.epstesige.models.FormSt;
import org.epstesige.models.Ville;
import org.epstesige.models.commun.Etablissement;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.models.commun.ReferenceJuridique;
import org.jboss.logging.Logger;

public class EtablissementDto {
    private static final Logger LOG = Logger.getLogger(EtablissementResource.class);

    public Long id;
    public String nom;
    public String adresse;
    public String telephone;

    public Long anneeId;
    public String anneeScolaire;

    public Long provinceId;
    public String province;

    public Long provedId;
    public String proved;

    public Long sousProvedId;
    public String sousproved;

    public Long territoireId;
    public String territoire;

    public Long villeId;
    public String ville;

    public String secteur;
    public String typeEnseignement;

    public String regimeGestion;
    public String matriculeSecope;

    public String codeCentreReg;
    public String milieu;
    public String codeAdmEts;

    public Boolean isActive;
    public Boolean isDeleted;
    public Instant createdAt;

    public String latitude;
    public String longitude;

    public String slug;
    public String center;
    public Long userId;

    public String nomChefEtablissement;
    public String referenceJuridique;
    public String statutOccupationParcelle;

    public EtablissementDto() {
        // no-args constructor utile si tu veux mapper “à la main” (Object[] -> DTO)
    }

    // --------------- Surcharge #1 : createdAt = Instant ----------------
    public EtablissementDto(
        Long id, String nom, String adresse, String telephone,
        Long anneeId, String anneeScolaire,
        Long provinceId, String province,
        Long provedId, String proved,
        Long sousProvedId, String sousproved,
        Long territoireId, String territoire,
        Long villeId, String ville,
        String secteur, String typeEnseignement, String regimeGestion,
        String matriculeSecope, String codeCentreReg, String milieu,
        String codeAdmEts, Boolean isActive, Boolean isDeleted, Instant createdAt,
        String latitude, String longitude, String slug, String center, Long userId,
        String nomChefEtablissement, String referenceJuridique, String statutOccupationParcelle
    ) {
        assignCommon(
                id, nom, adresse, telephone,
                anneeId, anneeScolaire,
                provinceId, province,
                provedId, proved,
                sousProvedId, sousproved,
                territoireId, territoire,
                villeId, ville,
                secteur, typeEnseignement, regimeGestion,
                matriculeSecope, codeCentreReg, milieu,
                codeAdmEts, isActive, isDeleted,
                latitude, longitude, slug, center, userId,
                nomChefEtablissement, referenceJuridique, statutOccupationParcelle);
        this.createdAt = createdAt;
    }

    // --------------- Surcharge #2 : createdAt = LocalDateTime ----------
    public EtablissementDto(
            Long id, String nom, String adresse, String telephone,
            Long anneeId, String anneeScolaire,
            Long provinceId, String province,
            Long provedId, String proved,
            Long sousProvedId, String sousproved,
            Long territoireId, String territoire,
            Long villeId, String ville,
            String secteur, String typeEnseignement, String regimeGestion,
            String matriculeSecope, String codeCentreReg, String milieu,
            String codeAdmEts, Boolean isActive, Boolean isDeleted, LocalDateTime createdAt,
            String latitude, String longitude, String slug, String center, Long userId,
            String nomChefEtablissement, String referenceJuridique, String statutOccupationParcelle) {
        assignCommon(
                id, nom, adresse, telephone,
                anneeId, anneeScolaire,
                provinceId, province,
                provedId, proved,
                sousProvedId, sousproved,
                territoireId, territoire,
                villeId, ville,
                secteur, typeEnseignement, regimeGestion,
                matriculeSecope, codeCentreReg, milieu,
                codeAdmEts, isActive, isDeleted,
                latitude, longitude, slug, center, userId,
                nomChefEtablissement, referenceJuridique, statutOccupationParcelle);
        this.createdAt = (createdAt != null)
                ? createdAt.atZone(ZoneOffset.UTC).toInstant()
                : null;
    }

    // --------------- Surcharge #3 : createdAt = java.sql.Timestamp -----
    public EtablissementDto(
            Long id, String nom, String adresse, String telephone,
            Long anneeId, String anneeScolaire,
            Long provinceId, String province,
            Long provedId, String proved,
            Long sousProvedId, String sousproved,
            Long territoireId, String territoire,
            Long villeId, String ville,
            String secteur, String typeEnseignement, String regimeGestion,
            String matriculeSecope, String codeCentreReg, String milieu,
            String codeAdmEts, Boolean isActive, Boolean isDeleted, Timestamp createdAt,
            String latitude, String longitude, String slug, String center, Long userId,
            String nomChefEtablissement, String referenceJuridique, String statutOccupationParcelle) {
        assignCommon(
                id, nom, adresse, telephone,
                anneeId, anneeScolaire,
                provinceId, province,
                provedId, proved,
                sousProvedId, sousproved,
                territoireId, territoire,
                villeId, ville,
                secteur, typeEnseignement, regimeGestion,
                matriculeSecope, codeCentreReg, milieu,
                codeAdmEts, isActive, isDeleted,
                latitude, longitude, slug, center, userId,
                nomChefEtablissement, referenceJuridique, statutOccupationParcelle);
        this.createdAt = (createdAt != null) ? createdAt.toInstant() : null;
    }

    // Factorisation de l'assignation des 33 autres paramètres
    private void assignCommon(
            Long id, String nom, String adresse, String telephone,
            Long anneeId, String anneeScolaire,
            Long provinceId, String province,
            Long provedId, String proved,
            Long sousProvedId, String sousproved,
            Long territoireId, String territoire,
            Long villeId, String ville,
            String secteur, String typeEnseignement, String regimeGestion,
            String matriculeSecope, String codeCentreReg, String milieu,
            String codeAdmEts, Boolean isActive, Boolean isDeleted,
            String latitude, String longitude, String slug, String center, Long userId,
            String nomChefEtablissement, String referenceJuridique, String statutOccupationParcelle) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;

        this.anneeId = anneeId;
        this.anneeScolaire = anneeScolaire;

        this.provinceId = provinceId;
        this.province = province;

        this.provedId = provedId;
        this.proved = proved;

        this.sousProvedId = sousProvedId;
        this.sousproved = sousproved;

        this.territoireId = territoireId;
        this.territoire = territoire;

        this.villeId = villeId;
        this.ville = ville;

        this.secteur = secteur;
        this.typeEnseignement = typeEnseignement;

        this.regimeGestion = regimeGestion;
        this.matriculeSecope = matriculeSecope;

        this.codeCentreReg = codeCentreReg;
        this.milieu = milieu;
        this.codeAdmEts = codeAdmEts;

        this.isActive = isActive;
        this.isDeleted = isDeleted;

        this.latitude = latitude;
        this.longitude = longitude;

        this.slug = slug;
        this.center = center;
        this.userId = userId;

        this.nomChefEtablissement = nomChefEtablissement;
        this.referenceJuridique = referenceJuridique;
        this.statutOccupationParcelle = statutOccupationParcelle;
    }

    // Mapping entité -> DTO (utilisable pour d'autres endpoints)
    public static EtablissementDto fromEntity(Etablissement etablissement) {
        if (etablissement == null) return null;

        FormSt formSt = etablissement.getFormSt();
        LocalisationAdministrative la = (formSt != null) ? formSt.getLocalisationAdministrative() : null;
        LocalisationScolaire ls = (formSt != null) ? formSt.getLocalisationScolaire() : null;
        ReferenceJuridique rj = (formSt != null) ? formSt.getReferenceJuridique() : null;

        Long villeId = null;
        if (la != null && la.getVille() != null && etablissement.getProvinceId() != null) {
            Ville v = Ville.find("lower(libelle) = ?1 and fkProvinceId = ?2",
                    la.getVille().toLowerCase(), etablissement.getProvinceId()).firstResult();
            if (v != null) {
                villeId = v.getId();
            }
        }

        return new EtablissementDto(
            etablissement.getId(),
            etablissement.getNomEtablissement(),
            etablissement.getAdresseEtablissement(),
            etablissement.getTelephoneEtablissement(),

            etablissement.getAnneeId(),
            etablissement.getAnneeId() != null
                ? AnneeScolaire.<AnneeScolaire>findById(etablissement.getAnneeId()).libAnneeScolaire
                : null,

            etablissement.getProvinceId(),
            (la != null) ? la.getProvince() : null,

            etablissement.getProvedId(),
            (la != null) ? la.getProvinceEducationnelle() : null,

            etablissement.getSousProvedId(),
            (la != null) ? la.getSousDivision() : null,

            etablissement.getTerritoireId(),
            (la != null) ? la.getTerritoire() : null,

            villeId,
            (la != null) ? la.getVille() : null,

            (la != null) ? la.getSecteur() : null,
            (formSt != null) ? formSt.getType() : null,
            (rj != null) ? rj.getRegimeGestion() : null,

            (rj != null) ? rj.getMatriculeSecope() : null,
            (ls != null) ? ls.getCentreRegroupement() : null,
            (ls != null) ? ls.getMilieu() : null,

            (la != null) ? la.getCodeAdmEts() : null,
            true,
            false,
                Instant.now(), // createdAt

            (ls != null) ? ls.getLatitude() : null,
            (ls != null) ? ls.getLongitude() : null,
            null, // slug
            null, // center
            null, // userId

            etablissement.getNomChefEtablissement(),
            (rj != null) ? rj.getReferenceJuridique() : null,
            (rj != null) ? rj.getStatutOccupation() : null
        );
    }
}
