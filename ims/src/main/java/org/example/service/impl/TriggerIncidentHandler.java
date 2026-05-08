package org.example.service.impl;

import org.example.constants.Event;
import org.example.dto.Incident;
import org.example.service.IncidentEventHandler;
import org.example.service.IncidentRepository;

public class TriggerIncidentHandler extends IncidentEventHandler {

    public TriggerIncidentHandler(IncidentRepository incidentRepository) {
        super(incidentRepository);
    }

    @Override
    public Event handler() {
        return Event.TRIGGER;
    }

    @Override
    public Incident processUpdate(Incident incident) {
        handler().isAllowed(incident.getStatus());
        incident.setStatus(handler().getFinalState());
        incidentRepository.addIncident(incident);
        return incident;
    }
}
