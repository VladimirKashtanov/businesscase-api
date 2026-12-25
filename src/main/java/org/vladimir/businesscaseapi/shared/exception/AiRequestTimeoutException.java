package org.vladimir.businesscaseapi.shared.exception;

public class AiRequestTimeoutException extends RuntimeException {

  public AiRequestTimeoutException(String message) {
    super(message);
  }
}
