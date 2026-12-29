package com.example.helpdesk.domain;

public class InvalidStatusException extends HelpdeskException{

    protected InvalidStatusException(TicketStatus from, TicketStatus to ) {
        super("Cannot move ticket from" + from +  "to" + to);
    }
}
