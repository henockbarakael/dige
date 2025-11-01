package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.SensibilisationContreAbus;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SensibilisationContreAbusRepository implements PanacheRepository<SensibilisationContreAbus> {
    public SensibilisationContreAbus findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
