package org.epstesige.repositories.st1_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.ManuelsEnfants;


@ApplicationScoped
public class ManuelsGuidesRepository implements PanacheRepository<ManuelsEnfants> {
    public ManuelsEnfants findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
