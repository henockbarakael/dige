package org.epstesige.repositories.commun;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.InventaireBanc;

@ApplicationScoped
public class InventaireBancRepository implements PanacheRepository<InventaireBanc> {
    public InventaireBanc findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
