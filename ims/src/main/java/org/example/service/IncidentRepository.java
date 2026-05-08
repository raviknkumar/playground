package org.example.service;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import org.example.constants.Service;
import org.example.constants.Status;
import org.example.dto.Incident;
import org.example.dto.IncidentFilter;
import org.example.utils.ListUtils;
import org.example.validator.CreateIncidentValidator;
import org.example.validator.UpdateIncidentValidator;

public class IncidentRepository {
    private List<Incident> incidents = new ArrayList<>();

    private BigInteger id = BigInteger.ONE;

    private final Map<String, Incident> incidentsById = new HashMap<>();

    private final Map<Status, List<String>> incidentsByStatus = new EnumMap<>(Status.class);

    private final Map<Service, List<String>> incidentsByService = new EnumMap<>(Service.class);

    private final Map<Timestamp, List<String>> incidentsByOpenedAt = new HashMap<>();


    // ... add more index updaters
    private final List<Consumer<Incident>> incidentUpdaters = List.of(
            incident -> incidentsById.put(incident.getId(), incident),
            incident -> incidentsByStatus.computeIfAbsent(incident.getStatus(), k -> new ArrayList<>()).add(incident.getId()),
            incident -> incidentsByService.computeIfAbsent(incident.getService(), k -> new ArrayList<>()).add(incident.getId()),
            incident -> incidentsByOpenedAt.computeIfAbsent(incident.getOpenedAt(), k -> new ArrayList<>()).add(incident.getId())
    );


    public void addIncident(Incident incident) {
        CreateIncidentValidator.INSTANCE.validateIncident(incident);
        incident.setId(id.toString());
        id = id.add(BigInteger.ONE);
        incidents.add(incident);
        incidentUpdaters.forEach(incidentConsumer -> incidentConsumer.accept(incident));
    }

    public void updateIncident(Incident incident) {
        UpdateIncidentValidator.INSTANCE.validateIncident(incident);
        incidentUpdaters.forEach(incidentConsumer -> incidentConsumer.accept(incident));
    }

    public List<Incident> filterIncidents(IncidentFilter incidentFilter) {
        List<String> incidentIds = incidentsById.keySet().stream().toList();
        if (incidentFilter.getId() != null) {
            incidentIds = incidentIds.stream().filter(i -> Objects.equals(i, incidentFilter.getId())).toList();
        }
        if (incidentFilter.getOpenedAt() != null) {
            incidentIds = ListUtils.intersection(incidentIds, incidentsByOpenedAt.get(incidentFilter.getOpenedAt()));
        }
        if (incidentFilter.getService() != null) {
            List<String> filterIds = incidentsByService.get(incidentFilter.getService());
            incidentIds = ListUtils.intersection(incidentIds, filterIds);
        }
        if (incidentFilter.getStatus() != null) {
            incidentIds = ListUtils.intersection(incidentIds, incidentsByStatus.get(incidentFilter.getStatus()));
        }
        return incidentIds.stream().map(incidentsById::get).toList();
    }
}
