package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.Enseignant;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class EnseignantsSt1Repository implements PanacheRepository<Enseignant> {
    public Enseignant findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
