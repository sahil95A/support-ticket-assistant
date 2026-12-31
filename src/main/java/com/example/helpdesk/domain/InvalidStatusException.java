package com.example.helpdesk.domain;

import org.springframework.http.HttpStatus;

public class InvalidStatusException extends HelpdeskException{

    public InvalidStatusException(TicketStatus from, TicketStatus to ) {
        super("Cannot move ticket from " + from +  " to " + to);
    }
    @Override
    public HttpStatus status() {
        return HttpStatus.CONFLICT;
    }
}
