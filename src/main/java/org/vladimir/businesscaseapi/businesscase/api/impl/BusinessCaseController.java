package org.vladimir.businesscaseapi.businesscase.api.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.async.WebAsyncTask;
import org.vladimir.businesscaseapi.businesscase.api.BusinessCaseApi;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.service.impl.BusinessCaseServiceImpl;
import org.vladimir.businesscaseapi.shared.exception.AiRequestTimeoutException;

@Slf4j
@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class BusinessCaseController implements BusinessCaseApi {

  private final BusinessCaseServiceImpl businessCaseService;

  @Override
  @PostMapping(value = "/", version = "1")
  public WebAsyncTask<CaseGenerationResponse> generateBusinessCaseV1() {
    log.info("Received request to generate new business case");

    final long CASE_GENERATION_TIMEOUT = 12_000L;
    var task = new WebAsyncTask<>(
        CASE_GENERATION_TIMEOUT,
        businessCaseService::generateCase
    );
    task.onTimeout(() -> {
      throw new AiRequestTimeoutException(
          "Business case generation timed out. Please try again later");
    });

    return task;
  }

  @Override
  @GetMapping(value = "/{caseRef}", version = "1")
  public CaseDetailsResponse getBusinessCaseDetailsV1(
          @PathVariable("caseRef") String caseRef
  ) {
      log.info("Received request to get details for business case: caseRef={}", caseRef);
      return businessCaseService.getCaseDetails(caseRef);
  }
}
