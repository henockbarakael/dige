package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.PersonnelAdministratif;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonnelAdministratifRepository implements PanacheRepository<PersonnelAdministratif> {
    public PersonnelAdministratif findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
