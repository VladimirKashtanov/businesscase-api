package org.vladimir.businesscaseapi.shared.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
public class PromptLoader {

    public String loadPrompt(Resource resource) {
        try {
            var response = new String(
                    resource.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            log.info(
                    "Prompt loaded successfully: promptName={}",
                    resource.getFilename());

            return response;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Prompt file does not exist.",
                    e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load prompt",
                    e);
        }
    }
}
