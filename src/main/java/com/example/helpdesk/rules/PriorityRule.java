package com.example.helpdesk.rules;

import com.example.helpdesk.domain.Priority;
import com.example.helpdesk.domain.Ticket;

import java.util.Optional;

@FunctionalInterface
public interface PriorityRule {
    Optional<Priority> check(Ticket ticket);
}