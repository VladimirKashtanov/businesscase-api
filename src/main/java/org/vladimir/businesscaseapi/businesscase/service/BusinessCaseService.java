package org.vladimir.businesscaseapi.businesscase.service;

import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseDetailsResponse;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;

public interface BusinessCaseService {

  /**
   * Generate new business case.
   *
   * @return business case information
   */
  CaseGenerationResponse generateCase();

  /**
   * Returns business case detailed information by caseRef.
   *
   * @param caseRef business case ref
   * @return business case detailed information
   */
  CaseDetailsResponse getCaseDetails(String caseRef);
}
