package org.example.service;

import org.example.dto.Incident;
import org.example.dto.IncidentFilter;

public interface IncidentManager {

    void createIncident(Incident incident);

    void escalateIncident(Incident incident);

    void acknowledgeIncident(Incident incident);

    void resolveIncident(Incident incident);

    void closeIncident(Incident incident);

    void filterIncidents(IncidentFilter incidentFilter);
}
