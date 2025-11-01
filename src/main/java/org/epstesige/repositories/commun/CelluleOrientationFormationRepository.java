package org.epstesige.repositories.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.CelluleOrientationFormation;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CelluleOrientationFormationRepository implements PanacheRepository<CelluleOrientationFormation> {
    public CelluleOrientationFormation findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
