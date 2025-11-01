package org.epstesige.controller;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.epstesige.dto.IdentificationsDto;
import org.epstesige.dto.IdentificationsDto;
import org.epstesige.models.AnneeScolaire;
import org.epstesige.models.Identification;
import org.epstesige.models.commun.Etablissement;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/identifications")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class IdentificationResource {

    @Inject
    EntityManager em;

    @GET
    public List<Identification> getAll() {
        Query query = em.createQuery("SELECT i FROM Identification i");
        return query.getResultList();
    }

    @GET
    @Path("updatetruc")
    @Transactional
    public Response updateTruc() {
        updateAddressesInBatches(100);
        return Response.ok().build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Identification identification = em.find(Identification.class, id);
        if (identification == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        IdentificationsDto dto = toDto(identification);
        return Response.ok(dto).build();
    }

    // @GET
    // @Path("etablissement_annuel")
    // public Response getAllByIdAndAnnee(@QueryParam("sousProvedId") Long
    // sousProvedId,
    // @QueryParam("anneeId") Long anneeId) {
    // Map<String, Object> params = new HashMap<>();
    // params.put("sousProvedId", sousProvedId);
    // params.put("anneeId", anneeId);
    // Query query = em.createQuery(
    // "SELECT i FROM Identification i WHERE i.sousProvedId = :sousProvedId AND
    // i.anneeId = :anneeId");
    // params.forEach(query::setParameter);
    // List<Identification> identifications = query.getResultList();
    // if (identifications.isEmpty()) {
    // return Response.status(Response.Status.NOT_FOUND).build();
    // }
    // List<IdentificationsDto> dtos =
    // identifications.stream().map(this::toDto).collect(Collectors.toList());
    // return Response.ok(dtos).build();
    // }

    @GET
    @Path("etablissement_annuel")
    @Transactional // ✅ garde la session ouverte pendant le mapping DTO
    public Response getAllByIdAndAnnee(@QueryParam("sousProvedId") Long sousProvedId,
            @QueryParam("anneeId") Long anneeId) {
        var query = em.createQuery(
                "SELECT i FROM Identification i " +
                        "WHERE i.sousProvedId = :sousProvedId AND i.anneeId = :anneeId",
                Identification.class);
        query.setParameter("sousProvedId", sousProvedId);
        query.setParameter("anneeId", anneeId);

        var identifications = query.getResultList();

        // Conseil: 200 [] est souvent plus pratique que 404
        var dtos = identifications.stream().map(this::toDto).collect(Collectors.toList());
        return Response.ok(dtos).build();
    }


    @POST
    @Transactional
    public Response create(Identification identification) {
        em.persist(identification);
        return Response.status(Response.Status.CREATED).entity(identification).build();
    }

    @GET
    @Path("/identifications")
    public Response getAllEtabByYear(@QueryParam("annee") Long anneeId,
            @QueryParam("fkSousProvedId") Long fkSousProvedId) {
        Query query = em.createQuery(
                "SELECT i FROM Identification i WHERE i.anneeId = :fkAnneeId AND i.sousProvedId = :fkSousProvedId");
        query.setParameter("fkAnneeId", anneeId);
        query.setParameter("fkSousProvedId", fkSousProvedId);

        List<Identification> identifications = query.getResultList();
        List<IdentificationsDto> dtos = identifications.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }


    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Identification data) {
        Identification entity = em.find(Identification.class, id);
        if (entity == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        entity.setAnneeId(data.getAnneeId());
        entity.setEtablissementId(data.getEtablissementId());
        entity.setCentreRegionalId(data.getCentreRegionalId());
        entity.setProvinceId(data.getProvinceId());
        entity.setProvedId(data.getProvedId());
        entity.setTerritoireId(data.getTerritoireId());
        entity.setVilleId(data.getVilleId());
        entity.setSousProvedId(data.getSousProvedId());
        entity.setAdresse(data.getAdresse());
        entity.setNomChefEtablissement(data.getNomChefEtablissement());
        entity.setLatitude(data.getLatitude());
        entity.setLongitude(data.getLongitude());
        entity.setMilieu(data.getMilieu());
        entity.setReferenceJuridique(data.getReferenceJuridique());
        entity.setNumeroSecope(data.getNumeroSecope());
        entity.setStatutOccupationParcelle(data.getStatutOccupationParcelle());
        entity.setEtablissementEst(data.getEtablissementEst());
        entity.setTelephoneChefEtablissement(data.getTelephoneChefEtablissement());
        entity.setSecteurEnseignement(data.getSecteurEnseignement());
        entity.setRegimeGestion(data.getRegimeGestion());
        entity.setTypeEnseignement(data.getTypeEnseignement());
        entity.setDownload(data.getDownload());
        entity.setSubmit(data.getSubmit());
        entity.setFinished(data.getFinished());
        entity.setReleasedAt(data.getReleasedAt());
        entity.setUpdatedAt(data.getUpdatedAt());
        entity.setSlug(data.getSlug());
        entity.setCenter(data.getCenter());
        entity.setUserId(data.getUserId());
        entity.setRemplissage(data.getRemplissage());
        entity.setCodeCentreRegional(data.getCodeCentreRegional());
        em.merge(entity);
        return Response.ok(toDto(entity)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        Identification entity = em.find(Identification.class, id);
        if (entity == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        em.remove(entity);
        return Response.noContent().build();
    }

    public void updateAddressesInBatches(int batchSize) {
        Query countQuery = em.createQuery("SELECT COUNT(i) FROM Identification i");
        Long total = (Long) countQuery.getSingleResult();
        for (int i = 0; i < total; i += batchSize) {
            Query query = em.createQuery("SELECT i FROM Identification i");
            query.setFirstResult(i);
            query.setMaxResults(batchSize);
            List<Identification> identifications = query.getResultList();
            for (Identification identification : identifications) {
                identification.setNomEtab(computeNewAddress(identification));
                em.merge(identification);
            }
            em.flush();
            em.clear();
        }
    }

    private String computeNewAddress(Identification identification) {
        Etablissement etablissement = em.find(Etablissement.class, identification.getEtablissementId());
        return etablissement != null ? etablissement.getNomEtablissement() : null;
    }

    private IdentificationsDto toDto(Identification identification) {
        IdentificationsDto dto = new IdentificationsDto();
        dto.setId(identification.getId());
        dto.setAnneeId(identification.getAnneeId());
        dto.setEtablissementId(identification.getEtablissementId());
        dto.setCentreRegionalId(identification.getCentreRegionalId());
        dto.setProvinceId(identification.getProvinceId());
        dto.setProvedId(identification.getProvedId());
        dto.setTerritoireId(identification.getTerritoireId());
        dto.setVilleId(identification.getVilleId());
        dto.setSousProvedId(identification.getSousProvedId());
        dto.setAdresse(identification.getAdresse());
        dto.setNomChefEtablissement(identification.getNomChefEtablissement());
        dto.setLatitude(identification.getLatitude());
        dto.setLongitude(identification.getLongitude());
        dto.setMilieu(identification.getMilieu());
        dto.setReferenceJuridique(identification.getReferenceJuridique());
        dto.setNumeroSecope(identification.getNumeroSecope());
        dto.setStatutOccupationParcelle(identification.getStatutOccupationParcelle());
        dto.setEtablissementEst(identification.getEtablissementEst());
        dto.setTelephoneChefEtablissement(identification.getTelephoneChefEtablissement());
        dto.setSecteurEnseignement(identification.getSecteurEnseignement());
        dto.setRegimeGestion(identification.getRegimeGestion());
        dto.setTypeEnseignement(identification.getTypeEnseignement());

        // null-safe booleans
        dto.setDownload(Boolean.TRUE.equals(identification.getDownload()));
        dto.setSubmit(Boolean.TRUE.equals(identification.getSubmit()));
        dto.setFinished(Boolean.TRUE.equals(identification.getFinished()));

        dto.setReleasedAt(identification.getReleasedAt() != null ? identification.getReleasedAt().toString() : null);
        dto.setUpdatedAt(identification.getUpdatedAt() != null ? identification.getUpdatedAt().toString() : null);
        dto.setSlug(identification.getSlug());
        dto.setCenter(identification.getCenter());
        dto.setUserId(identification.getUserId());

        Etablissement etablissement = em.find(Etablissement.class, identification.getEtablissementId());
        if (etablissement != null) {
            LocalisationAdministrative localisation = etablissement.getLocalisationAdministrative();
            if (localisation != null) {
                dto.setProvince(localisation.getProvince());
                dto.setProved(localisation.getProvinceEducationnelle());
                dto.setTerritoire(localisation.getTerritoire());

                // ⚠️ Si tu as renommé le champ DTO en camelCase:
                // dto.setTerritoireCommune(localisation.getTerritoireCommune());
                // Sinon, utiliser:
                dto.setTerritoire_commune_ville(localisation.getTerritoireCommune());

                dto.setSousProved(localisation.getSousDivision());
            }
            LocalisationScolaire localisationScolaire = etablissement.getLocalisationScolaire();
            if (localisationScolaire != null) {
                dto.setCentreRegroupement(localisationScolaire.getCentreRegroupement());
            }
        }

        if (identification.getAnneeId() != null) {
            AnneeScolaire annee = em.find(AnneeScolaire.class, identification.getAnneeId());
            if (annee != null) {
                dto.setAnneeScolaireLabel(annee.getLibAnneeScolaire());
            }
        }
        return dto;
    }


}
