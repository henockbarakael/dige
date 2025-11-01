package org.epstesige.repositories.st3_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_3.EffectifParAgeEtSexe;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class EffectifParAgeEtSexeRepository implements PanacheRepository<EffectifParAgeEtSexe> {
    public EffectifParAgeEtSexe findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}

