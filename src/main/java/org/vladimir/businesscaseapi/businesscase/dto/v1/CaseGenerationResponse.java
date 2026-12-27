package org.vladimir.businesscaseapi.businesscase.dto.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * Describes a response DTO-object. Contains information of created business case.
 *
 * @param caseRef unique number of business case
 * @param createdAt business case creation date
 */
@Schema(description = "Contains information of created business case.")
public record CaseGenerationResponse(

    @Schema(description = "unique number of business case")
    Long caseRef,

    @Schema(description = "business case creation date")
    LocalDateTime createdAt
) {}