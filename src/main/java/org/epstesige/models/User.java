package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ← Indique à Hibernate d'utiliser l'auto-increment MySQL
    public Long id;

    @Column(name = "is_deleted")
    public boolean isDeleted;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt = LocalDateTime.now();

    @Column(name = "created_at")
    public LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "slug")
    public String slug;

    @Column(name = "about", columnDefinition = "TEXT")
    public String about;

    @Column(name = "first_name")
    public String firstName;

    @Column(name = "last_name")
    public String lastName;

    @Column(name = "active")
    public boolean active = true;

    @Column(name = "phone")
    public String phone;

    @Column(name = "email")
    public String email;

    @Column(name = "password")
    public String password;

    @Column(name = "roles")
    public String roles;

    @Column(name = "username")
    public String username;

    @Column(name = "fk_territoire_id")
    public Long territoireId;

    // @Column(name = "user_id")
    // public Long userId;

    @Column(name = "picture_id")
    public Long pictureId;

    @Column(name = "fk_sous_proved_id")
    public Long sousProvedId;

    @Column(name = "fk_proved_id")
    public Long provedId;

    @Column(name = "fk_province_id")
    public Long provinceId;

    @Column(name = "mdp")
    public String mdp;

    // Getters et setters si nécessaire
    // Méthodes personnalisées du repository
    // Lifecycle methods

    public String getName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}