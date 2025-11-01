package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.SanteSexuelleReproductive;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SanteSexuelleReproductiveRepository implements PanacheRepository<SanteSexuelleReproductive> {
    public SanteSexuelleReproductive findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
