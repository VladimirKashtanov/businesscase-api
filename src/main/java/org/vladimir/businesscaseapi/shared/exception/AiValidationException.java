package org.vladimir.businesscaseapi.shared.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_GATEWAY)
public class AiValidationException extends RuntimeException {
    public AiValidationException(String message) {
        super(message);
    }
}
