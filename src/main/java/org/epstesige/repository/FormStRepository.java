package org.epstesige.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.epstesige.models.FormSt;
import org.epstesige.services.FormStCommandService;
import org.jboss.logging.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped

public class FormStRepository implements PanacheRepository<FormSt> {

    private static final Logger LOG = Logger.getLogger(FormStCommandService.class);

    public Optional<FormSt> findByBusinessKey(
            String nomEtab,
            String normalizedType,
            Long sousProvedId,
            Long idAnnee) {
        return find("nomEtab = ?1 and upper(type) = ?2 and sousProvedId = ?3 and idannee = ?4",
                nomEtab, normalizedType, sousProvedId, idAnnee).firstResultOptional();
    }


    public Optional<FormSt> findFullByIdWithRelations(Long id) {
        LOG.infof("Recherche du formulaire avec id=%s", id);
    var q = find("from FormSt f where f.id = ?1", id);
    q.withHint("jakarta.persistence.fetchgraph", getEntityManager().getEntityGraph("FormSt.withAll"));
    Optional<FormSt> result = q.firstResultOptional();
    if (result.isPresent()) {
        LOG.infof("Formulaire TROUVÉ: id=%s, etablissement_id=%s", result.get().getId(),
                result.get().getEtablissementId());
    } else {
        LOG.warnf("Aucun formulaire trouvé pour id=%s !", id);
        // Essayez une requête simple pour vérifier si l'entité existe
        FormSt simple = findById(id);
        LOG.infof("Recherche simple: %s", simple != null ? "OK" : "KO");
    }
    return result;
}

    public Optional<FormSt> findFullFormWithRelations(
            Long etablissement_id,
                    Long idannee,
            String normalizedType,
            // Long provinceId,
                    // Long provedId,
            Long sousProvedId) {

    LOG.infof(
            "findFullFormWithRelations: Recherche du formulaire avec etablissement_id=%s, idannee=%s, type=%s, sousProvedId=%s",
            etablissement_id, idannee, normalizedType, sousProvedId);

    // Charge tous les OneToOne via l’EntityGraph (déclaré sur FormSt)
    EntityGraph<?> eg = getEntityManager().getEntityGraph("FormSt.withAll");
    StringBuilder jpql = new StringBuilder(
            "select f from FormSt f where f.idannee = :annee and upper(f.type) = :type");
    if (etablissement_id != null)
        jpql.append(" and f.etablissement.id = :idetab");

    if (sousProvedId != null)
        jpql.append(" and f.sousProvedId = :sousProvedId");
    TypedQuery<FormSt> q = getEntityManager().createQuery(jpql.toString(), FormSt.class)
            .setParameter("annee", idannee)
            .setParameter("type", normalizedType)
            .setHint("jakarta.persistence.fetchgraph", eg);
    if (etablissement_id != null)
        q.setParameter("idetab", etablissement_id);

    if (sousProvedId != null)
        q.setParameter("sousProvedId", sousProvedId);

    Optional<FormSt> result = q.getResultStream().findFirst();
    if (result.isPresent()) {
        LOG.infof("findFullFormWithRelations: Formulaire trouvé: id=%s, etablissement_id=%s, nomEtab=%s",
                result.get().getId(), result.get().getEtablissementId(), result.get().getNomEtab());
    } else {
        LOG.infof("findFullFormWithRelations: Aucun formulaire trouvé pour les critères donnés.");
    }
    return result;
}
}