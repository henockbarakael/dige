package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "territoires")
public class Territoire extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "fk_proved_id", insertable = false, updatable = false)
    public Long fkProvedId;

    @Column(name = "fk_province_id", insertable = false, updatable = false)
    public Long fkProvinceId;

    public String libelle;
    public String slug;
    public LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "fk_proved_id")
    @JsonIgnore
    public Proved proved;


    @ManyToOne
    @JoinColumn(name = "fk_province_id")
    @JsonIgnore
    public Province province;

    @OneToMany(mappedBy = "territoire", fetch = FetchType.EAGER)
    @JsonIgnoreProperties({ "territoire", "proved" }) // Ajouté ici
    public Set<SousProved> sousProveds = new HashSet<>();


}
