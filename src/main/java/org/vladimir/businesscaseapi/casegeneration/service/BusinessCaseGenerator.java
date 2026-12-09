package org.vladimir.businesscaseapi.casegeneration.service;

import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.vladimir.businesscaseapi.casegeneration.dto.ai.v1.AiCaseResponse;
import org.vladimir.businesscaseapi.casegeneration.dto.api.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.casegeneration.mapper.BusinessCaseMapper;
import org.vladimir.businesscaseapi.casegeneration.model.BusinessCaseEntity;
import org.vladimir.businesscaseapi.casegeneration.repository.BusinessCaseRepository;
import org.vladimir.businesscaseapi.shared.exception.AiValidationException;
import org.vladimir.businesscaseapi.shared.service.AiGateway;
import org.vladimir.businesscaseapi.shared.service.PromptLoader;
import org.vladimir.businesscaseapi.shared.service.RefGenerator;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class BusinessCaseGenerator {

    private final AiGateway aiGateway;
    private final Validator validator;
    private final RefGenerator refGenerator;
    private final BusinessCaseMapper caseMapper;
    private final BusinessCaseRepository caseRepository;
    private final PromptLoader promptLoader;

    @Value("classpath:prompts/case-generation.txt")
    private Resource caseGenerationResource;

    @Transactional
    public CaseGenerationResponse generateCase() {

        // Отправка запроса и получение ответа от ИИ-сервиса
        String prompt = promptLoader.loadPrompt(caseGenerationResource);
        AiCaseResponse aiResponse = aiGateway.sendPrompt(
                prompt, AiCaseResponse.class);

        // Валидация ответа от ИИ-сервиса
        Set<ConstraintViolation<AiCaseResponse>> violations =
                validator.validate(aiResponse);
        if (!violations.isEmpty()) {
            throw new AiValidationException("Невалидный ответ от ИИ-сервиса: " + violations);
        }

        // Сборка и сохранение сущности в БД
        String caseRef = refGenerator.generateCaseRef();
        BusinessCaseEntity entity = caseMapper.toEntity(
                aiResponse, caseRef
        );
        caseRepository.save(entity);

        // Маппинг в DTO ответа
        return caseMapper.toDto(entity);
    }
}
