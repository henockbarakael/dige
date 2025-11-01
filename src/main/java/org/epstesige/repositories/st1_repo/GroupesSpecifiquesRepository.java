package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.GroupesSpecifiques;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GroupesSpecifiquesRepository implements PanacheRepository<GroupesSpecifiques> {
    public GroupesSpecifiques findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
