package com.srinivas.spring_ai.firstproject.controller;

import com.srinivas.spring_ai.firstproject.Entity.Blog;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.core.ParameterizedTypeReference;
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

    //single blog
    @GetMapping("/chat")
    public Blog chat(@RequestParam(value = "q",required = true) String question){

        Blog blog=chatClient.prompt()
                .user(question)
                .system("act like expert in blogs writing")
                .call()
                .entity(Blog.class);

        return  blog;
    }

    //multiples blogs
    @GetMapping("/chat1")
    public List<Blog> chat1(@RequestParam(value = "q",required = true) String question){

        List<Blog> blogs=chatClient.prompt()
                .user(question)
                .system("act like expert in blogs writing")
                .call()
                .entity(new ParameterizedTypeReference<List<Blog>>() {
                });

        return  blogs;
    }

}
