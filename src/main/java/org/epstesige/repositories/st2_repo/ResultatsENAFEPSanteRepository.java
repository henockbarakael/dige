package org.epstesige.repositories.st2_repo;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import org.epstesige.models.FormSt;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_2.ResultatsENAFEPSante;


@ApplicationScoped
public class ResultatsENAFEPSanteRepository implements PanacheRepository<ResultatsENAFEPSante> {
    public ResultatsENAFEPSante findByFormSt(FormSt formSt) {
        return find("formSt", formSt).firstResult();
    }
}