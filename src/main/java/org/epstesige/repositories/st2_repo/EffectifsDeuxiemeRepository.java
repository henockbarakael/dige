package org.epstesige.repositories.st2_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_2.EffectifsDeuxieme;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EffectifsDeuxiemeRepository implements PanacheRepository<EffectifsDeuxieme> {
    public EffectifsDeuxieme findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}