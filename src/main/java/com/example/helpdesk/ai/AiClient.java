package com.example.helpdesk.ai;

import com.example.helpdesk.domain.Ticket;

public interface AiClient {
    Triage classify(Ticket ticket);
}