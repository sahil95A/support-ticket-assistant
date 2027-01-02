package com.example.helpdesk.rules;

import com.example.helpdesk.domain.Priority;
import com.example.helpdesk.domain.Ticket;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Optional;

@Component
public class DoubleChargeRule implements PriorityRule {

    @Override
    public Optional<Priority> check(Ticket ticket) {
        String body = ticket.getBody().toLowerCase(Locale.ROOT);
        if (body.contains("charged twice") || body.contains("charged two times")) {
            return Optional.of(Priority.HIGH);
        }
        return Optional.empty();
    }
}