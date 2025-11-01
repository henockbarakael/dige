// AnnuaireRepository.java
package org.epstesige.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import org.epstesige.models.AnnuaireResponse;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.jboss.logging.Logger;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

@ApplicationScoped
public class AnnuaireRepository implements PanacheRepository<AnnuaireResponse> {

    private Cache<String, AnnuaireResponse> cache;

    @PostConstruct
    void init() {
        cache = Caffeine.newBuilder()
                .maximumSize(1000) // Maximum number of entries in the cache
                .expireAfterWrite(1, TimeUnit.HOURS) // Cache expires 1 hour after write
                .build();
    }

    private String generateCacheKey(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
        return String.format("annuaire-%d-%d-%d-%d",
                provinceId != null ? provinceId : 0,
                provedId != null ? provedId : 0,
                sousProvedId != null ? sousProvedId : 0,
                anneeId != null ? anneeId : 0);
    }

    private AnnuaireResponse getCachedResponse(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
        String key = generateCacheKey(provinceId, provedId, sousProvedId, anneeId);
        return cache.getIfPresent(key);
    }

    private void cacheResponse(AnnuaireResponse response, Long provinceId, Long provedId, Long sousProvedId,
            Long anneeId) {
        if (response == null)
            return;

        String key = generateCacheKey(provinceId, provedId, sousProvedId, anneeId);
        cache.put(key, response);
    }

    private static final Logger LOG = Logger.getLogger(AnnuaireRepository.class);

    @PersistenceContext
    EntityManager entityManager;

    @Transactional
    public AnnuaireResponse getAnnuaireData(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
        // Check if we have a cached version that's recent enough
        AnnuaireResponse cachedResponse = getCachedResponse(provinceId, provedId, sousProvedId, anneeId);
        if (cachedResponse != null) {
            return cachedResponse;
        }
        // Otherwise, proceed with full calculation
        AnnuaireResponse response = new AnnuaireResponse();

        // Initialiser l'objet annuaire
        response.annuaire = new AnnuaireResponse.Annuaire();
        response.annuaire.couverture_du_recensement = new AnnuaireResponse.CouvertureRecensement();

        // Add logging
        LOG.infof("Checking hierarchy for: provinceId=%s, provedId=%s, sousProvedId=%s", provinceId, provedId,
                sousProvedId);
        System.out.println("Checking hierarchy for: provinceId=" + provinceId + ", provedId=" + provedId
                + ", sousProvedId=" + sousProvedId);

        // Verify the hierarchical relationships first
        String relationshipCheckQuery = "SELECT " +
                "p.id AS province_id, p.libelle AS province_libelle, " +
                "pr.id AS proved_id, pr.libelle AS proved_libelle, " +
                "sp.id AS sous_proved_id, sp.libelle AS sous_proved_libelle " +
                "FROM sous_proved sp " +
                "JOIN proveds pr ON sp.fk_proved_id = pr.id " +
                "JOIN provinces p ON pr.fk_province_id = p.id " +
                "WHERE p.id = ?1 ";

        // Add conditional parts to the query if provedId or sousProvedId are provided
        if (provedId != null) {
            relationshipCheckQuery += "AND pr.id = ?2 ";
        }
        if (sousProvedId != null) {
            relationshipCheckQuery += "AND sp.id = ?3 ";
        }

        try {
            Object[] relationshipResult = (Object[]) entityManager.createNativeQuery(relationshipCheckQuery)
                    .setParameter(1, provinceId)
                    .setParameter(2, provedId != null ? provedId : null)
                    .setParameter(3, sousProvedId != null ? sousProvedId : null)
                    .getSingleResult();

            // Get the year info separately
            String yearQuery = "SELECT id, lib_annee_scolaire FROM annee_scolaire WHERE id = ?1";
            Object[] yearResult = (Object[]) entityManager.createNativeQuery(yearQuery)
                    .setParameter(1, anneeId)
                    .getSingleResult();

            // Populate the response if all relationships are valid
            response.annee = new AnnuaireResponse.Annee();
            response.annee.idannee = ((Number) yearResult[0]).intValue();
            response.annee.lib_annee = (String) yearResult[1];

            response.province = new AnnuaireResponse.Province();
            response.province.provinceID = ((Number) relationshipResult[0]).intValue();
            response.province.lib_province = (String) relationshipResult[1];

            response.proved = new AnnuaireResponse.Proved();
            response.proved.provedId = ((Number) relationshipResult[2]).intValue();
            response.proved.lib_proved = (String) relationshipResult[3];

            response.sousProved = new AnnuaireResponse.SousProved();
            response.sousProved.sousProved = ((Number) relationshipResult[4]).intValue();
            response.sousProved.lib_sousProved = (String) relationshipResult[5];

        } catch (NoResultException e) {
            throw new WebApplicationException(
                    "Invalid geographic hierarchy: The provided sousProved doesn't belong to the specified proved and province",
                    Response.Status.BAD_REQUEST);
        }

        // Continue with the rest of the method to retrieve and populate data as
        // required
        fillTableau1(response, provinceId, provedId, sousProvedId, anneeId);
        fillTableau2(response, provinceId, provedId, sousProvedId, anneeId);
        // fillTableau3(response, provinceId, provedId, sousProvedId, anneeId);
        fillTauxCouvertureResume(response, provinceId, provedId, sousProvedId, anneeId);
        // fillProportionSallesActivites(response, provinceId, provedId, sousProvedId,
        // anneeId);

        // Handle empty tables as required
        initializeRemainingEmptyTables(response, response.sousProved.lib_sousProved);

        // Cache the response before returning
        cacheResponse(response, provinceId, provedId, sousProvedId, anneeId);

        return response;
    }

    private void fillTableau1(AnnuaireResponse response,
            Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ")
                .append("  a.id AS annee_id, ")
                .append("  p.libelle AS province, ")
                .append("  p.chef_lieu AS `chef-lieu`, ")
                .append("  pr.libelle AS proved, ")
                .append("  sp.libelle AS sous_proved, ")
                .append("  CASE ")
                .append("    WHEN e.type_enseignement = 'ST1' THEN 'Maternelle' ")
                .append("    WHEN e.type_enseignement = 'ST2' THEN 'Primaire' ")
                .append("    WHEN e.type_enseignement = 'ST3' THEN 'Secondaire' ")
                .append("    ELSE e.type_enseignement ")
                .append("  END AS niveau, ")
                .append("  COUNT(DISTINCT e.id) AS ecole_existante, ")
                .append("  COUNT(DISTINCT f.id) AS ecole_ayant_repondu, ")
                .append("  ROUND((COUNT(DISTINCT f.id) * 100.0) / NULLIF(COUNT(DISTINCT e.id), 0), 2) AS taux_de_reponse ")
                .append("FROM etablissement e ")
                .append("JOIN annee_scolaire a   ON e.anneeId      = a.id ")
                .append("JOIN provinces p        ON e.provinceId   = p.id ")
                .append("JOIN proveds pr          ON e.provedId     = pr.id ")
                .append("JOIN sous_proved sp     ON e.sousProvedId = sp.id ")
                .append("LEFT JOIN formulaires f ON f.etablissement.id = e.id AND f.idannee = a.id ")
                .append("WHERE a.id = ?1 AND p.id = ?2 ");

        int nextParam = 3;
        if (provedId != null)
            sb.append("AND pr.id = ?").append(nextParam++).append(" ");
        if (sousProvedId != null)
            sb.append("AND sp.id = ?").append(nextParam++).append(" ");

    sb.append("GROUP BY a.id, p.libelle, p.chef_lieu, pr.libelle, sp.libelle, niveau");

    var q = entityManager.createNativeQuery(sb.toString());
    int idx = 1;
    q.setParameter(idx++, anneeId);
    q.setParameter(idx++, provinceId);
    if (provedId != null)
        q.setParameter(idx++, provedId);
    if (sousProvedId != null)
        q.setParameter(idx++, sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    // Prépare la réponse
    response.annuaire = new AnnuaireResponse.Annuaire();
    response.annuaire.couverture_du_recensement = new AnnuaireResponse.CouvertureRecensement();

    AnnuaireResponse.Tableau1 tableau1 = new AnnuaireResponse.Tableau1();
    tableau1.sousProved = (response.sousProved != null) ? response.sousProved.lib_sousProved : null;

    // Colonnes retournées (index) :
    // 0: annee_id, 1: province, 2: chef-lieu, 3: proved, 4: sous_proved,
    // 5: niveau, 6: ecole_existante, 7: ecole_ayant_repondu, 8: taux_de_reponse
    tableau1.niveaux = new AnnuaireResponse.Niveau[results.size() + 1];

    int totalEcoleExistante = 0;
    int totalEcoleAyantRepondu = 0;

    for (int i = 0; i < results.size(); i++) {
        Object[] row = results.get(i);
        AnnuaireResponse.Niveau n = new AnnuaireResponse.Niveau();
        n.niveau = (String) row[5];
        n.ecole_existante = ((Number) row[6]).intValue();
        n.ecole_ayant_repondu = ((Number) row[7]).intValue();

        // taux_de_reponse peut être BigDecimal/Double
        Number tauxNum = (Number) row[8];
        double taux = (tauxNum != null) ? tauxNum.doubleValue() : 0.0;
        n.taux_de_reponse = (int) Math.round(taux);

        tableau1.niveaux[i] = n;

        totalEcoleExistante += n.ecole_existante;
        totalEcoleAyantRepondu += n.ecole_ayant_repondu;
    }

    // Ligne "Ensemble"
    AnnuaireResponse.Niveau ensemble = new AnnuaireResponse.Niveau();
    ensemble.niveau = "Ensemble";
    ensemble.ecole_existante = totalEcoleExistante;
    ensemble.ecole_ayant_repondu = totalEcoleAyantRepondu;
    ensemble.taux_de_reponse = (totalEcoleExistante == 0)
            ? 0
            : (int) Math.round((totalEcoleAyantRepondu * 100.0) / totalEcoleExistante);

    tableau1.niveaux[results.size()] = ensemble;

    response.annuaire.couverture_du_recensement.tableau1_taux_couverture_niveau_enseignement_selon_province = new AnnuaireResponse.Tableau1[] {
            tableau1 };
}

private void fillTableau2(AnnuaireResponse response,
        Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {

    // Assure les conteneurs non-nulls (au cas où fillTableau1 n'a pas été appelé
    // avant)
    if (response.annuaire == null)
        response.annuaire = new AnnuaireResponse.Annuaire();
    if (response.annuaire.couverture_du_recensement == null)
        response.annuaire.couverture_du_recensement = new AnnuaireResponse.CouvertureRecensement();

    StringBuilder sb = new StringBuilder();
    sb.append("SELECT ")
            .append("  e.type_enseignement, ")
            .append("  ROUND( COUNT(DISTINCT e.id) * 1.0 / NULLIF(COUNT(DISTINCT f.etablissement.id), 0), 2 ) AS coefficient ")
            .append("FROM etablissement e ")
            .append("JOIN annee_scolaire a ON e.anneeId = a.id ")
            .append("JOIN provinces p      ON e.provinceId = p.id ")
            // ⚠️ Adapte 'proved' / 'sous_proved' si chez toi c'est 'proveds' /
            // 'sous_proveds'
            .append("JOIN proveds pr        ON e.provedId = pr.id ")
            .append("JOIN sous_proved sp   ON e.sousProvedId = sp.id ")
            .append("LEFT JOIN formulaires f ON f.etablissement.id = e.id AND f.idannee = a.id ")
            .append("WHERE a.id = ?1 AND p.id = ?2 ");

    int next = 3;
    if (provedId != null)
        sb.append("AND pr.id = ?").append(next++).append(" ");
    if (sousProvedId != null)
        sb.append("AND sp.id = ?").append(next++).append(" ");

    sb.append("GROUP BY e.type_enseignement");

    var q = entityManager.createNativeQuery(sb.toString());
    int idx = 1;
    q.setParameter(idx++, anneeId);
    q.setParameter(idx++, provinceId);
    if (provedId != null)
        q.setParameter(idx++, provedId);
    if (sousProvedId != null)
        q.setParameter(idx++, sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    AnnuaireResponse.Tableau2 tableau2 = new AnnuaireResponse.Tableau2();
    tableau2.sousProved = new AnnuaireResponse.SousProvedCoefficient();
    tableau2.sousProved.nom = (response.sousProved != null) ? response.sousProved.lib_sousProved : null;
    tableau2.sousProved.coefficients = new AnnuaireResponse.Coefficients();

    // Colonnes: 0 = type_enseignement (ST1/2/3), 1 = coefficient
    // (Double/BigDecimal)
    for (Object[] row : results) {
        String niveau = row[0] != null ? row[0].toString() : "";
        double coefficient = 0.0;
        if (row[1] instanceof Number n)
            coefficient = n.doubleValue();

        switch (niveau) {
            case "ST1" -> tableau2.sousProved.coefficients.pre_primaire = coefficient;
            case "ST2" -> tableau2.sousProved.coefficients.primaire = coefficient;
            case "ST3" -> tableau2.sousProved.coefficients.secondaire = coefficient;
        }
    }

    response.annuaire.couverture_du_recensement.tableau2_coefficient_redressement_province_niveau_enseignement = tableau2;
}

    private void fillTableau3(AnnuaireResponse response, Long provinceId, Long provedId, Long sousProvedId,
            Long anneeId) {
        AnnuaireResponse.Tableau3 tableau3 = new AnnuaireResponse.Tableau3();

        // Remplir les écoles
        tableau3.ecoles = fillEcoles(provinceId, provedId, sousProvedId, anneeId);

        // Remplir les classes
        tableau3.classes = fillClasses(provinceId, provedId, sousProvedId, anneeId);

        // Remplir les élèves
        tableau3.eleves = fillEleves(provinceId, provedId, sousProvedId, anneeId);

        // Remplir les enseignants
        tableau3.enseignants = fillEnseignants(provinceId, provedId, sousProvedId,
                anneeId);

        response.annuaire.couverture_du_recensement.tableau3_tableau_synoptique_statistiques_scolaires_recoltees = tableau3;
    }

    private void fillTauxCouvertureResume(AnnuaireResponse response,
            Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {

        response.taux_couverture_resume = new AnnuaireResponse.TauxCouvertureResume();

    // Requêtes de base (comptage existants vs répondants) – on s’appuie sur e.*
    final String BASE = "SELECT " +
            "  COUNT(DISTINCT e.id) AS ecole_existante, " +
            "  COUNT(DISTINCT f.etablissement.id) AS ecole_ayant_repondu " +
            "FROM etablissement e " +
                    "JOIN annee_scolaire a ON e.anneeId = a.id " +
            "LEFT JOIN formulaires f ON f.etablissement.id = e.id AND f.idannee = a.id " +
                    "WHERE a.id = :anneeId ";

    // 1) République (nationwide) : pas de filtre province
    {
        var q = entityManager.createNativeQuery(BASE)
                .setParameter("anneeId", anneeId);
        Object[] row = (Object[]) q.getSingleResult();
        int existants = ((Number) row[0]).intValue();
        int repondu = ((Number) row[1]).intValue();
        response.taux_couverture_resume.taux_couverture_globale_republic = existants > 0
                ? Math.round(repondu * 10000.0 / existants) / 100.0
                : 0.0;
    }

    // 2) Province
    {
        String sql = BASE + "AND e.provinceId = :provinceId ";
        var q = entityManager.createNativeQuery(sql)
                .setParameter("anneeId", anneeId)
                .setParameter("provinceId", provinceId);
        Object[] row = (Object[]) q.getSingleResult();
        int existants = ((Number) row[0]).intValue();
        int repondu = ((Number) row[1]).intValue();
        response.taux_couverture_resume.taux_couverture_globale_province = existants > 0
                ? Math.round(repondu * 10000.0 / existants) / 100.0
                : 0.0;
    }

    // 3) Proved (si fourni, sinon on remet la valeur province)
    {
        if (provedId != null) {
            String sql = BASE + "AND e.provinceId = :provinceId AND e.provedId = :provedId ";
            var q = entityManager.createNativeQuery(sql)
                    .setParameter("anneeId", anneeId)
                    .setParameter("provinceId", provinceId)
                    .setParameter("provedId", provedId);
            Object[] row = (Object[]) q.getSingleResult();
            int existants = ((Number) row[0]).intValue();
            int repondu = ((Number) row[1]).intValue();
            response.taux_couverture_resume.taux_couverture_globale_proved = existants > 0
                    ? Math.round(repondu * 10000.0 / existants) / 100.0
                    : 0.0;
        } else {
            response.taux_couverture_resume.taux_couverture_globale_proved = response.taux_couverture_resume.taux_couverture_globale_province;
        }
    }

    // 4) Sous-proved (si fourni, sinon on remet la valeur proved/province)
    {
        if (sousProvedId != null) {
            String sql = BASE
                    + "AND e.provinceId = :provinceId AND e.provedId = :provedId AND e.sousProvedId = :sousProvedId ";
            var q = entityManager.createNativeQuery(sql)
                    .setParameter("anneeId", anneeId)
                    .setParameter("provinceId", provinceId)
                    .setParameter("provedId", provedId)
                    .setParameter("sousProvedId", sousProvedId);
            Object[] row = (Object[]) q.getSingleResult();
            int existants = ((Number) row[0]).intValue();
            int repondu = ((Number) row[1]).intValue();
            response.taux_couverture_resume.taux_couverture_globale_sousProved = existants > 0
                    ? Math.round(repondu * 10000.0 / existants) / 100.0
                    : 0.0;
        } else {
            response.taux_couverture_resume.taux_couverture_globale_sousProved = (provedId != null)
                    ? response.taux_couverture_resume.taux_couverture_globale_proved
                    : response.taux_couverture_resume.taux_couverture_globale_province;
        }
    }
}


private AnnuaireResponse.Ecoles fillEcoles(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
    StringBuilder sb = new StringBuilder();
    sb.append("SELECT ")
            .append("  e.type_enseignement, ")
            .append("  rj.regime_gestion, ")
            .append("  COUNT(DISTINCT e.id) AS cnt ")
            .append("FROM etablissement e ")
            .append("JOIN annee_scolaire a ON e.anneeId = a.id ")
            .append("JOIN provinces p ON e.provinceId = p.id ")
            .append("JOIN formulaires f ON f.etablissement.id = e.id AND f.idannee = a.id ") // répondants
            // si ta table référence_juridique est liée au formulaire (très probable) :
            .append("JOIN reference_juridique rj ON rj.form_st_id = f.id ")
            .append("WHERE a.id = :anneeId AND p.id = :provinceId ");
    if (provedId != null)
        sb.append("AND e.provedId = :provedId ");
    if (sousProvedId != null)
        sb.append("AND e.sousProvedId = :sousProvedId ");
    sb.append("GROUP BY e.type_enseignement, rj.regime_gestion");

    var q = entityManager.createNativeQuery(sb.toString())
            .setParameter("anneeId", anneeId)
            .setParameter("provinceId", provinceId);
    if (provedId != null)
        q.setParameter("provedId", provedId);
    if (sousProvedId != null)
        q.setParameter("sousProvedId", sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    AnnuaireResponse.Ecoles ecoles = new AnnuaireResponse.Ecoles();
    ecoles.maternelle = new AnnuaireResponse.NiveauDetail();
    ecoles.primaire = new AnnuaireResponse.NiveauDetail();
    ecoles.secondaire = new AnnuaireResponse.NiveauDetail();

    for (Object[] row : results) {
        String niveau = row[0] != null ? row[0].toString() : "";
        String regime = row[1] != null ? row[1].toString() : "";
        int count = row[2] != null ? ((Number) row[2]).intValue() : 0;

        AnnuaireResponse.NiveauDetail detail = "ST1".equals(niveau) ? ecoles.maternelle
                : "ST2".equals(niveau) ? ecoles.primaire : "ST3".equals(niveau) ? ecoles.secondaire : null;

        if (detail != null) {
            switch (regime) {
                case "ENC" -> detail.ENC = count;
                case "ECC" -> detail.ECC = count;
                case "ECP" -> detail.ECP = count;
                case "ECK" -> detail.ECK = count;
                case "ECI" -> detail.ECI = count;
                case "ECS" -> detail.ECS = count;
                case "ECF" -> detail.ECF = count;
                case "EPR" -> detail.EPR = count;
                case "AC", "AC/AU" -> detail.Autres = count;
                default -> detail.Autres = count;
            }
            detail.Total = detail.ENC + detail.ECC + detail.ECP + detail.ECK +
                    detail.ECI + detail.ECS + detail.ECF + detail.EPR + detail.Autres;
        }
    }
    return ecoles;
}


private AnnuaireResponse.Classes fillClasses(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
    StringBuilder sb = new StringBuilder();
    sb.append("SELECT ")
            .append("  i.type_enseignement, ")
            .append("  i.regime_gestion, ")
            .append("  SUM(s.nb_salles_annee1 + s.nb_salles_annee2 + s.nb_salles_annee3) AS total ")
            .append("FROM salles_activites_autorisees_organisee s ")
            .append("JOIN identification i ON s.fk_etab_id = i.fk_etab_id ")
            .append("JOIN annee_scolaire a ON i.fk_annee_id = a.id ")
            .append("JOIN provinces p ON i.fk_province_id = p.id ")
            .append("JOIN proveds pr ON i.fk_proved_id = pr.id ")
            .append("JOIN sous_proved sp ON i.sous_proved_id = sp.id ")
            .append("WHERE a.id = :anneeId AND p.id = :provinceId ");
    if (provedId != null)
        sb.append("AND pr.id = :provedId ");
    if (sousProvedId != null)
        sb.append("AND sp.id = :sousProvedId ");
    sb.append("GROUP BY i.type_enseignement, i.regime_gestion");

    var q = entityManager.createNativeQuery(sb.toString())
            .setParameter("anneeId", anneeId)
            .setParameter("provinceId", provinceId);
    if (provedId != null)
        q.setParameter("provedId", provedId);
    if (sousProvedId != null)
        q.setParameter("sousProvedId", sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    AnnuaireResponse.Classes classes = new AnnuaireResponse.Classes();
    classes.maternelle = new AnnuaireResponse.NiveauDetail();
    classes.primaire = new AnnuaireResponse.NiveauDetail();
    classes.secondaire = new AnnuaireResponse.NiveauDetail();

    for (Object[] row : results) {
        String niveau = row[0] != null ? row[0].toString() : "";
        String regime = row[1] != null ? row[1].toString() : "";
        int total = row[2] != null ? ((Number) row[2]).intValue() : 0;

        AnnuaireResponse.NiveauDetail detail = "ST1".equals(niveau) ? classes.maternelle
                : "ST2".equals(niveau) ? classes.primaire : "ST3".equals(niveau) ? classes.secondaire : null;

        if (detail != null) {
            switch (regime) {
                case "ENC" -> detail.ENC = total;
                case "ECC" -> detail.ECC = total;
                case "ECP" -> detail.ECP = total;
                case "ECK" -> detail.ECK = total;
                case "ECI" -> detail.ECI = total;
                case "ECS" -> detail.ECS = total;
                case "ECF" -> detail.ECF = total;
                case "EPR" -> detail.EPR = total;
                case "AC", "AC/AU" -> detail.Autres = total;
                default -> detail.Autres = total;
            }
            detail.Total = detail.ENC + detail.ECC + detail.ECP + detail.ECK +
                    detail.ECI + detail.ECS + detail.ECF + detail.EPR + detail.Autres;
        }
    }
    return classes;
}


private AnnuaireResponse.Eleves fillEleves(Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
    StringBuilder sb = new StringBuilder();
    sb.append("SELECT ")
            .append("  niveau, ")
            .append("  regime_gestion, ")
            .append("  SUM(premiere_annee_gf + deuxieme_annee_gf + troisieme_annee_gf + ")
            .append("      quatrieme_annee_gf + cinquieme_annee_gf + sixieme_annee_gf) AS total ")
            .append("FROM esige_effectifs_eleves ")
            .append("WHERE annee_id = :anneeId ");
    if (provinceId != null)
        sb.append("AND province_id = :provinceId ");
    if (provedId != null)
        sb.append("AND proved_id = :provedId ");
    if (sousProvedId != null)
        sb.append("AND sous_proved_id = :sousProvedId ");
    sb.append("GROUP BY niveau, regime_gestion");

    var q = entityManager.createNativeQuery(sb.toString())
            .setParameter("anneeId", anneeId);
    if (provinceId != null)
        q.setParameter("provinceId", provinceId);
    if (provedId != null)
        q.setParameter("provedId", provedId);
    if (sousProvedId != null)
        q.setParameter("sousProvedId", sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    AnnuaireResponse.Eleves eleves = new AnnuaireResponse.Eleves();
    eleves.maternelle = new AnnuaireResponse.NiveauDetail();
    eleves.primaire = new AnnuaireResponse.NiveauDetail();
    eleves.secondaire = new AnnuaireResponse.NiveauDetail();

    fillNiveauDetails(results, eleves.maternelle, eleves.primaire, eleves.secondaire);
    return eleves;
}


private AnnuaireResponse.Enseignants fillEnseignants(Long provinceId, Long provedId, Long sousProvedId,
        Long anneeId) {
    StringBuilder sb = new StringBuilder();
    sb.append("SELECT ")
            .append("  niveau, ")
            .append("  regime_gestion, ")
            .append("  SUM(premiere_annee_hf + deuxieme_annee_hf + troisieme_annee_hf + ")
            .append("      quatrieme_annee_hf + cinquieme_annee_hf + sixieme_annee_hf) AS total ")
            .append("FROM esige_effectifs_enseignants ")
            .append("WHERE annee_id = :anneeId ");
    if (provinceId != null)
        sb.append("AND province_id = :provinceId ");
    if (provedId != null)
        sb.append("AND proved_id = :provedId ");
    if (sousProvedId != null)
        sb.append("AND sous_proved_id = :sousProvedId ");
    sb.append("GROUP BY niveau, regime_gestion");

    var q = entityManager.createNativeQuery(sb.toString())
            .setParameter("anneeId", anneeId);
    if (provinceId != null)
        q.setParameter("provinceId", provinceId);
    if (provedId != null)
        q.setParameter("provedId", provedId);
    if (sousProvedId != null)
        q.setParameter("sousProvedId", sousProvedId);

    @SuppressWarnings("unchecked")
    List<Object[]> results = q.getResultList();

    AnnuaireResponse.Enseignants enseignants = new AnnuaireResponse.Enseignants();
    enseignants.maternelle = new AnnuaireResponse.NiveauDetail();
    enseignants.primaire = new AnnuaireResponse.NiveauDetail();
    enseignants.secondaire = new AnnuaireResponse.NiveauDetail();

    fillNiveauDetails(results, enseignants.maternelle, enseignants.primaire, enseignants.secondaire);
    return enseignants;
}


    private void fillNiveauDetails(List<Object[]> results, AnnuaireResponse.NiveauDetail maternelle,
            AnnuaireResponse.NiveauDetail primaire, AnnuaireResponse.NiveauDetail secondaire) {
        for (Object[] row : results) {
            String niveau = row[0] != null ? ((String) row[0]).toUpperCase() : "";
            String regime = row[1] != null ? (String) row[1] : "";
            // Gestion de la valeur nulle pour le count
            int count = row[2] != null ? ((Number) row[2]).intValue() : 0;

            AnnuaireResponse.NiveauDetail detail = null;

            // Déterminer le niveau
            if (niveau.contains("MATERNEL") || niveau.contains("MATERNELLE")) {
                detail = maternelle;
            } else if (niveau.contains("PRIMAIRE")) {
                detail = primaire;
            } else if (niveau.contains("SECONDAIRE")) {
                detail = secondaire;
            }

            // Remplir les données par régime
            if (detail != null) {
                switch (regime) {
                    case "ENC":
                        detail.ENC = count;
                        break;
                    case "ECC":
                        detail.ECC = count;
                        break;
                    case "ECP":
                        detail.ECP = count;
                        break;
                    case "ECK":
                        detail.ECK = count;
                        break;
                    case "ECI":
                        detail.ECI = count;
                        break;
                    case "ECS":
                        detail.ECS = count;
                        break;
                    case "ECF":
                        detail.ECF = count;
                        break;
                    case "EPR":
                        detail.EPR = count;
                        break;
                    default:
                        detail.Autres = count;
                        break;
                }

                // Calculer le total
                detail.Total = detail.ENC + detail.ECC + detail.ECP + detail.ECK +
                        detail.ECI + detail.ECS + detail.ECF + detail.EPR + detail.Autres;
            }
        }
    }

    private void fillProportionSallesActivites(AnnuaireResponse response, Long provinceId, Long provedId,
            Long sousProvedId, Long anneeId) {
        // Maternelle (ST1)
        if (response.annuaire.enseignement_maternel == null) {
            response.annuaire.enseignement_maternel = new AnnuaireResponse.EnseignementMaternel();
        }
        response.annuaire.enseignement_maternel.proportion_salles_activites = fillProportionForLevel("st1", provinceId,
                provedId, sousProvedId, anneeId);

        // Primaire (ST2)
        if (response.annuaire.enseignement_primaire == null) {
            response.annuaire.enseignement_primaire = new AnnuaireResponse.EnseignementPrimaire();
        }
        response.annuaire.enseignement_primaire.proportion_salles_activites = fillProportionForLevel("st2", provinceId,
                provedId, sousProvedId, anneeId);

        // Secondaire (ST3)
        if (response.annuaire.enseignement_secondaire == null) {
            response.annuaire.enseignement_secondaire = new AnnuaireResponse.EnseignementSecondaire();
        }
        response.annuaire.enseignement_secondaire.proportion_salles_activites = fillProportionForLevel("st3",
                provinceId, provedId, sousProvedId, anneeId);
    }

    private AnnuaireResponse.ProportionSallesActivite fillProportionForLevel(String level, Long provinceId,
            Long provedId, Long sousProvedId, Long anneeId) {
        AnnuaireResponse.ProportionSallesActivite proportion = new AnnuaireResponse.ProportionSallesActivite();

        // Bon état
        proportion.bon_etat = getSalleActiviteStat(
                "proportion_salles_activites_bon_etat_" + level,
                "en_bon_etat",
                "pourcentage_en_bon_etat",
                provinceId, provedId, sousProvedId, anneeId);

        // En dur
        proportion.en_dur = getSalleActiviteStat(
                "proportion_salles_activites_en_dur_" + level,
                "nombre_de_salles_d_activites_en_dur",
                "pourcentage_en_dur",
                provinceId, provedId, sousProvedId, anneeId);

        // En paille
        proportion.en_paille = getSalleActiviteStat(
                "proportion_salles_activites_en_paille_" + level,
                "nombre_de_salles_d_activites_en_paille",
                "pourcentage_en_paille",
                provinceId, provedId, sousProvedId, anneeId);

        // En semi-dur
        proportion.en_semi_dur = getSalleActiviteStat(
                "proportion_salles_activites_en_semi_dur_" + level,
                "nombre_de_salles_d_activites_en_semi_dur",
                "pourcentage_en_semi_dur",
                provinceId, provedId, sousProvedId, anneeId);

        // En terre battue
        proportion.en_terre_battue = getSalleActiviteStat(
                "proportion_salles_activites_en_terre_battue_" + level,
                "nombre_de_salles_d_activites_en_terre_battue",
                "pourcentage_en_terre_battue",
                provinceId, provedId, sousProvedId, anneeId);

        return proportion;
    }

    private AnnuaireResponse.SalleActiviteStat getSalleActiviteStat(String tableName, String countColumn,
            String percentageColumn,
            Long provinceId, Long provedId, Long sousProvedId, Long anneeId) {
        AnnuaireResponse.SalleActiviteStat stat = new AnnuaireResponse.SalleActiviteStat();

        String query = String.format("SELECT " +
                "nombre_de_salles_d_activites, %s, %s " +
                "FROM %s " +
                "WHERE province_id = ?1 AND division_id = ?2 AND sous_division_id = ?3 AND annee_id = ?4",
                countColumn, percentageColumn, tableName);

        try {

            if (provedId != null) {
                query += "AND pr.id = ?3 ";
            }
            if (sousProvedId != null) {
                query += "AND sp.id = ?4 ";
            }

            query += "GROUP BY i.type_enseignement";

            Object[] result = (Object[]) entityManager.createNativeQuery(query)
                    .setParameter(1, anneeId)
                    .setParameter(2, provinceId)
                    .setParameter(3, provedId != null ? provedId : null)
                    .setParameter(4, sousProvedId != null ? sousProvedId : null)
                    .getSingleResult();

            stat.nombre_salles = result[0] != null ? ((Number) result[0]).intValue() : 0;
            stat.nombre_salles_type = result[1] != null ? ((Number) result[1]).intValue() : 0;
            stat.pourcentage = result[2] != null ? ((Number) result[2]).floatValue() : 0.0f;

        } catch (NoResultException e) {
            // Valeurs par défaut si aucune donnée trouvée
            stat.nombre_salles = 0;
            stat.nombre_salles_type = 0;
            stat.pourcentage = 0.0f;
        }

        return stat;
    }


    // Méthodes pour créer les tableaux vides
    private AnnuaireResponse.Tableau4 createEmptyTableau4(String sousProvedName) {
        AnnuaireResponse.Tableau4 tableau = new AnnuaireResponse.Tableau4();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.Ecole();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau5 createEmptyTableau5(String sousProvedName) {
        AnnuaireResponse.Tableau5 tableau = new AnnuaireResponse.Tableau5();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.Ecole();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau6 createEmptyTableau6(String sousProvedName) {
        AnnuaireResponse.Tableau6 tableau = new AnnuaireResponse.Tableau6();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.Ecole();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau7 createEmptyTableau7(String sousProvedName) {
        AnnuaireResponse.Tableau7 tableau = new AnnuaireResponse.Tableau7();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.EcoleAvecFilles();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Total_Femmes = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau8 createEmptyTableau8(String sousProvedName) {
        AnnuaireResponse.Tableau8 tableau = new AnnuaireResponse.Tableau8();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.Ecole();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau9 createEmptyTableau9(String sousProvedName) {
        AnnuaireResponse.Tableau9 tableau = new AnnuaireResponse.Tableau9();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.EcoleAvecTotaux();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Total_F = 0;
        tableau.ecole.Total_G_plus_F = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau10 createEmptyTableau10(String sousProvedName) {
        AnnuaireResponse.Tableau10 tableau = new AnnuaireResponse.Tableau10();
        tableau.sousProved = sousProvedName;
        tableau.educateur_par_qualification = new AnnuaireResponse.EducateurQualification();
        tableau.educateur_par_qualification.Effectif_Moins_D4 = 0;
        tableau.educateur_par_qualification.Pourcentage_Moins_D4 = 0;
        tableau.educateur_par_qualification.Effectif_EM = 0;
        tableau.educateur_par_qualification.Pourcentage_EM = 0;
        tableau.educateur_par_qualification.Effectif_D4 = 0;
        tableau.educateur_par_qualification.Pourcentage_D4 = 0;
        tableau.educateur_par_qualification.Effectif_P6 = 0;
        tableau.educateur_par_qualification.Pourcentage_P6 = 0;
        tableau.educateur_par_qualification.Effectif_D6 = 0;
        tableau.educateur_par_qualification.Pourcentage_D6 = 0;
        tableau.educateur_par_qualification.Autres = 0;
        tableau.educateur_par_qualification.G3_A1 = 0;
        tableau.educateur_par_qualification.Total = 0;
        tableau.educateur_par_qualification.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau30 createEmptyTableau30(String sousProvedName) {
        AnnuaireResponse.Tableau30 tableau = new AnnuaireResponse.Tableau30();
        tableau.sousProved = sousProvedName;
        tableau.ecole = new AnnuaireResponse.Ecole();
        tableau.ecole.ENC = 0;
        tableau.ecole.ECC = 0;
        tableau.ecole.ECP = 0;
        tableau.ecole.ECK = 0;
        tableau.ecole.ECI = 0;
        tableau.ecole.ECS = 0;
        tableau.ecole.ECF = 0;
        tableau.ecole.Autre = 0;
        tableau.ecole.Total = 0;
        tableau.ecole.Secteur_Prive = 0;
        tableau.ecole.Total_2 = 0;
        tableau.ecole.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau31 createEmptyTableau31(String sousProvedName) {
        AnnuaireResponse.Tableau31 tableau = new AnnuaireResponse.Tableau31();
        tableau.sousProved = sousProvedName;
        tableau.classes = new AnnuaireResponse.ClassesRegime();
        tableau.classes.ENC = 0;
        tableau.classes.ECC = 0;
        tableau.classes.ECP = 0;
        tableau.classes.ECK = 0;
        tableau.classes.ECI = 0;
        tableau.classes.ECS = 0;
        tableau.classes.ECF = 0;
        tableau.classes.Autre = 0;
        tableau.classes.Secteur_Public = 0;
        tableau.classes.Secteur_Prive = 0;
        tableau.classes.Total = 0;
        tableau.classes.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau32 createEmptyTableau32(String sousProvedName) {
        AnnuaireResponse.Tableau32 tableau = new AnnuaireResponse.Tableau32();
        tableau.sousProved = sousProvedName;
        tableau.eleve_inscrit = new AnnuaireResponse.EleveInscrit();
        tableau.eleve_inscrit.ENC = 0;
        tableau.eleve_inscrit.ECC = 0;
        tableau.eleve_inscrit.ECP = 0;
        tableau.eleve_inscrit.ECK = 0;
        tableau.eleve_inscrit.ECI = 0;
        tableau.eleve_inscrit.ECS = 0;
        tableau.eleve_inscrit.ECF = 0;
        tableau.eleve_inscrit.Autre = 0;
        tableau.eleve_inscrit.Secteur_Public = 0;
        tableau.eleve_inscrit.Secteur_Prive = 0;
        tableau.eleve_inscrit.Total = 0;
        tableau.eleve_inscrit.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau33 createEmptyTableau33(String sousProvedName) {
        AnnuaireResponse.Tableau33 tableau = new AnnuaireResponse.Tableau33();
        tableau.sousProved = sousProvedName;
        tableau.filles_inscrites = new AnnuaireResponse.FillesInscrites();
        tableau.filles_inscrites.ENC = 0;
        tableau.filles_inscrites.ECC = 0;
        tableau.filles_inscrites.ECP = 0;
        tableau.filles_inscrites.ECK = 0;
        tableau.filles_inscrites.ECI = 0;
        tableau.filles_inscrites.ECS = 0;
        tableau.filles_inscrites.ECF = 0;
        tableau.filles_inscrites.Autre = 0;
        tableau.filles_inscrites.Secteur_Public = 0;
        tableau.filles_inscrites.Secteur_Prive = 0;
        tableau.filles_inscrites.Total = 0;
        tableau.filles_inscrites.Total_Femmes = 0;
        tableau.filles_inscrites.Total_Femmes_pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau34 createEmptyTableau34(String sousProvedName) {
        AnnuaireResponse.Tableau34 tableau = new AnnuaireResponse.Tableau34();
        tableau.sousProved = sousProvedName;
        tableau.eleves_inscrit = new AnnuaireResponse.ElevesInscrit();
        tableau.eleves_inscrit.Effectif_General = 0;
        tableau.eleves_inscrit.Pourcentage_General = 0;
        tableau.eleves_inscrit.Effectif_Normal = 0;
        tableau.eleves_inscrit.Pourcentage_Normal = 0;
        tableau.eleves_inscrit.Effectif_Technique = 0;
        tableau.eleves_inscrit.Pourcentage_Technique = 0;
        tableau.eleves_inscrit.Effectif_Professionel = 0;
        tableau.eleves_inscrit.Pourcentage_Professionnel = 0;
        tableau.eleves_inscrit.Effectif_Art_et_metier = 0;
        tableau.eleves_inscrit.Pourcentage_Art_et_metier = 0;
        tableau.eleves_inscrit.Effectif_Secteur_Prive = 0;
        tableau.eleves_inscrit.Pourcentage_Secteur_Prive = 0;
        tableau.eleves_inscrit.Effectif_Total = 0;
        tableau.eleves_inscrit.Pourcentage_Total = 0;
        tableau.eleves_inscrit.Effectif_pourcentage = 0;
        tableau.eleves_inscrit.Pourcentage_pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau35 createEmptyTableau35(String sousProvedName) {
        AnnuaireResponse.Tableau35 tableau = new AnnuaireResponse.Tableau35();
        tableau.sousProved = sousProvedName;
        tableau.personnel_enseignant = new AnnuaireResponse.PersonnelEnseignant();
        tableau.personnel_enseignant.ENC = 0;
        tableau.personnel_enseignant.ECC = 0;
        tableau.personnel_enseignant.ECP = 0;
        tableau.personnel_enseignant.ECK = 0;
        tableau.personnel_enseignant.ECI = 0;
        tableau.personnel_enseignant.ECS = 0;
        tableau.personnel_enseignant.ECF = 0;
        tableau.personnel_enseignant.Autre = 0;
        tableau.personnel_enseignant.Secteur_Public = 0;
        tableau.personnel_enseignant.Secteur_Prive = 0;
        tableau.personnel_enseignant.Total = 0;
        tableau.personnel_enseignant.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau36 createEmptyTableau36(String sousProvedName) {
        AnnuaireResponse.Tableau36 tableau = new AnnuaireResponse.Tableau36();
        tableau.sousProved = sousProvedName;
        tableau.personnel_enseignant = new AnnuaireResponse.PersonnelEnseignantFemmes();
        tableau.personnel_enseignant.ENC = 0;
        tableau.personnel_enseignant.ECC = 0;
        tableau.personnel_enseignant.ECP = 0;
        tableau.personnel_enseignant.ECK = 0;
        tableau.personnel_enseignant.ECI = 0;
        tableau.personnel_enseignant.ECS = 0;
        tableau.personnel_enseignant.ECF = 0;
        tableau.personnel_enseignant.Autre = 0;
        tableau.personnel_enseignant.Secteur_Public = 0;
        tableau.personnel_enseignant.Secteur_Prive = 0;
        tableau.personnel_enseignant.Total = 0;
        tableau.personnel_enseignant.Total_Femmes = 0;
        tableau.personnel_enseignant.Pourcentage = 0;
        return tableau;
    }

    private AnnuaireResponse.Tableau37 createEmptyTableau37(String sousProvedName) {
        AnnuaireResponse.Tableau37 tableau = new AnnuaireResponse.Tableau37();
        tableau.sousProved = sousProvedName;
        tableau.qualification_enseignant = new AnnuaireResponse.QualificationEnseignant();
        tableau.qualification_enseignant.Effectif_Moins_D6_P6 = 0;
        tableau.qualification_enseignant.Pourcentage_Effectif_Moins_D6_P6 = 0;
        tableau.qualification_enseignant.Effectif_P6 = 0;
        tableau.qualification_enseignant.Pourcentage_P6 = 0;
        tableau.qualification_enseignant.Effectif_A1 = 0;
        tableau.qualification_enseignant.Pourcentage_A1 = 0;
        tableau.qualification_enseignant.Effectif_G3 = 0;
        tableau.qualification_enseignant.Pourcentage_G3 = 0;
        tableau.qualification_enseignant.Effectif_L2 = 0;
        tableau.qualification_enseignant.Pourcentage_L2 = 0;
        tableau.qualification_enseignant.Effectif_L2A = 0;
        tableau.qualification_enseignant.Pourcentage_L2A = 0;
        tableau.qualification_enseignant.Effectif_LA = 0;
        tableau.qualification_enseignant.Pourcentage_LA = 0;
        tableau.qualification_enseignant.Effectif_IR = 0;
        tableau.qualification_enseignant.Pourcentage_DR = 0;
        tableau.qualification_enseignant.Autres = 0;
        tableau.qualification_enseignant.Total = 0;
        tableau.qualification_enseignant.Pourcentage = 0;
        return tableau;
    }

    private void initializeRemainingEmptyTables(AnnuaireResponse response, String sousProvedName) {
        // Initialiser l'objet annuaire s'il n'existe pas
        if (response.annuaire == null) {
            response.annuaire = new AnnuaireResponse.Annuaire();
        }

        // Enseignement maternel - initialiser seulement si null
        if (response.annuaire.enseignement_maternel == null) {
            response.annuaire.enseignement_maternel = new AnnuaireResponse.EnseignementMaternel();
        }

        // Tableau 4
        if (response.annuaire.enseignement_maternel.tableau4_repartition_ecoles_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_maternel.tableau4_repartition_ecoles_par_province_et_regime_de_gestion = createEmptyTableau4(
                    sousProvedName);
        }

        // Tableau 5
        if (response.annuaire.enseignement_maternel.tableau5_repartition_classes_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_maternel.tableau5_repartition_classes_par_province_et_regime_de_gestion = createEmptyTableau5(
                    sousProvedName);
        }

        // Tableau 6
        if (response.annuaire.enseignement_maternel.tableau6_repartition_enfants_inscrits_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_maternel.tableau6_repartition_enfants_inscrits_par_province_et_regime_de_gestion = createEmptyTableau6(
                    sousProvedName);
        }

        // Tableau 7
        if (response.annuaire.enseignement_maternel.tableau7_participation_filles_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_maternel.tableau7_participation_filles_par_province_et_regime_de_gestion = createEmptyTableau7(
                    sousProvedName);
        }

        // Tableau 8
        if (response.annuaire.enseignement_maternel.tableau8_participation_educateurs_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_maternel.tableau8_participation_educateurs_par_province_et_regime_de_gestion = createEmptyTableau8(
                    sousProvedName);
        }

        // Tableau 9
        if (response.annuaire.enseignement_maternel.tableau9_repartition_educateurs_par_province_et_qualification == null) {
            response.annuaire.enseignement_maternel.tableau9_repartition_educateurs_par_province_et_qualification = createEmptyTableau9(
                    sousProvedName);
        }

        // Proportion salles activités
        if (response.annuaire.enseignement_maternel.proportion_salles_activites == null) {
            response.annuaire.enseignement_maternel.proportion_salles_activites = createEmptyProportionSallesActivites();
        }

        // Enseignement primaire - initialiser seulement si null
        if (response.annuaire.enseignement_primaire == null) {
            response.annuaire.enseignement_primaire = new AnnuaireResponse.EnseignementPrimaire();
        }

        // Tableau 30
        if (response.annuaire.enseignement_primaire.tableau30_repartition_ecoles_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau30_repartition_ecoles_par_province_et_regime_de_gestion = createEmptyTableau30(
                    sousProvedName);
        }

        // Tableau 31
        if (response.annuaire.enseignement_primaire.tableau31_repartition_classes_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau31_repartition_classes_par_province_et_regime_de_gestion = createEmptyTableau31(
                    sousProvedName);
        }

        // Tableau 32
        if (response.annuaire.enseignement_primaire.tableau32_repartition_eleves_inscrits_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau32_repartition_eleves_inscrits_par_province_et_regime_de_gestion = createEmptyTableau32(
                    sousProvedName);
        }

        // Tableau 33
        if (response.annuaire.enseignement_primaire.tableau33_participation_filles_inscrites_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau33_participation_filles_inscrites_par_province_et_regime_de_gestion = createEmptyTableau33(
                    sousProvedName);
        }

        // Tableau 34
        if (response.annuaire.enseignement_primaire.tableau34_repartition_eleves_par_province_et_type_enseignement == null) {
            response.annuaire.enseignement_primaire.tableau34_repartition_eleves_par_province_et_type_enseignement = createEmptyTableau34(
                    sousProvedName);
        }

        // Tableau 35
        if (response.annuaire.enseignement_primaire.tableau35_repartition_personnel_enseignant_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau35_repartition_personnel_enseignant_par_province_et_regime_de_gestion = createEmptyTableau35(
                    sousProvedName);
        }

        // Tableau 36
        if (response.annuaire.enseignement_primaire.tableau36_participation_femmes_enseignantes_par_province_et_regime_de_gestion == null) {
            response.annuaire.enseignement_primaire.tableau36_participation_femmes_enseignantes_par_province_et_regime_de_gestion = createEmptyTableau36(
                    sousProvedName);
        }

        // Tableau 37
        if (response.annuaire.enseignement_primaire.tableau37_repartition_personnel_enseignant_par_province_et_qualification == null) {
            response.annuaire.enseignement_primaire.tableau37_repartition_personnel_enseignant_par_province_et_qualification = createEmptyTableau37(
                    sousProvedName);
        }

        // Proportion salles activités
        if (response.annuaire.enseignement_primaire.proportion_salles_activites == null) {
            response.annuaire.enseignement_primaire.proportion_salles_activites = createEmptyProportionSallesActivites();
        }

        // Enseignement secondaire - initialiser seulement si null
        if (response.annuaire.enseignement_secondaire == null) {
            response.annuaire.enseignement_secondaire = new AnnuaireResponse.EnseignementSecondaire();
        }

        // Proportion salles activités
        if (response.annuaire.enseignement_secondaire.proportion_salles_activites == null) {
            response.annuaire.enseignement_secondaire.proportion_salles_activites = createEmptyProportionSallesActivites();
        }
    }

    private AnnuaireResponse.ProportionSallesActivite createEmptyProportionSallesActivites() {
        AnnuaireResponse.ProportionSallesActivite proportion = new AnnuaireResponse.ProportionSallesActivite();
        proportion.bon_etat = createEmptySalleActiviteStat();
        proportion.en_dur = createEmptySalleActiviteStat();
        proportion.en_paille = createEmptySalleActiviteStat();
        proportion.en_semi_dur = createEmptySalleActiviteStat();
        proportion.en_terre_battue = createEmptySalleActiviteStat();
        return proportion;
    }

    private AnnuaireResponse.SalleActiviteStat createEmptySalleActiviteStat() {
        AnnuaireResponse.SalleActiviteStat stat = new AnnuaireResponse.SalleActiviteStat();
        stat.nombre_salles = 0;
        stat.nombre_salles_type = 0;
        stat.pourcentage = 0.0f;
        return stat;
    }

}