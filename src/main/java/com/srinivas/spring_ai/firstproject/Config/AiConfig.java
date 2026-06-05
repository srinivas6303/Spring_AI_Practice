package com.srinivas.spring_ai.firstproject.Config;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean("openAiClient")
    public ChatClient openAiClient(OpenAiChatModel openAiChatModel){
        return ChatClient.builder(openAiChatModel).build();
    }

    @Bean("mistralAiClient")
    public ChatClient mistralAiClient(MistralAiChatModel mistralAiChatModel){
        return ChatClient.builder(mistralAiChatModel).build();
    }

}
