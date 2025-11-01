package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.GuidesEducateurs;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GuidesEducateurRepository implements PanacheRepository<GuidesEducateurs> {
    public GuidesEducateurs findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}

