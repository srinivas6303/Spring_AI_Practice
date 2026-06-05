package com.srinivas.spring_ai.firstproject.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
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

    private OpenAiChatModel openAiChatModel;
    private MistralAiChatModel mistralAiChatModel;

    public ChatController(OpenAiChatModel openAiChatModel, MistralAiChatModel mistralAiChatModel) {
        this.openAiChatModel = openAiChatModel;
        this.mistralAiChatModel = mistralAiChatModel;
    }

    @GetMapping("/openai")
    public String askOpenAi(@RequestParam(value = "q", required = true) String question){
        return ChatClient
                .builder(openAiChatModel)
                .build()
                .prompt(question)
                .call()
                .content();
    }

    @GetMapping("/mistral")
    public String askMistral(@RequestParam(value = "q", required = true) String question){
        return ChatClient
                .builder(mistralAiChatModel)
                .build()
                .prompt(question)
                .call()
                .content();
    }
}
