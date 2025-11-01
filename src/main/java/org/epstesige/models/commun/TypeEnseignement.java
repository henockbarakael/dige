package org.epstesige.models.commun;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "type_enseignement")
public class TypeEnseignement extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true)
    public String libelle;

    // Constructeurs
    public TypeEnseignement() {}
    public TypeEnseignement(String libelle) {
        this.libelle = libelle;
    }
}
