package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.ReferenceJuridique;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReferenceJuridiqueRepository implements PanacheRepository<ReferenceJuridique> {
    public ReferenceJuridique findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
