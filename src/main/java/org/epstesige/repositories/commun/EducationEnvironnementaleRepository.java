package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.EducationEnvironnementale;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EducationEnvironnementaleRepository implements PanacheRepository<EducationEnvironnementale> {
    public EducationEnvironnementale findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
