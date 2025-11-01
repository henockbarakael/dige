package org.epstesige.repositories.st3_repo;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_3.EffectifEleveInscritSexeAnneeEtudeAgeRevolu;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EffectifEleveInscritSexeAnneeEtudeAgeRevoluRepository
        implements PanacheRepository<EffectifEleveInscritSexeAnneeEtudeAgeRevolu> {
    public EffectifEleveInscritSexeAnneeEtudeAgeRevolu findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}

