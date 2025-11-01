package org.epstesige.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.ObservesAsync;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.epstesige.models.FormSt;
import org.epstesige.repository.AnnuaireRepository;
import org.jboss.logging.Logger;

@ApplicationScoped
public class AnnuaireUpdateService {

    private static final Logger LOG = Logger.getLogger(AnnuaireUpdateService.class);

    @Inject
    AnnuaireRepository annuaireRepository;

    // ⬇️ Asynchrone et transaction séparée : évite d’impacter la requête POST
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void onFormCreatedOrUpdated(@ObservesAsync FormSt form) {
        try {
            LOG.infof("Updating annuaire for form ID: %d, Type: %s", form.id, form.getType());
            annuaireRepository.getAnnuaireData(form.getProvinceId(), form.getProvedId(), form.getSousProvedId(),
                    form.getIdannee());
            LOG.infof("Annuaire updated successfully for form ID: %d", form.id);
        } catch (Exception e) {
            LOG.errorf("Failed to update annuaire for form ID: %d. Error: %s", form.id, e.getMessage());
        }
    }
}
