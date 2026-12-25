package org.vladimir.businesscaseapi.businesscase.dto.v1;

public record CaseDetailsResponse(
        String caseRef,
        String sender,
        String subject,
        String context,
        String letter,
        String task,
        Boolean hasCompletedAnalysis,
        String createdAt
) {
}
