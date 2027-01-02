package com.example.helpdesk.service;

import com.example.helpdesk.ai.AiClient;
import com.example.helpdesk.ai.Triage;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.domain.TicketStatus;
import com.example.helpdesk.rules.PriorityRule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TicketProcessor {

    private static final Logger log = LoggerFactory.getLogger(TicketProcessor.class);

    private final TicketService tickets;
    private final AiClient ai;
    private final List<PriorityRule> rules;

    public TicketProcessor(TicketService tickets, AiClient ai, List<PriorityRule> rules) {
        this.tickets = tickets;
        this.ai = ai;
        this.rules = rules;
    }

    public void process(Long ticketId) {
        Ticket ticket = tickets.get(ticketId);
        if (ticket.getStatus() != TicketStatus.NEW) {
            return;
        }

        Triage triage;
        try {
            triage = triage(ticket);
        } catch (RuntimeException e) {
            log.warn("AI failed for ticket {}", ticketId, e);
            tickets.sendToHuman(ticketId);
            return;
        }
        tickets.saveTriage(ticketId, triage);
    }

    private Triage triage(Ticket ticket) {
        Triage fromAi = ai.classify(ticket);
        if (fromAi == null || fromAi.category() == null || fromAi.priority() == null) {
            throw new IllegalStateException("AI gave an incomplete answer");
        }
        return applyRules(ticket, fromAi);
    }

    private Triage applyRules(Ticket ticket, Triage fromAi) {
        return rules.stream()
                .map(rule -> rule.check(ticket))
                .flatMap(Optional::stream)
                .max(Comparator.naturalOrder())
                .filter(priority -> priority.compareTo(fromAi.priority()) > 0)
                .map(priority -> new Triage(fromAi.category(), priority))
                .orElse(fromAi);
    }
}