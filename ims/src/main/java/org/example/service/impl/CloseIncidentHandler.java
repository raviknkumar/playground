package org.example.service.impl;

import org.example.constants.Event;
import org.example.service.IncidentEventHandler;
import org.example.service.IncidentRepository;

public class CloseIncidentHandler extends IncidentEventHandler {

    public CloseIncidentHandler(IncidentRepository incidentRepository) {
        super(incidentRepository);
    }

    @Override
    protected Event handler() {
        return Event.CLOSE;
    }
}