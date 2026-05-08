package org.example.service;

import org.example.dto.Incident;

public abstract class IncidentEventManager {
    public abstract void validate(Incident incident);
    public abstract void processEvent(Incident incident);
}
