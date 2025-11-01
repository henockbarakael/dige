package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.VihSida;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VihSidaRepository implements PanacheRepository<VihSida> {
    public VihSida findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
