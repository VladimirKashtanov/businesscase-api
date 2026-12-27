package org.vladimir.businesscaseapi.shared.model;

/**
 * Describes all reply analysis states.
 */
public enum AnalysisStatus {

  /**
   * Reply analysis is in progress
   */
  IN_PROGRESS,

  /**
   * Reply analysis completed successfully
   */
  COMPLETED_SUCCESSFULLY,

  /**
   * Reply analysis failed
   */
  FAILED
}