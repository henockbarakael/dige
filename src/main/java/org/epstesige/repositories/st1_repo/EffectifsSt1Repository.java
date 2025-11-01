package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EffectifsSt1Repository implements PanacheRepository<EffectifsParAge> {
    public EffectifsParAge findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
