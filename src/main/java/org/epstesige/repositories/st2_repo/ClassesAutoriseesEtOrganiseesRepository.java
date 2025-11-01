package org.epstesige.repositories.st2_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_2.ClassesAutoriseesEtOrganisees;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClassesAutoriseesEtOrganiseesRepository implements PanacheRepository<ClassesAutoriseesEtOrganisees> {
    public ClassesAutoriseesEtOrganisees findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}