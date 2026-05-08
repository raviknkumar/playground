package org.example.service.impl;

import org.example.dto.Incident;
import org.example.dto.IncidentFilter;
import org.example.service.IncidentManager;
import org.example.service.IncidentRepository;

public class IncidentManagerImpl implements IncidentManager {

    IncidentRepository incidentRepository = new IncidentRepository();

    TriggerIncidentHandler triggerIncidentHandler = new TriggerIncidentHandler(incidentRepository);
    AcknowledgeIncidentHandler acknowledgeIncidentHandler = new AcknowledgeIncidentHandler(incidentRepository);
    ResolveIncidentHandler resolveIncidentHandler = new ResolveIncidentHandler(incidentRepository);
    EscalateIncidentHandler escalateIncidentHandler = new EscalateIncidentHandler(incidentRepository);
    CloseIncidentHandler closeIncidentHandler = new CloseIncidentHandler(incidentRepository);

    @Override
    public void createIncident(Incident incident) {
        triggerIncidentHandler.processUpdate(incident);
    }

    @Override
    public void escalateIncident(Incident incident) {
        escalateIncidentHandler.processUpdate(incident);
    }

    @Override
    public void acknowledgeIncident(Incident incident) {
        acknowledgeIncidentHandler.processUpdate(incident);
    }

    @Override
    public void resolveIncident(Incident incident) {
        resolveIncidentHandler.processUpdate(incident);
    }

    @Override
    public void closeIncident(Incident incident) {
        closeIncidentHandler.processUpdate(incident);
    }

    @Override
    public void filterIncidents(IncidentFilter incidentFilter) {
        incidentRepository.filterIncidents(incidentFilter);
    }
}
