package org.example.service;

import org.example.constants.Event;
import org.example.dto.Incident;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class IncidentEventHandler {
    protected final IncidentRepository incidentRepository;

    protected abstract Event handler();

    public Incident processUpdate(Incident incident){
        handler().isAllowed(incident.getStatus());
        incident.setStatus(handler().getFinalState());
        incidentRepository.updateIncident(incident);
        return incident;
    }
}
