package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.ReglementVigueur;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReglementVigueurRepository implements PanacheRepository<ReglementVigueur> {
    public ReglementVigueur findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
