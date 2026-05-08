package org.example.validator;

import org.example.constants.Status;
import org.example.dto.Incident;

public class CreateIncidentValidator extends IncidentValidator {

    public static CreateIncidentValidator INSTANCE = new CreateIncidentValidator();

    public void validateIncident(Incident incident) {
        super.validateIncident(incident);
        if(incident.getId() != null) {
            throw new RuntimeException("incident should not have an id");
        }
        if(incident.getStatus() != Status.TRIGGERED){
            throw new RuntimeException("status of incident should be TRIGGERED");
        }
    }
}
