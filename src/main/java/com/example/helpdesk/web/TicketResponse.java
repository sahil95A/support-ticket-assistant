package com.example.helpdesk.web;

import com.example.helpdesk.domain.Category;
import com.example.helpdesk.domain.Priority;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.domain.TicketStatus;
import java.time.Instant;
public record TicketResponse(
        Long id,
        String customerEmail,
        String subject,
        String body,
        Category category,
        Priority priority,
        TicketStatus status,
        Instant createdAt

) {
    public static TicketResponse from(Ticket t) {
        return new TicketResponse(
                t.getId(),
                t.getCustomerEmail(),
                t.getSubject(),
                t.getBody(),
                t.getCategory(),
                t.getPriority(),
                t.getStatus(),
                t.getCreatedAt()
        );
    }
}

