package org.epstesige.repositories.commun;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.LocalisationAdministrative;

@ApplicationScoped
public class LocalisationAdministrativeRepository implements PanacheRepository<LocalisationAdministrative> {
    public LocalisationAdministrative findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
