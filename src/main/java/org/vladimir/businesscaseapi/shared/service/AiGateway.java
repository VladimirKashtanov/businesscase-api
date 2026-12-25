package org.vladimir.businesscaseapi.shared.service;

public interface AiGateway {

  /**
   * Send prompt to external Ai-service and received result.
   *
   * @param prompt prompt string
   * @param promptName prompt name
   * @param responseType type of response structure
   * @return answer of type T from external Ai-service
   * @param <T> type of answer from external Ai-service
   */
  <T> T sendPrompt(String prompt, String promptName, Class<T> responseType);
}