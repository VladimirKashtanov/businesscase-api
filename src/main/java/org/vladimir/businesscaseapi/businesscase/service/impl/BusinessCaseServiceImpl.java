package org.vladimir.businesscaseapi.businesscase.service.impl;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vladimir.businesscaseapi.businesscase.dto.v1.AiCaseResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.mapper.BusinessCaseMapper;
import org.vladimir.businesscaseapi.businesscase.model.BusinessCaseEntity;
import org.vladimir.businesscaseapi.businesscase.repository.BusinessCaseRepository;
import org.vladimir.businesscaseapi.businesscase.repository.UserAnswerRepository;
import org.vladimir.businesscaseapi.businesscase.service.BusinessCaseService;
import org.vladimir.businesscaseapi.shared.exception.AiValidationException;
import org.vladimir.businesscaseapi.shared.service.AiGateway;
import org.vladimir.businesscaseapi.shared.service.PromptLoader;
import org.vladimir.businesscaseapi.shared.service.impl.RefGenerator;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class BusinessCaseServiceImpl implements BusinessCaseService {

  private final AiGateway aiGateway;
  private final Validator validator;
  private final RefGenerator refGenerator;
  private final BusinessCaseMapper caseMapper;
  private final BusinessCaseRepository caseRepository;
  private final UserAnswerRepository userAnswerRepository;
  private final PromptLoader promptLoader;

  @Value("classpath:prompts/case-generation.txt")
  private Resource caseGenerationResource;

  /**
   * {@inheritDoc}
   *
   * @throws AiValidationException if answer from ai-service is incorrect
   */
  @Override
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
            buildValidationErrorMsg(violations));
    }

    // Mapping: AiResponse-DTO -> Entity. Saving
    String caseRef = refGenerator.generateCaseRef();
    BusinessCaseEntity entity = caseMapper.toEntity(aiResponse, caseRef);
    caseRepository.save(entity);

    log.info("Business case entity successfully generated: caseRef={}", entity.getRef());
    return caseMapper.toDto(entity);
  }

  /**
   * {@inheritDoc}
   *
   * @throws EntityNotFoundException if business case with caseRef not found
   */
  @Override
  @Transactional(readOnly = true)
  public CaseDetailsResponse getCaseDetails(String caseRef) {

    BusinessCaseEntity entity = caseRepository.findByRef(caseRef)
        .orElseThrow(() -> new EntityNotFoundException(
            String.format("Business case with ref=%s not found", caseRef)));

    boolean hasCompletedAnalysis = userAnswerRepository.existsCompletedAnswerByCaseRef(caseRef);

    log.info("Business case details successfully received: ref={}", entity.getRef());
    return caseMapper.toDto(entity, hasCompletedAnalysis);
  }

  private List<String> buildValidationErrorMsg(Set<ConstraintViolation<AiCaseResponse>> violations) {

    return violations.stream()
        .map(v -> v.getPropertyPath() + ": " + v.getMessage())
        .toList();
  }
}
