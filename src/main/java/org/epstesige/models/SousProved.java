package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "sous_proved")
public class SousProved extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public Long id;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "fk_territoire_id")
    public Territoire territoire;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "fk_proved_id")
    public Proved proved;

    @Column(name = "libelle")
    public String libelle;

    @Column(name = "lieu_implantation")
    public String lieuImplantation;

    @Column(name = "slug")
    public String slug;

    @Column(name = "created_at")
    public LocalDateTime createdAt;
}