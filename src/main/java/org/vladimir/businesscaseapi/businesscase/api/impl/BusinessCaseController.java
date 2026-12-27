package org.vladimir.businesscaseapi.businesscase.api.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.vladimir.businesscaseapi.businesscase.api.BusinessCaseApi;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.service.impl.BusinessCaseServiceImpl;

@Slf4j
@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class BusinessCaseController implements BusinessCaseApi {

  private final BusinessCaseServiceImpl businessCaseService;

  @Override
  @PostMapping(value = "/", version = "1")
  public CaseGenerationResponse generateBusinessCaseV1() {

    log.info("Received request to generate new business case");
    return businessCaseService.generateCase();
  }

  @Override
  @GetMapping(value = "/{caseRef}", version = "1")
  public CaseDetailsResponse getBusinessCaseDetailsV1(
      @PathVariable("caseRef") Long caseRef
  ) {
    log.info("Received request to get details for business case: caseRef={}", caseRef);
    return businessCaseService.getCaseDetails(caseRef);
  }
}