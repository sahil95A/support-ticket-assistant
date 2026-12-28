package com.example.helpdesk.domain;
import java.util.Set;

public enum TicketStatus {
    NEW, READY_FOR_REVIEW, NEEDS_HUMAN, RESOLVED;

    public boolean canMoveTo(TicketStatus target) {
        Set<TicketStatus> allowed = switch (this) {
            case NEW -> Set.of(READY_FOR_REVIEW, NEEDS_HUMAN);
            case READY_FOR_REVIEW, NEEDS_HUMAN -> Set.of(RESOLVED);
            case RESOLVED -> Set.of();
        };
        return allowed.contains(target);
    }
}
