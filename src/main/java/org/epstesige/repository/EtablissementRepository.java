package org.epstesige.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.epstesige.models.commun.Etablissement; 

@ApplicationScoped
public class EtablissementRepository implements PanacheRepository<Etablissement> {

    public Object[] findWithVilleByIdAndSousProved(Long id, Long sousProvedId) {
        return getEntityManager().createQuery("""
            SELECT e, v
            FROM Etablissement e
            LEFT JOIN e.localisationAdministrative la
            LEFT JOIN Ville v
                   ON lower(v.libelle) = lower(la.ville)
                  AND v.fkProvinceId = e.provinceId
            WHERE e.id = :id AND e.sousProvedId = :sousProvedId
        """, Object[].class)
        .setParameter("id", id)
        .setParameter("sousProvedId", sousProvedId)
        .getSingleResult();
    }

    // barakael

    public Etablissement findById(Long id) {
        return find("id", id).firstResult();
    }

}
