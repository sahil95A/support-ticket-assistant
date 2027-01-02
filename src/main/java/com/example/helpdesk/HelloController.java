package com.example.helpdesk;

import com.example.helpdesk.ai.Triage;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.service.TicketProcessor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ChatClient chat;
    private final TicketProcessor processor;

    public HelloController(ChatClient.Builder builder, TicketProcessor processor) {
        this.chat = builder.build();
        this.processor = processor;
    }

    @GetMapping("/hello")
    public String hello() {
        return chat.prompt().user("Say hello in one short line").call().content();
    }

    @GetMapping("/try-triage")
    public Triage tryTriage(@RequestParam String text) {
        Ticket ticket = Ticket.builder()
                .customerEmail("test@example.com").subject("Test").body(text).build();
        return processor.triage(ticket);
    }
}