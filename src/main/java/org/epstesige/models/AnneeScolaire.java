package org.epstesige.models;

import java.util.List;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "annee_scolaire")
public class AnneeScolaire extends PanacheEntity {

    @Column(name = "valid")
    public boolean valid;

    @Column(name = "active")
    public boolean active;

    @Column(name = "generate")
    public boolean generate;

    @Column(name = "open")
    public boolean open;

    @Column(name = "lib_annee_scolaire")
    public String libAnneeScolaire;

    // Champ transient qui ne sera pas persisté en base
    @Transient
    public Double taux_couverture_global_republic_par_annee;

    // Méthode pour calculer le taux de couverture
    // public static Double calculerTauxCouvertureGlobal(Long anneeId) {
    // String query = "SELECT " +
    // "ROUND((COUNT(CASE WHEN i.remplissage = 1 THEN 1 END) * 100.0) /
    // NULLIF(COUNT(e.id), 0), 2) AS taux " +
    // "FROM etablissement e " +
    // "JOIN identification i ON e.id = i.fk_etab_id " +
    // "JOIN annee_scolaire a ON i.fk_annee_id = a.id " +
    // "WHERE a.id = ?1";

    public static Double calculerTauxCouvertureGlobal(Long anneeId) {
        String query = "SELECT " +
                "ROUND((COUNT(DISTINCT ig.fk_etab_id) * 100.0) / NULLIF(COUNT(DISTINCT i.fk_etab_id), 0), 2) AS taux " +
                "FROM identification i " +
                "LEFT JOIN infos_generales_etab ig ON i.fk_etab_id = ig.fk_etab_id AND i.fk_annee_id = ig.fk_annee_id "
                +
                "JOIN annee_scolaire a ON i.fk_annee_id = a.id " +
                "WHERE a.id = ?1";

        try {
            return ((Number) getEntityManager().createNativeQuery(query)
                    .setParameter(1, anneeId)
                    .getSingleResult()).doubleValue();
        } catch (Exception e) {
            return 0.0;
        }
    }

    public Long getId() {
        return id;
    } // PanacheEntity a id public, mais pas de getter

    public String getLibAnneeScolaire() {
        return libAnneeScolaire;
    }

    // Méthode pour récupérer toutes les années avec taux de couverture
    public static List<AnneeScolaire> listAllWithTauxCouverture() {
        List<AnneeScolaire> annees = listAll();
        annees.forEach(a -> a.taux_couverture_global_republic_par_annee = calculerTauxCouvertureGlobal(a.id));
        return annees;
    }
}