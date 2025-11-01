package org.epstesige.repositories.st3_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_3.EquipementExistant;

@ApplicationScoped
public class EquipementExistantRepository implements PanacheRepository<EquipementExistant> {
    public EquipementExistant findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
