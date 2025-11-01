package org.epstesige.repository;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.epstesige.models.Proved;
import org.epstesige.models.Province;
import org.epstesige.models.SousProved;
import org.epstesige.models.Territoire;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class HierarchyRepository {

    @Inject
    EntityManager em;

    public List<Province> loadFullHierarchy() {
        // 1) Provinces + proveds
        List<Province> provinces = em.createQuery(
            "SELECT DISTINCT p FROM Province p LEFT JOIN FETCH p.proveds",
            Province.class
        ).getResultList();

        if (provinces.isEmpty()) return provinces;

        // Collecte des IDs proved
        List<Long> provedIds = provinces.stream()
            .flatMap(p -> p.proveds.stream())
            .map(pr -> pr.id)
            .collect(Collectors.toList());

        if (provedIds.isEmpty()) return provinces;

        // 2) Proved + territoires
        em.createQuery(
            "SELECT DISTINCT pr FROM Proved pr " +
            "LEFT JOIN FETCH pr.territoires t " +
            "WHERE pr.id IN :ids",
            Proved.class
        ).setParameter("ids", provedIds)
         .getResultList();

        // 3a) Proved + sousProved (niveau proved)
        em.createQuery(
            "SELECT DISTINCT pr FROM Proved pr " +
            "LEFT JOIN FETCH pr.sousProved sp " +
            "WHERE pr.id IN :ids",
            Proved.class
        ).setParameter("ids", provedIds)
         .getResultList();

        // 3b) Territoire + sousProveds (niveau territoire)
        //    On passe par Territoire pour peupler t.sousProveds
        em.createQuery(
            "SELECT DISTINCT t FROM Territoire t " +
            "LEFT JOIN FETCH t.sousProveds sp " +
            "WHERE t.proved.id IN :ids",
            Territoire.class
        ).setParameter("ids", provedIds)
         .getResultList();

        // À ce stade, tout est dans le persistence context (provinces → proveds → territoires & sousProved, 
        // et territoires → sousProveds). Les DTO piocheront dedans sans N+1 ni listes vides dues au fetch.
        return provinces;
    }
}
