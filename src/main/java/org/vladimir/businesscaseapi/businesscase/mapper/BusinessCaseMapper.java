package org.vladimir.businesscaseapi.businesscase.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.vladimir.businesscaseapi.businesscase.dto.v1.AiCaseResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.model.BusinessCaseEntity;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface BusinessCaseMapper {

    @Mapping(target = "caseRef", source = "ref")
    CaseGenerationResponse toDto(BusinessCaseEntity entity);

    @Mapping(target = "caseRef", source = "entity.ref")
    @Mapping(target = "hasCompletedAnalysis", source = "hasCompletedAnalysis")
    CaseDetailsResponse toDto(BusinessCaseEntity entity, boolean hasCompletedAnalysis);

    @Mapping(target = "ref", source = "caseRef")
    BusinessCaseEntity toEntity(
            AiCaseResponse response,
            String caseRef
    );
}
