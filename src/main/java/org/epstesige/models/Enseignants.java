package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


@Entity
@Table(name = "enseigants")
public class Enseignants extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //
    public Long FormStId;

    @Convert(converter = HashMapConverter.class)
    @Column(columnDefinition = "TEXT") // ou "JSONB" si vous utilisez PostgreSQL
    public ArrayList enseignants = new ArrayList();
}
