package org.epstesige.repositories.commun;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.InformationsGenerale;

@ApplicationScoped
public class InformationsGeneraleRepository implements PanacheRepository<InformationsGenerale> {
    public InformationsGenerale findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
