package org.vladimir.businesscaseapi.shared.exception;

import lombok.Getter;
import java.util.List;

@Getter
public class AiValidationException extends RuntimeException {

  private final List<String> details;

  public AiValidationException(String message, List<String> details) {
    super(message);
    this.details = details;
  }

  public AiValidationException(String message, Throwable cause) {
    super(message, cause);
    this.details = null;
  }
}
