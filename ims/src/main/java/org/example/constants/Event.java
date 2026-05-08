package org.example.constants;

import static org.example.constants.Status.ACKNOWLEDGED;
import static org.example.constants.Status.CLOSED;
import static org.example.constants.Status.ESCALATED;
import static org.example.constants.Status.RESOLVED;
import static org.example.constants.Status.TRIGGERED;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Event {
    TRIGGER(List.of(), TRIGGERED, "event cannot be triggered"),
    ESCALATE(List.of(TRIGGERED), ESCALATED, "event cannot be escalated"),
    ACKNOWLEDGE(List.of(TRIGGERED, ESCALATED), ACKNOWLEDGED, "event cannot be acknowledged"),
    CLOSE(List.of(TRIGGERED, ACKNOWLEDGED, ESCALATED), CLOSED, "event cannot be closed"),
    RESOLVE(List.of(TRIGGERED, ACKNOWLEDGED, ESCALATED), RESOLVED, "event cannot be resolved");

    private final List<Status> initialStates;

    private final Status finalState;

    private final String errorMessage;

    public void isAllowed(Status currentState){
        if(initialStates.isEmpty())
            return;
        if(!initialStates.contains(currentState))
            throw new RuntimeException(errorMessage);
    }
}
