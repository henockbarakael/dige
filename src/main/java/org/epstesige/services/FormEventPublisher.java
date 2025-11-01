package org.epstesige.services;

import org.epstesige.models.FormSt;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

@ApplicationScoped
public class FormEventPublisher {

    @Inject
    Event<FormSt> formEvent;

    public void publishFormCreated(FormSt form) {
        formEvent.fire(form);
    }

    public void publishFormUpdated(FormSt form) {
        formEvent.fire(form);
    }   
}
