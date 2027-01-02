package com.example.helpdesk;

import com.example.helpdesk.ai.AiClient;
import com.example.helpdesk.ai.Triage;
import com.example.helpdesk.domain.Ticket;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final ChatClient chat;
    private final AiClient ai;

    public HelloController(ChatClient.Builder builder, AiClient ai) {
        this.chat = builder.build();
        this.ai = ai;
    }

    @GetMapping("/hello")
    public String hello() {
        return chat.prompt().user("Say hello in one short line").call().content();
    }

    @GetMapping("/try-triage")
    public Triage tryTriage(@RequestParam String text) {
        Ticket ticket = Ticket.builder()
                .customerEmail("test@example.com")
                .subject("Test")
                .body(text)
                .build();
        return ai.classify(ticket);
    }
}