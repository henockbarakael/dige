package org.epstesige.controller;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.epstesige.dto.ProvinceDTO;
import org.epstesige.dto.ProvinceFullDTO;
import org.epstesige.dto.ProvinceFullHierarchyDTO;
import org.epstesige.dto.SousProvedDTO;
import org.epstesige.dto.TerritoireDTO;
// import org.epstesige.dto.ProvinceHierarchyDTO;
// import org.epstesige.models.Etablissement;
import org.epstesige.models.Proved;
import org.epstesige.models.Province;
import org.epstesige.models.Territoire;
import org.epstesige.repository.HierarchyRepository;
import org.epstesige.repository.ProvinceRepository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import org.apache.commons.text.similarity.LevenshteinDistance;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/regions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RegionResource {

    // 1. Liste toutes les provinces avec leurs Proved
    @GET
    @Path("/provinces")
    @Transactional
    public Response getProvinces() {
        List<Province> provinces = Province.findAll().list();
        // Tri A→Z insensible aux accents
        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        List<ProvinceDTO> result = provinces.stream()
                .sorted((a, b) -> coll.compare(
                        a.libelle == null ? "" : a.libelle.trim(),
                        b.libelle == null ? "" : b.libelle.trim()))
                .map(ProvinceDTO::new)
                .collect(Collectors.toList());

        return Response.ok(result).build();
    }

    // 2. Liste tous les Proved avec leurs territoires
    @GET
    @Path("/proveds")
    @Transactional
    public Response getAllProveds(
            @QueryParam("only") @DefaultValue("all") String only // all | direct | by-territoire
    ) {
        List<Proved> provedList = Proved.listAll();

        // Tri A→Z FR insensible à la casse/accents
        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        List<Map<String, Object>> result = provedList.stream()
                .sorted((a, b) -> coll.compare(
                        a.libelle == null ? "" : a.libelle.trim(),
                        b.libelle == null ? "" : b.libelle.trim()))
                .map(pr -> {
                    Map<String, Object> m = new HashMap<String, Object>();
                    m.put("provedId", pr.id);
                    m.put("provedName", pr.libelle);

                    // Territoires triés
                    List<Territoire> territoires = Territoire.list("fkProvedId", pr.id);
                    List<Map<String, Object>> terrs = territoires.stream()
                            .sorted((t1, t2) -> coll.compare(
                                    t1.libelle == null ? "" : t1.libelle.trim(),
                                    t2.libelle == null ? "" : t2.libelle.trim()))
                            .map(t -> {
                                Map<String, Object> tm = new HashMap<String, Object>();
                                tm.put("id", t.id);
                                tm.put("libelle", t.libelle);
                                return tm;
                            })
                            .collect(Collectors.toList());
                    m.put("territoires", terrs);

                    // Sous-proveds (cast explicite si la collection est brute)
                    @SuppressWarnings("unchecked")
                    java.util.stream.Stream<org.epstesige.models.SousProved> spStream = ((java.util.Collection<org.epstesige.models.SousProved>) pr.sousProved)
                            .stream();

                    if ("direct".equalsIgnoreCase(only)) {
                        spStream = spStream.filter(sp -> sp.territoire == null);
                    } else if ("by-territoire".equalsIgnoreCase(only)) {
                        spStream = spStream.filter(sp -> sp.territoire != null);
                    }

                    List<Map<String, Object>> sous = spStream
                            .sorted((s1, s2) -> coll.compare(
                                    s1.libelle == null ? "" : s1.libelle.trim(),
                                    s2.libelle == null ? "" : s2.libelle.trim()))
                            .map(sp -> {
                                Map<String, Object> sm = new HashMap<String, Object>();
                                sm.put("id", sp.id);
                                sm.put("libelle", sp.libelle);
                                sm.put("lieuImplantation", sp.lieuImplantation);
                                return sm;
                            })
                            .collect(Collectors.toList());
                    m.put("sous_proveds", sous);

                    return m;
                })
                .collect(Collectors.toList());

        return Response.ok(result).build();
    }

    // 3. Territoires seuls

    @GET
    @Path("/proveds/{provedId}/territoires")
    @Transactional
    public Response getTerritoiresByProved(@PathParam("provedId") Long provedId) {
        Proved pr = Proved.findById(provedId);
        if (pr == null)
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Proved introuvable")).build();

        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        List<Territoire> territoires = Territoire.list("fkProvedId", provedId);
        var body = territoires.stream()
                .sorted((t1, t2) -> coll.compare(
                        t1.libelle == null ? "" : t1.libelle.trim(),
                        t2.libelle == null ? "" : t2.libelle.trim()))
                .map(TerritoireDTO::new)
                .collect(Collectors.toList());

        return Response.ok(body).build();
    }

    // 4. Sous-proveds seuls d’un territoire (triés).

    @GET
    @Path("/territoires/{territoireId}/sous-proveds")
    @Transactional
    public Response getSousProvedsByTerritoire(@PathParam("territoireId") Long territoireId) {
        Territoire t = Territoire.findById(territoireId);
        if (t == null)
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Territoire introuvable")).build();

        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        var body = t.sousProveds.stream()
                .sorted((a, b) -> coll.compare(
                        a.libelle == null ? "" : a.libelle.trim(),
                        b.libelle == null ? "" : b.libelle.trim()))
                .map(SousProvedDTO::new)
                .collect(Collectors.toList());

        return Response.ok(body).build();
    }

    // 5. liste globale des territoires, filtrable par provinceId et/ou provedId,
    // triée.

    @GET
    @Path("/territoires")
    @Transactional
    public Response getAllTerritoires(
            @QueryParam("provinceId") Long provinceId,
            @QueryParam("provedId") Long provedId) {
        String ql = "FROM Territoire t WHERE 1=1";
        Map<String, Object> params = new HashMap<>();
        if (provinceId != null) {
            ql += " AND t.fkProvinceId = :pid";
            params.put("pid", provinceId);
        }
        if (provedId != null) {
            ql += " AND t.fkProvedId = :prid";
            params.put("prid", provedId);
        }

        List<Territoire> list = Territoire.find(ql, params).list();

        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        var body = list.stream()
                .sorted((a, b) -> coll.compare(
                        a.libelle == null ? "" : a.libelle.trim(),
                        b.libelle == null ? "" : b.libelle.trim()))
                .map(TerritoireDTO::new)
                .collect(Collectors.toList());

        return Response.ok(body).build();
    }

    // 6. liste plate des sous-proveds, filtrable par provinceId, provedId,
    // territoireId, triée.
    @GET
    @Path("/sous-proveds")
    @Transactional
    public Response getAllSousProveds(
            @QueryParam("provinceId") Long provinceId,
            @QueryParam("provedId") Long provedId,
            @QueryParam("territoireId") Long territoireId) {

        String ql = "SELECT sp FROM SousProved sp WHERE 1=1";
        Map<String, Object> params = new HashMap<>();
        if (territoireId != null) {
            ql += " AND sp.territoire.id = :tid";
            params.put("tid", territoireId);
        }
        if (provedId != null) {
            ql += " AND sp.proved.id = :pid";
            params.put("pid", provedId);
        }
        if (provinceId != null) {
            ql += " AND sp.proved.province.id = :prv";
            params.put("prv", provinceId);
        }

        var query = entityManager.createQuery(ql, org.epstesige.models.SousProved.class);
        for (Map.Entry<String, Object> e : params.entrySet()) {
            query.setParameter(e.getKey(), e.getValue());
        }

        List<org.epstesige.models.SousProved> list = query.getResultList();

        java.text.Collator coll = java.text.Collator.getInstance(java.util.Locale.FRENCH);
        coll.setStrength(java.text.Collator.PRIMARY);

        var body = list.stream()
                .sorted((a, b) -> coll.compare(
                        a.libelle == null ? "" : a.libelle.trim(),
                        b.libelle == null ? "" : b.libelle.trim()))
                .map(SousProvedDTO::new)
                .collect(Collectors.toList());

        return Response.ok(body).build();
    }

    // 7. si tu veux la même structure que /full-hierarchy mais pour une seule
    // province.

    @GET
    @Path("/provinces/{id}/hierarchy")
    @Transactional
    public Response getProvinceHierarchyFull(@PathParam("id") Long id) {
        Province province = Province.findById(id);
        if (province == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Province introuvable")).build();
        }
        ProvinceFullDTO dto = new ProvinceFullDTO(province);
        return Response.ok(dto).build();
    }

    // 8. Version complète imbriquée (Provinces → Proved → Territoires)

    @Inject
    HierarchyRepository hierarchyRepository;

    @GET
    @Path("/full-hierarchy")
    @Transactional
    public Response getFullHierarchy() {
        try {
            List<Province> provinces = hierarchyRepository.loadFullHierarchy();

            // Convertit en DTO
            List<ProvinceFullDTO> result = provinces.stream()
                    .map(ProvinceFullDTO::new)
                    .collect(Collectors.toList());

            return Response.ok(result).build();

        } catch (Exception e) {
            return Response.serverError()
                    .entity(Map.of(
                            "error", "Erreur lors du chargement",
                            "details", e.getMessage()))
                    .build();
        }
    }

    @PersistenceContext
    EntityManager entityManager;

    private EntityManager getEntityManager() {
        return entityManager;
    }

    // Optionnel: Endpoint pour récupérer une province spécifique avec sa hiérarchie
    @GET
    @Path("/provinces/{id}")
    public Response getProvinceHierarchy(@PathParam("id") Long id) {
        Province province = Province.findById(id);
        if (province == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Map<String, Object> result = new HashMap<>();
        result.put("province", province);

        List<Proved> provedList = Proved.list("fkProvinceId", id);

        List<Map<String, Object>> provedWithTerritoires = provedList.stream()
                .map(proved -> {
                    Map<String, Object> provedMap = new HashMap<>();
                    provedMap.put("proved", proved);

                    List<Territoire> territoires = Territoire.list("fkProvedId", proved.id);
                    provedMap.put("territoires", territoires);

                    return provedMap;
                })
                .collect(Collectors.toList());

        result.put("proveds", provedWithTerritoires);

        return Response.ok(result).build();
    }
}
