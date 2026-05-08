package org.example.dto;

import java.sql.Timestamp;
import org.example.constants.Service;
import org.example.constants.Severity;
import org.example.constants.Status;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IncidentFilter {
    private String id;

    private Service service;

    private Status status;

    private Severity severity;

    private Timestamp openedAt;
}
