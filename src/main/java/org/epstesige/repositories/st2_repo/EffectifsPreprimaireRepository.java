package org.epstesige.repositories.st2_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_2.EffectifsPreprimaire;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EffectifsPreprimaireRepository implements PanacheRepository<EffectifsPreprimaire> {
    public EffectifsPreprimaire findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
