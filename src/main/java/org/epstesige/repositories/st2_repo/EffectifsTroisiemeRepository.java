package org.epstesige.repositories.st2_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_2.EffectifsTroisieme;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EffectifsTroisiemeRepository implements PanacheRepository<EffectifsTroisieme> {
    public EffectifsTroisieme findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}