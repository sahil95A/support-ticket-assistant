package com.example.helpdesk.service;

import com.example.helpdesk.ai.AiClient;
import com.example.helpdesk.ai.Triage;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.rules.PriorityRule;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TicketProcessor {

    private final AiClient ai;
    private final List<PriorityRule> rules;

    public TicketProcessor(AiClient ai, List<PriorityRule> rules) {
        this.ai = ai;
        this.rules = rules;
    }

    public Triage triage(Ticket ticket) {
        Triage fromAi = ai.classify(ticket);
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