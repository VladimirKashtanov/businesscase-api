package org.vladimir.businesscaseapi.shared.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
public class PromptLoader {

    public String loadPrompt(Resource resource) {
        try {
            return new String (
                    resource.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );
        }
        catch (IOException e) {
            log.error("Не удалось прочитать файл промпта", e);
            throw new RuntimeException("Внутренняя ошибка: не удалось загрузить промпт", e);
        }
    }
}
