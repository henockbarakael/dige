package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.StatistiqueEnseignantsForme;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class StatistiqueEnseignantsFormeRepository implements PanacheRepository<StatistiqueEnseignantsForme> {
    public StatistiqueEnseignantsForme findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
