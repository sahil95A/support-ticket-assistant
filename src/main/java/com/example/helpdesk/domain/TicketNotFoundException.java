package com.example.helpdesk.domain;

import org.springframework.http.HttpStatus;

public class TicketNotFoundException extends HelpdeskException {
    public TicketNotFoundException(Long id) {
        super("Ticket " + id + " not found");
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.NOT_FOUND;
    }
}
