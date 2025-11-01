package org.epstesige.repositories.st3_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_3.EffectifParCategorieParticuliere;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class EffectifParCategorieParticuliereRepository implements PanacheRepository<EffectifParCategorieParticuliere> {
    public EffectifParCategorieParticuliere findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}