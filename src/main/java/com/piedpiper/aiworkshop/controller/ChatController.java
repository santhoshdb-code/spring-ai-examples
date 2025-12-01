package com.piedpiper.aiworkshop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/openai/api/v1")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder){
        chatClient = builder
                .build();

    }

    @GetMapping("/chat")
    public String chat(){
        return chatClient
                .prompt()
                .user("tell me something about AI agent development that motivates me to become a agent developer")
                .call()
                .content();
    }

    @GetMapping("/stream")
    public Flux<String> stream(){
        return chatClient
                .prompt()
                .user("I am visiting Mysore, Can you give me 10 places I must visit in and around Mysore")
                .stream()
                .content();
    }
}
