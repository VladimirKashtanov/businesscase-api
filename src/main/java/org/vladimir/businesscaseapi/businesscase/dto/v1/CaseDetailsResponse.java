package org.vladimir.businesscaseapi.businesscase.dto.v1;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Describes a response DTO-object. Contains detailed information of business case.
 *
 * @param caseRef unique number of business case
 * @param sender user sending an e-mail with task
 * @param subject e-mail subject line
 * @param context e-mail situation context
 * @param letter e-mail body text
 * @param task a task that requires an answer
 * @param hasCompletedAnalysis true if business case has completed analysis
 * @param createdAt business case creation date
 */
@Schema(description = "Contains detailed information of business case.")
public record CaseDetailsResponse(

    @Schema(description = "unique number of business case")
    String caseRef,

    @Schema(description = "user sending an e-mail with task")
    String sender,

    @Schema(description = "e-mail subject line")
    String subject,

    @Schema(description = "e-mail situation context")
    String context,

    @Schema(description = "e-mail body text")
    String letter,

    @Schema(description = "a task that requires an answer")
    String task,

    @Schema(description = "true if business case has completed analysis")
    Boolean hasCompletedAnalysis,

    @Schema(description = "business case creation date")
    LocalDateTime createdAt
) {}