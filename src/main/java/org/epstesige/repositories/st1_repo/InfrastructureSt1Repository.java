package org.epstesige.repositories.st1_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.Infrastructure;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class InfrastructureSt1Repository implements PanacheRepository<Infrastructure> {
    public Infrastructure findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
