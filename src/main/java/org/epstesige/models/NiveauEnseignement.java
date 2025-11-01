package org.epstesige.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "niveau_enseignement")
public class NiveauEnseignement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 100)
    public String nom; // ex: "Pré-primaire", "Primaire", "Secondaire"

    @Column(nullable = false, length = 100)
    public String code;

    @Column(columnDefinition = "TEXT")
    public String description;

    @Column(name = "duree_annees")
    public Integer dureeAnnees;

    @Column(name = "age_minimum")
    public Integer ageMinimum;

    @OneToMany(mappedBy = "niveau", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    public List<Cycle> cycles = new ArrayList<>();

    // utilitaires
    public void addCycle(Cycle c) {
        c.niveau = this;
        this.cycles.add(c);
    }

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;


        // Méthode de pré-persist (création)
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    // Méthode de pré-update (mise à jour)
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // EntityManager injection
    @PersistenceContext
    static EntityManager em;

    // Find a NiveauEnseignement by id
    public static NiveauEnseignement findById(Long id) {
        return em.find(NiveauEnseignement.class, id);
    }

    // List all NiveauEnseignement records
    public static List<NiveauEnseignement> listAll() {
        return em.createQuery("SELECT n FROM NiveauEnseignement n", NiveauEnseignement.class).getResultList();
    }

    // Delete a NiveauEnseignement by id
    @Transactional
    public static boolean deleteById(Long id) {
        NiveauEnseignement entity = findById(id);
        if (entity != null) {
            em.remove(entity);
            return true;
        }
        return false;
    }

    // Persist the current entity
    @Transactional
    public void persist() {
        if (this.id == null) {
            em.persist(this);
        } else {
            em.merge(this);
        }
    }
}
