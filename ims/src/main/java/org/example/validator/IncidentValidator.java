package org.example.validator;

import org.example.dto.Incident;

public class IncidentValidator {

    public void validateIncident(Incident incident) {
        if(incident.getService() == null)
            throw new RuntimeException("incident should be attached to a service");

        if(incident.getOpenedAt() == null)
            throw new RuntimeException("incident should have an openedAt");

        if(incident.getTitle() == null)
            throw new RuntimeException("incident should have a title");
    }
}
