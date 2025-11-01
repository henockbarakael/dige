package org.epstesige.repository;

import java.util.List;


import org.epstesige.models.Province;


import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public class ProvinceRepository implements PanacheRepository<Province> {
    public List<Province> findAllWithHierarchy() {
        return find("SELECT DISTINCT p FROM Province p " +
                "LEFT JOIN FETCH p.proveds pr " +
                "LEFT JOIN FETCH pr.territoires t " +
                "LEFT JOIN FETCH t.proved ")
                .list();
    }
}