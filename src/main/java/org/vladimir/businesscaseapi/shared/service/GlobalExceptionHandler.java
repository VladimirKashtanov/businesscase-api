package org.vladimir.businesscaseapi.shared.service;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.vladimir.businesscaseapi.shared.exception.AiServiceUnavailableException;
import org.vladimir.businesscaseapi.shared.exception.AiValidationException;

import java.net.URI;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleInternalError(
            Exception ex,
            HttpServletRequest request
    ) {
        log.error("Unexpected internal error: {}", ex.getMessage(), ex);

        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        pd.setTitle("Unexpected internal error");
        pd.setInstance(URI.create(request.getRequestURI()));
        pd.setDetail("Unexpected internal error. Please try again later.");
        pd.setType(URI.create("urn:problem:business-case-api:internal-error"));

        return pd;
    }

    @ExceptionHandler(AiValidationException.class)
    public ProblemDetail handleAiValidationError(
            AiValidationException ex,
            HttpServletRequest request
    ) {
        log.warn("Ai-service validation error: {}", ex.getMessage(), ex);

        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);
        pd.setDetail(ex.getMessage());
        pd.setTitle("Ai-service validation error");
        pd.setInstance(URI.create(request.getRequestURI()));
        pd.setType(URI.create("urn:problem:business-case-api:ai-validation-error"));

        return pd;
    }

    @ExceptionHandler(AiServiceUnavailableException.class)
    public ProblemDetail handleAiUnavailableException(
            AiValidationException ex,
            HttpServletRequest request
    ) {
        log.warn("Ai-service unavailable error: {}", ex.getMessage(), ex);

        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);
        pd.setDetail(ex.getMessage());
        pd.setTitle("Ai-service unavailable error");
        pd.setInstance(URI.create(request.getRequestURI()));
        pd.setType(URI.create("urn:problem:business-case-api:ai-unavailable-error"));

        return pd;
    }
}
