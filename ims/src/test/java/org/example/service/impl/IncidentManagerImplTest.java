package org.example.service.impl;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.example.constants.Service;
import org.example.constants.Status;
import org.example.dto.Incident;
import org.example.service.IncidentManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class IncidentManagerImplTest {

    private Timestamp getTimestamp(String year, String month, String date, String hour, String minute, String second) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        Date parsedDate = dateFormat.parse("%s-%s-%s %s:%s:%s".formatted(year, month, date, hour, minute, second));
        return new Timestamp(parsedDate.getTime());
    }

    IncidentManager incidentManager;

    @BeforeEach
    public void init(){
        // initialise incident manager
        incidentManager = new IncidentManagerImpl();
    }

    @Test
    void createIncidentSuccess() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                         .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        Assertions.assertEquals(Status.TRIGGERED, incident.getStatus());
        Assertions.assertEquals("1", incident.getId());
    }

    @Test
    void createIncidentWithIdShouldFail() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                         .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> incidentManager.createIncident(incident));
        Assertions.assertEquals("incident should not have an id", runtimeException.getMessage());
    }

    @Test
    void escalateIncident() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incidentManager.escalateIncident(incident);
        Assertions.assertEquals(Status.ESCALATED, incident.getStatus());
        Assertions.assertEquals("1", incident.getId());
    }

    @Test
    void escalateResolvedIncidentShouldThrowError() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incident.setStatus(Status.RESOLVED);

        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> incidentManager.escalateIncident(incident));
        Assertions.assertEquals("event cannot be escalated", runtimeException.getMessage());
    }

    @Test
    void acknowledgeIncident() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incidentManager.acknowledgeIncident(incident);
        Assertions.assertEquals(Status.ACKNOWLEDGED, incident.getStatus());
        Assertions.assertEquals("1", incident.getId());
    }

    @Test
    void acknowledgeResolvedIncidentShouldThrowError() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incident.setStatus(Status.RESOLVED);

        incidentManager.acknowledgeIncident(incident);
        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> incidentManager.acknowledgeIncident(incident));
        Assertions.assertEquals("event cannot be acknowledged", runtimeException.getMessage());
    }

    @Test
    void resolveIncident() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incidentManager.resolveIncident(incident);
        Assertions.assertEquals(Status.RESOLVED, incident.getStatus());
        Assertions.assertEquals("1", incident.getId());
    }

    @Test
    void resolveClosedIncidentShouldThrowError() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incident.setStatus(Status.CLOSED);

        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> incidentManager.resolveIncident(incident));
        Assertions.assertEquals("event cannot be resolved", runtimeException.getMessage());
    }

    @Test
    void closeIncident() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incidentManager.closeIncident(incident);
        Assertions.assertEquals(Status.CLOSED, incident.getStatus());
        Assertions.assertEquals("1", incident.getId());
    }

    @Test
    void closedIncidentCannotBeClosed() throws ParseException {
        Incident incident = Incident.builder().service(Service.SERVICE_A).title("Service-A incident").description("high error rate")
                                    .openedAt(getTimestamp("2024", "08", "01", "09", "00", "00")).build();
        incidentManager.createIncident(incident);
        incidentManager.closeIncident(incident);

        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> incidentManager.closeIncident(incident));
        Assertions.assertEquals("event cannot be closed", runtimeException.getMessage());
    }

    @Test
    void filterIncidentsWithNoResults() {

    }

    @Test
    void testFilterIncidentsSuccess() {

    }
}