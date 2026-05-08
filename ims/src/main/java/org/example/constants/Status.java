package org.example.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Status {
    TRIGGERED,
    ESCALATED,
    ACKNOWLEDGED,
    RESOLVED,
    CLOSED;
}
