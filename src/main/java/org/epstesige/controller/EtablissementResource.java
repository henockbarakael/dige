package org.epstesige.controller;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import io.quarkus.panache.common.Parameters;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.epstesige.dto.EtablissementDto;
import org.epstesige.dto.EtablissementDetailsDto;
import org.epstesige.models.AnneeScolaire;
import org.epstesige.models.FormSt;
import org.epstesige.models.Ville;
import org.epstesige.models.commun.Etablissement;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.models.commun.ReferenceJuridique;
import org.jboss.logging.Logger;

@Path("/etablissements")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EtablissementResource {
    private static final Logger LOG = Logger.getLogger(EtablissementResource.class);

    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Inject
    EntityManager em;

    @GET
    @Path("quantite")
    public Response getQuantite() {
        long count = Etablissement.count();
        return Response.ok(count).build();
    }

    @GET
    public Response getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size,
            @QueryParam("sort") @DefaultValue("libelle") String sortField,
            @QueryParam("direction") @DefaultValue("asc") String direction,
            @QueryParam("search") String search) {

        if (page < 0)
            page = DEFAULT_PAGE;
        if (size <= 0 || size > 100)
            size = DEFAULT_PAGE_SIZE;

        // Tri sécurisé sur des champs réels de Etablissement
        Set<String> allowedSort = Set.of("id", "libelle", "adresseEtablissement", "telephoneEtablissement",
                "anneeId", "provinceId", "provedId", "sousProvedId", "territoireId");
        String sortProp = allowedSort.contains(sortField) ? sortField : "libelle";
        String sortDir = "desc".equalsIgnoreCase(direction) ? "DESC" : "ASC";

        // Filtre de base: libelle non vide
        String where = "WHERE e.libelle IS NOT NULL AND LENGTH(TRIM(e.libelle)) > 0";

        // Optionnel: recherche plein-texte simple
        String searchClause = "";
        String searchPattern = null;
        if (search != null && !search.trim().isEmpty()) {
            searchPattern = "%" + search.toLowerCase() + "%";
            searchClause = """
                        AND (LOWER(e.libelle) LIKE :search
                            OR LOWER(e.adresseEtablissement) LIKE :search
                            OR LOWER(e.telephoneEtablissement) LIKE :search)
                    """;
        }

        // Constructor expression: construit directement EtablissementWithTypeDto
        // Récupère type du FormSt le plus récent via un LEFT JOIN + sous-requête
        // MAX(id)
        String jpql = """
                    SELECT new org.epstesige.dto.EtablissementWithTypeDto(
                        e.id, e.libelle, e.adresseEtablissement, e.telephoneEtablissement,
                        e.anneeId, e.provinceId, e.provedId, e.sousProvedId, e.territoireId,
                        f.type
                    )
                    FROM Etablissement e
                    LEFT JOIN FormSt f
                        ON f.etablissement = e
                        AND f.id = (
                            SELECT MAX(f2.id)
                            FROM FormSt f2
                            WHERE f2.etablissement = e
                        )
                """ + " " + where + " " + searchClause + " ORDER BY e." + sortProp + " " + sortDir;

        var query = em.createQuery(jpql, org.epstesige.dto.EtablissementWithTypeDto.class);
        if (searchPattern != null)
            query.setParameter("search", searchPattern);
        query.setFirstResult(page * size);
        query.setMaxResults(size);
        var content = query.getResultList();

        // Count (mêmes filtres, sans ORDER BY, sans alias 'e.')
        String countWhere = "libelle IS NOT NULL AND LENGTH(TRIM(libelle)) > 0";
        if (searchPattern != null) {
            countWhere += " AND (LOWER(libelle) LIKE :search OR LOWER(adresseEtablissement) LIKE :search OR LOWER(telephoneEtablissement) LIKE :search)";
        }
        long total = (searchPattern == null)
                ? org.epstesige.models.commun.Etablissement.count(countWhere)
                : org.epstesige.models.commun.Etablissement.count(countWhere, Map.of("search", searchPattern));

        var resp = new java.util.HashMap<String, Object>();
        resp.put("content", content);
        resp.put("page", page);
        resp.put("size", size);
        resp.put("totalElements", total);
        resp.put("totalPages", (int) Math.ceil((double) total / size));
        resp.put("sort", sortField + "," + direction);
        resp.put("searchTerm", search);

        return Response.ok(resp).build();
    }


    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Etablissement etab = Etablissement.findById(id);
        if (etab == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(EtablissementDto.fromEntity(etab)).build();
    }

    @GET
    @Path("/by-id-and-sousproved/{id}/{sousProvedId}")
    public Response getByIdAndSousProved(
            @PathParam("id") Long id,
            @PathParam("sousProvedId") Long sousProvedId) {

        Etablissement etab = Etablissement.find("id = ?1 and sousProvedId = ?2", id, sousProvedId).firstResult();
        if (etab == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(EtablissementDto.fromEntity(etab)).build();
    }

    // @GET
    // @Path("/by-annee-and-sousproved/{anneeId}/{sousProvedId}")
    // public Response getByAnneeAndSousProved(
    // @PathParam("anneeId") Long anneeId,
    // @PathParam("sousProvedId") Long sousProvedId,
    // @QueryParam("type") String typeEns) {

// LOG.infof("Recherche des établissements avec anneeId=%s, sousProvedId=%s,
// type=%s",
// anneeId, sousProvedId, typeEns);

// if (anneeId == null || sousProvedId == null) {
// LOG.warn("Paramètres manquants: anneeId ou sousProvedId est null");
// return Response.status(Response.Status.BAD_REQUEST)
// .entity("Paramètres requis: anneeId et sousProvedId")
// .build();
// }

// String typeFilter = (typeEns == null || typeEns.isBlank())
// ? null
// : typeEns.trim().toUpperCase();

// LOG.infof("Type filtré: %s", typeFilter);

// String jpql;
// if (typeFilter == null) {
// LOG.info("Recherche sans filtre de type");
// jpql = """
// SELECT DISTINCT e, f, la, ls, rj
// FROM Etablissement e
// LEFT JOIN FormSt f ON f.etablissement = e
// LEFT JOIN LocalisationAdministrative la ON la.formSt = f
// LEFT JOIN LocalisationScolaire ls ON ls.formSt = f
// LEFT JOIN ReferenceJuridique rj ON rj.formSt = f
// WHERE e.anneeId = :anneeId AND e.sousProvedId = :sousProvedId
// ORDER BY e.libelle ASC
// """;
// } else {
// LOG.infof("Recherche avec filtre de type: %s", typeFilter);
// jpql = """
// SELECT DISTINCT e, f, la, ls, rj
// FROM Etablissement e
// LEFT JOIN FormSt f ON f.etablissement = e
// LEFT JOIN LocalisationAdministrative la ON la.formSt = f
// LEFT JOIN LocalisationScolaire ls ON ls.formSt = f
// LEFT JOIN ReferenceJuridique rj ON rj.formSt = f
// WHERE e.anneeId = :anneeId AND e.sousProvedId = :sousProvedId
// AND UPPER(f.type) = :type
// ORDER BY e.libelle ASC
// """;
// }

// TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class)
// .setParameter("anneeId", anneeId)
// .setParameter("sousProvedId", sousProvedId);

// if (typeFilter != null) {
// query.setParameter("type", typeFilter);
// }

// List<Object[]> results = query.getResultList();

// LOG.infof("Nombre d'établissements trouvés: %d", results.size());

// List<EtablissementDto> dtos = new ArrayList<>();

// for (Object[] result : results) {
// Etablissement e = (Etablissement) result[0];
// FormSt f = (FormSt) result[1];
// LocalisationAdministrative la = (LocalisationAdministrative) result[2];
// LocalisationScolaire ls = (LocalisationScolaire) result[3];
// ReferenceJuridique rj = (ReferenceJuridique) result[4];

// LOG.infof(" - ID: %d, Libellé: %s, Année: %d, SousProved: %d, Type: %s",
// e.getId(), e.getNomEtablissement(), e.getAnneeId(), e.getSousProvedId(),
// f != null ? f.getType() : "N/A");

// EtablissementDto dto = new EtablissementDto();
// dto.id = e.getId();
// dto.nom = e.getNomEtablissement();
// dto.adresse = e.getAdresseEtablissement();
// dto.telephone = e.getTelephoneEtablissement();
// dto.anneeId = e.getAnneeId();
// dto.provinceId = e.getProvinceId();
// dto.provedId = e.getProvedId();
// dto.sousProvedId = e.getSousProvedId();
// dto.territoireId = e.getTerritoireId();
// dto.nomChefEtablissement = e.getNomChefEtablissement();

// if (f != null) {
// dto.typeEnseignement = f.getType();
// }

// if (la != null) {
// dto.province = la.getProvince();
// dto.proved = la.getProvinceEducationnelle();
// dto.sousproved = la.getSousDivision();
// dto.territoire = la.getTerritoire();
// dto.ville = la.getVille();
// dto.codeAdmEts = la.getCodeAdmEts();
// }

// if (ls != null) {
// dto.codeCentreReg = ls.getCentreRegroupement();
// dto.milieu = ls.getMilieu();
// dto.latitude = ls.getLatitude();
// dto.longitude = ls.getLongitude();
// }

// if (rj != null) {
// dto.regimeGestion = rj.getRegimeGestion();
// dto.matriculeSecope = rj.getMatriculeSecope();
// dto.referenceJuridique = rj.getReferenceJuridique();
// dto.statutOccupationParcelle = rj.getStatutOccupation();
// }

// if (e.getAnneeId() != null) {
// AnneeScolaire annee = AnneeScolaire.findById(e.getAnneeId());
// if (annee != null) {
// dto.anneeScolaire = annee.getLibAnneeScolaire();
// }
// }

// if (dto.ville != null && !dto.ville.isBlank() && dto.provinceId != null) {
// Ville v = Ville.find("lower(libelle) = ?1 and fkProvinceId = ?2",
// dto.ville.toLowerCase(), dto.provinceId).firstResult();
// if (v != null) {
// dto.villeId = v.getId();
// }
// }

// dto.isActive = true;
// dto.isDeleted = false;
// dto.createdAt = LocalDateTime.now();

// dtos.add(dto);
// }

// LOG.infof("Nombre de DTOs créés: %d", dtos.size());

// return Response.ok(dtos).build();
// }

@GET
@Path("/by-annee-and-sousproved/{anneeId}/{sousProvedId}")
public Response getByAnneeAndSousProved(
        @PathParam("anneeId") Long anneeId,
        @PathParam("sousProvedId") Long sousProvedId,
        @QueryParam("type") String typeEns) {

    String jpql = """
                SELECT NEW org.epstesige.dto.EtablissementDto(
                    e.id, e.libelle, e.adresseEtablissement, e.telephoneEtablissement,
                    e.anneeId, a.libAnneeScolaire,
                    e.provinceId, la.province,
                    e.provedId, la.provinceEducationnelle,
                    e.sousProvedId, la.sousDivision,
                    e.territoireId, la.territoire,
                    v.id, la.ville,
                    la.secteur, f.type, rj.regimeGestion,
                    rj.matriculeSecope, ls.centreRegroupement, ls.milieu,
                    la.codeAdmEts, true, false, CURRENT_TIMESTAMP,
                    ls.latitude, ls.longitude,
                    CAST(NULL as string), CAST(NULL as string), CAST(NULL as long),
                    e.nomChefEtablissement, rj.referenceJuridique, rj.statutOccupation
                )
                FROM Etablissement e
                LEFT JOIN FormSt f ON f.etablissement = e
                LEFT JOIN LocalisationAdministrative la ON la.formSt = f
                LEFT JOIN LocalisationScolaire ls ON ls.formSt = f
                LEFT JOIN ReferenceJuridique rj ON rj.formSt = f
                LEFT JOIN AnneeScolaire a ON a.id = e.anneeId
                LEFT JOIN Ville v ON LOWER(v.libelle) = LOWER(la.ville) AND v.fkProvinceId = e.provinceId
                WHERE e.anneeId = :anneeId
                  AND e.sousProvedId = :sousProvedId
            """ + (typeEns != null && !typeEns.isBlank() ? " AND UPPER(f.type) = :type" : "")
            + " ORDER BY e.libelle ASC";


    var query = em.createQuery(jpql, EtablissementDto.class)
            .setParameter("anneeId", anneeId)
            .setParameter("sousProvedId", sousProvedId);

    if (typeEns != null) {
        query.setParameter("type", typeEns.toUpperCase());
    }

    List<EtablissementDto> dtos = query.getResultList();
    return Response.ok(dtos).build();
}

    @GET
    @Path("/{id}/details")
    public Response getDetailsById(@PathParam("id") Long id) {
        Etablissement etab = Etablissement.find(
                "SELECT DISTINCT e FROM Etablissement e " +
                        "LEFT JOIN FETCH e.localisationAdministrative " +
                        "LEFT JOIN FETCH e.localisationScolaire " +
                        "LEFT JOIN FETCH e.referenceJuridique " +
                        "LEFT JOIN FETCH e.informationsGenerale " +
                        "WHERE e.id = :id",
                Parameters.with("id", id))
                .firstResult();

        if (etab == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(new EtablissementDetailsDto(etab)).build();
    }

    @POST
    @Transactional
    public Response create(EtablissementDto dto) {
        Etablissement etab = new Etablissement();
        etab.libelle = dto.nom;
        etab.adresseEtablissement = dto.adresse;
        etab.telephoneEtablissement = dto.telephone;
        etab.provinceId = dto.provinceId;
        etab.provedId = dto.provedId;
        etab.sousProvedId = dto.sousProvedId;
        etab.territoireId = dto.territoireId;
        etab.anneeId = dto.anneeId;

        etab.persist();
        return Response.status(Response.Status.CREATED)
                .entity(EtablissementDto.fromEntity(etab))
                .build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, EtablissementDto dto) {
        Etablissement etab = Etablissement.findById(id);
        if (etab == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        etab.libelle = dto.nom;
        etab.adresseEtablissement = dto.adresse;
        etab.telephoneEtablissement = dto.telephone;
        etab.provinceId = dto.provinceId;
        etab.provedId = dto.provedId;
        etab.sousProvedId = dto.sousProvedId;
        etab.territoireId = dto.territoireId;
        etab.anneeId = dto.anneeId;

        return Response.ok(EtablissementDto.fromEntity(etab)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Etablissement.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
