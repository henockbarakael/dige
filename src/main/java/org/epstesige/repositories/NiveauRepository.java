package org.epstesige.repositories;

import java.util.List;

import org.epstesige.models.NiveauEnseignement;

public class NiveauRepository {
    public List<NiveauEnseignement> listAll() {
        return NiveauEnseignement.listAll();
    }

    public NiveauEnseignement findById(Long id) {
        return NiveauEnseignement.findById(id);
    }

    public NiveauEnseignement persist(NiveauEnseignement n) {
        n.persist();
        return n;
    }

    public boolean deleteById(Long id) {
        return NiveauEnseignement.deleteById(id);
    }
}
