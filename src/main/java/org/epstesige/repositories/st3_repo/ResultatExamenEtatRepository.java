package org.epstesige.repositories.st3_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_3.ResultatExamenEtat;

@ApplicationScoped
public class ResultatExamenEtatRepository implements PanacheRepository<ResultatExamenEtat> {
    public ResultatExamenEtat findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
