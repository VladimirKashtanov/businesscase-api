package org.vladimir.businesscaseapi.shared.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiGateway {

    private final ChatClient chatClient;

    @Autowired
    public AiGateway(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public <T> T sendPrompt(
            String prompt,
            Class<T> responseType
    ) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(responseType);
    }
}
