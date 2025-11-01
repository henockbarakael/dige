package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "proveds")
public class Proved extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "fk_province_id", insertable = false, updatable = false)
    public Long fkProvinceId;

    public String libelle;
    public String slug;
    public LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "fk_province_id")
    @JsonIgnoreProperties("proveds")
    public Province province;

    @OneToMany(mappedBy = "proved", fetch = FetchType.LAZY)
    @JsonIgnoreProperties({ "proved", "territoire" }) // correction ici (pas de territoire dans SousProved)
    public Set<SousProved> sousProved = new HashSet<>();

    @OneToMany(mappedBy = "proved", fetch = FetchType.LAZY)
    @JsonIgnoreProperties({ "proved", "sousProveds" }) // pour être propre
    public Set<Territoire> territoires = new HashSet<>();
}
