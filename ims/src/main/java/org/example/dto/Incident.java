package org.example.dto;

import static org.example.constants.Severity.P0;
import java.sql.Timestamp;
import org.example.constants.Service;
import org.example.constants.Severity;
import org.example.constants.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Incident {
    private String id;

    private String title;

    private String description;

    private Service service;

    private Timestamp openedAt;

    @Builder.Default
    private Severity severity = P0;

    private Status status;
}
