package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "provinces")
@NamedEntityGraph(name = "province-with-proveds", attributeNodes = @NamedAttributeNode("proveds"))
public class Province extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "user_id")
    public Long userId;

    @Column(name = "libelle")
    public String libelle;

    @Column(name = "chef_lieu")
    public String chefLieu;

    @Column(name = "slug")
    public String slug;

    @Column(name = "created_at")
    public LocalDateTime createdAt;

    @Column(name = "is_deleted")
    public Boolean isDeleted = false;

    @OneToMany(mappedBy = "province", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({ "province", "territoires" })
    public Set<Proved> proveds = new HashSet<>();

    @PrePersist
    public void prePersist() {
        if (isDeleted == null)
            isDeleted = false;
    }

    @PreUpdate
    public void preUpdate() {
        if (isDeleted == null)
            isDeleted = false;
    }

}
