package org.vladimir.businesscaseapi.businesscase.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.async.WebAsyncTask;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;

@Tag(
    name = "Business Case management",
    description = "Contains operations with business case: creating, showing details"
)
@RequestMapping("/api/cases")
public interface BusinessCaseApi {

  @Operation(
      summary = "Business case generation",
      description = "Generates new business case and returns generated result"
  )
  @ApiResponses(value = {
      @ApiResponse(
          responseCode = "201",
          description = "Business case generated successfully",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = CaseGenerationResponse.class)
      )),
      @ApiResponse(
          responseCode = "500",
          description = "Internal server error",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
      )),
      @ApiResponse(
          responseCode = "502",
          description = "Ai-service validation error",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
      )),
      @ApiResponse(
          responseCode = "502",
          description = "Ai-service unavailable",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
      )),
      @ApiResponse(
          responseCode = "504",
          description = "Ai-request timed out",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
  ))})
  @PostMapping(value = "/", version = "1")
  @ResponseStatus(HttpStatus.CREATED)
  WebAsyncTask<CaseGenerationResponse> generateBusinessCaseV1();

  @Operation(
      summary = "Business case detailed information",
      description = "Returns detailed information of business case"
  )
  @ApiResponses(value = {
      @ApiResponse(
          responseCode = "200",
          description = "Received detailed information of business case",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = CaseDetailsResponse.class)
      )),
      @ApiResponse(
          responseCode = "500",
          description = "Internal server error",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
      )),
      @ApiResponse(
          responseCode = "404",
          description = "Business case not found",
          content = @Content(
              mediaType = "application/problem+json",
              schema = @Schema(implementation = ProblemDetail.class)
  ))})
  @GetMapping(value = "/{caseRef}", version = "1")
  @ResponseStatus(HttpStatus.OK)
  CaseDetailsResponse getBusinessCaseDetailsV1(
          @PathVariable("caseRef") String caseRef
  );
}
