package com.srinivas.spring_ai.firstproject.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.ai.mistralai.MistralAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean("MistralClient")
    public ChatClient mistralClient(MistralAiChatModel mistralAiChatModel){
        return ChatClient.builder(mistralAiChatModel)
                .defaultOptions(MistralAiChatOptions.builder()
                        .temperature(0.7)
                        .maxTokens(200))
                .build();
    }
}
