package com.srinivas.spring_ai.firstproject.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ChatController {
    private ChatClient chatClient;

    public ChatController(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "q",required = true) String question){
//        List<String> list=new ArrayList<>();
//        list.add("Explain java");
//        list.add("Explain C++");
//        list.add("Explain Python");
//        list.add("Explain javascript");
//
//        Prompt prompt=new Prompt(String.valueOf(list));

        var content=chatClient.prompt(question)
//                .user(question) //user question
//                .system("act like an professional guide") //control and guide ai behaviour
                .call()
                .chatResponse()
                .getResult()
                .getOutput();

                //.getMetadata();
        return String.valueOf(content);
    }

}
