package org.vladimir.businesscaseapi.casegeneration.mapper;

import org.springframework.stereotype.Component;
import org.vladimir.businesscaseapi.casegeneration.dto.ai.v1.AiCaseResponse;
import org.vladimir.businesscaseapi.casegeneration.dto.api.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.casegeneration.model.BusinessCaseEntity;

@Component
public class BusinessCaseMapper {

    public CaseGenerationResponse toDto(BusinessCaseEntity entity) {
        return new CaseGenerationResponse(
                entity.getRef(),
                entity.getCreatedAt().toString()
        );
    }

    public BusinessCaseEntity toEntity(
            AiCaseResponse response,
            String caseRef
    ) {
        return BusinessCaseEntity.builder()
                .ref(caseRef)
                .sender(response.sender())
                .subject(response.subject())
                .context(response.context())
                .letter(response.letter())
                .task(response.task())
                .build();
    }
}
