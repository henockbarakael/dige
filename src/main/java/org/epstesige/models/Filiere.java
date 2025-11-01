package org.epstesige.models;

import jakarta.persistence.*;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "filieres")
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    public String nom;
    public int effectifElevesG7;
    public int effectifElevesG8;
    public int effectifElevesG1H;
    public int effectifElevesG2H;
    public int effectifElevesG3H;
    public int effectifElevesG4H;
    public int effectifElevesF7;
    public int effectifElevesF8;
    public int effectifElevesF1H;
    public int effectifElevesF2H;
    public int effectifElevesF3H;
    public int effectifElevesF4H;
}
