package com.example.helpdesk;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ChatClient chat;

    public HelloController(ChatClient.Builder builder) {
        this.chat = builder.build();
    }

    @GetMapping("/hello")
    public String hello() {
        return chat.prompt().user("Say hello in one short line").call().content();
    }
}