package com.example.helpdesk.service;

import com.example.helpdesk.domain.*;
import com.example.helpdesk.repositories.TicketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository tickets;

    public TicketService(TicketRepository tickets) {
        this.tickets = tickets;
    }

    @Transactional
    public Ticket create(String email, String subject, String body) {
        Ticket ticket = Ticket.builder()
                .customerEmail(email)
                .subject(subject)
                .body(body)
                .build();
        return tickets.save(ticket);
    }

    @Transactional(readOnly = true)
    public Ticket get(Long id) {
        return tickets.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Page<Ticket> search(TicketStatus status, Priority priority, Pageable pageable) {
        return tickets.search(status, priority, pageable);
    }
}