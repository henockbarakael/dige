package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.InformationRelativePersonnel;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InformationRelativePersonnelRepository implements PanacheRepository<InformationRelativePersonnel> {
    public InformationRelativePersonnel findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
