package org.example.service.impl;

import org.example.constants.Event;
import org.example.dto.Incident;
import org.example.service.IncidentEventHandler;
import org.example.service.IncidentRepository;

public class AcknowledgeIncidentHandler extends IncidentEventHandler {

    public AcknowledgeIncidentHandler(IncidentRepository incidentRepository) {
        super(incidentRepository);
    }

    @Override
    public Event handler() {
        return Event.ACKNOWLEDGE;
    }

    @Override
    public Incident processUpdate(Incident incident) {
        return super.processUpdate(incident);
    }
}
