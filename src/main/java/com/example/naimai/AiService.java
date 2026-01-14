package com.example.naimai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiService {
   private final ChatClient chatClient;


    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String message(String prompt){
        return chatClient.prompt().user(prompt).call().content();
    }
}
