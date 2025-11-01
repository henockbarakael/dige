// Nouveau fichier: FormStCommandService.java
package org.epstesige.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.transaction.Transactional.TxType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import org.epstesige.controller.FormStController;

/**
 * Exécute les écritures dans des transactions courtes (REQUIRES_NEW).
 * Idéalement, déplace la *logique métier* hors du controller vers un vrai
 * service.
 * Ici on réutilise tes méthodes existantes pour patch rapide.
 */
@ApplicationScoped
public class FormStCommandService {
    private static final Logger LOG = Logger.getLogger(FormStCommandService.class);

    @Inject
    FormStController controller;

    @Transactional(TxType.REQUIRES_NEW)
    public Response createFormTx(Object payload) {
        LOG.debug("FormStCommandService.createFormTx()");
        return controller.createForm((java.util.Map<String, Object>) payload);
    }

    @Transactional(TxType.REQUIRES_NEW)
    public Response updateFormTx(Long id, Object payload) {
        LOG.debugf("FormStCommandService.updateFormTx(id=%d)", id);
        return controller.updateForm(id, (java.util.Map<String, Object>) payload);
    }
}
