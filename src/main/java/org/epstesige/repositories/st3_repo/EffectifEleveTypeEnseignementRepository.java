package org.epstesige.repositories.st3_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.epstesige.models.FormSt;
import org.epstesige.models.st_3.EffectifEleveTypeEnseignement;

@ApplicationScoped
public class EffectifEleveTypeEnseignementRepository implements PanacheRepository<EffectifEleveTypeEnseignement> {
    public EffectifEleveTypeEnseignement findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}
