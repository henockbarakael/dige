package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.Locaux;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LocauxRepository implements PanacheRepository<Locaux> {
    public Locaux findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
