package org.example.validator;

import org.example.dto.Incident;

public class UpdateIncidentValidator extends IncidentValidator {
    public static UpdateIncidentValidator INSTANCE = new UpdateIncidentValidator();

    public void validateIncident(Incident incident) {
        if (incident.getId() == null) {
            throw new RuntimeException("incident should have an id");
        }
    }
}
