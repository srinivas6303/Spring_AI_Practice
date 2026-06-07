package com.srinivas.spring_ai.firstproject.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.mistralai.MistralAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    @Autowired
    @Qualifier("MistralClient")
    private ChatClient mistralClient;

//    private ChatClient chatClient;
//
//    public ChatController(ChatClient.Builder builder){
//        this.chatClient=builder
////                .defaultOptions(MistralAiChatOptions.builder()
////                        .temperature(0.3)
////                        .maxTokens(10))
//                .build();
//    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "q",required = true) String question){

//        Prompt prompt=new Prompt(question,MistralAiChatOptions.builder()
//                .temperature(0.9)
//                .maxTokens(20)
//                .build());

        var content =mistralClient.prompt(question)
                .call()
                .content();

        return content;
    }



}
