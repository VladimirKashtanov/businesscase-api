package org.vladimir.businesscaseapi.businesscase.service;

import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.vladimir.businesscaseapi.businesscase.dto.v1.AiCaseResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.mapper.BusinessCaseMapper;
import org.vladimir.businesscaseapi.businesscase.model.BusinessCaseEntity;
import org.vladimir.businesscaseapi.businesscase.repository.BusinessCaseRepository;
import org.vladimir.businesscaseapi.shared.exception.AiValidationException;
import org.vladimir.businesscaseapi.shared.service.AiGateway;
import org.vladimir.businesscaseapi.shared.service.PromptLoader;
import org.vladimir.businesscaseapi.shared.service.RefGenerator;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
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

        // Ai-handling: Prompt -> AiResponse-DTO
        String prompt = promptLoader.loadPrompt(caseGenerationResource);
        AiCaseResponse aiResponse = aiGateway.sendPrompt(
                prompt,
                caseGenerationResource.getFilename(),
                AiCaseResponse.class);

        // Validation: AiResponse-DTO
        Set<ConstraintViolation<AiCaseResponse>> violations =
                validator.validate(aiResponse);
        if (!violations.isEmpty()) {
            throw new AiValidationException(
                    "Incorrect data from AI-service. Please try again later.",
                    new RuntimeException(buildValidationErrorMsg(violations)));
        }

        // Mapping: AiResponse-DTO -> Entity
        // Saving: Entity
        String caseRef = refGenerator.generateCaseRef();
        BusinessCaseEntity entity = caseMapper.toEntity(aiResponse, caseRef);
        caseRepository.save(entity);

        log.info("Business case entity successfully generated: id={}", entity.getId());

        // Entity -> Response-DTO
        return caseMapper.toDto(entity);
    }

    private String buildValidationErrorMsg(
            Set<ConstraintViolation<AiCaseResponse>> violations
    ) {
        return violations.stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining("; "));
    }
}
