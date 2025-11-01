package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Violences;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ViolencesRepository implements PanacheRepository<Violences> {
    public Violences findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
