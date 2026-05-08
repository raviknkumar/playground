package org.example.service.impl;

import org.example.constants.Event;
import org.example.service.IncidentEventHandler;
import org.example.service.IncidentRepository;

public class EscalateIncidentHandler extends IncidentEventHandler {

    public EscalateIncidentHandler(IncidentRepository incidentRepository) {
        super(incidentRepository);
    }

    @Override
    protected Event handler() {
        return Event.ESCALATE;
    }
}
