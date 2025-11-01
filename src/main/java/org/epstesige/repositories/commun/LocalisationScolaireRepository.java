package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.LocalisationScolaire;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LocalisationScolaireRepository implements PanacheRepository<LocalisationScolaire> {
    public LocalisationScolaire findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
