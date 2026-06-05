package com.srinivas.spring_ai.firstproject.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private ChatClient openAiClient;
    private ChatClient mistralAiClient;

    public ChatController(@Qualifier("openAiClient") ChatClient openAiClient, @Qualifier("mistralAiClient") ChatClient mistralAiClient){
        this.openAiClient=openAiClient;
        this.mistralAiClient=mistralAiClient;
    }


    @GetMapping("/openai")
    public ResponseEntity<String> chat1(@RequestParam(value = "q", required = true) String question){
        var response=openAiClient.prompt(question).call().content();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/mistral")
    public ResponseEntity<String> chat2(@RequestParam(value = "q", required = true) String question){
        var response=mistralAiClient.prompt(question).call().content();
        return ResponseEntity.ok(response);
    }
}
