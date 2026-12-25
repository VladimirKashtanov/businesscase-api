package org.vladimir.businesscaseapi.shared.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ContentFilteredException;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.ai.retry.TransientAiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.vladimir.businesscaseapi.shared.exception.AiServiceUnavailableException;
import org.vladimir.businesscaseapi.shared.exception.AiValidationException;

@Slf4j
@Service
public class AiGateway {

    private final ChatClient chatClient;

    @Autowired
    public AiGateway(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public <T> T sendPrompt(
            String prompt,
            String promptName,
            Class<T> responseType
    ) {
        try {
            T response = chatClient.prompt()
                    .user(prompt)
                    .call()
                    .entity(responseType);

            log.info(
                    "Ai-service responded successfully: promptName={}",
                    promptName);

            return response;
        } catch (TransientAiException | ResourceAccessException e) {
            throw new AiServiceUnavailableException(
                    "AI-service is currently unavailable. Please try again later",
                    e);
        } catch (NonTransientAiException e) {
            throw new AiServiceUnavailableException(
                    "AI-service configuration error.",
                    e);
        } catch (ContentFilteredException e) {
            throw new AiValidationException(
                    "AI-service refused to generate a response.",
                    e);
        }
    }
}
