package org.vladimir.businesscaseapi.shared.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleInternalError(
            Exception ex,
            HttpServletRequest request
    ) {
        log.error("Unexpected internal error: {}", ex.getMessage(), ex);

        return buildProblemDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected internal error",
                "Unexpected internal error. Please try again later.",
                "internal-error",
                request
        );
    }

    @ExceptionHandler(AiValidationException.class)
    public ProblemDetail handleAiValidation(
            AiValidationException ex,
            HttpServletRequest request
    ) {
        log.warn("Ai-service validation error: {}", ex.getMessage(), ex);

        return buildProblemDetail(
                ex.getMessage(),
                request,
                ex.getDetails()
        );
    }

    @ExceptionHandler(AiServiceUnavailableException.class)
    public ProblemDetail handleAiUnavailable(
            AiValidationException ex,
            HttpServletRequest request
    ) {
        log.warn("Ai-service unavailable: {}", ex.getMessage(), ex);

        return buildProblemDetail(
                HttpStatus.BAD_GATEWAY,
                "Ai-service unavailable",
                ex.getMessage(),
                "ai-unavailable",
                request
        );
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ProblemDetail handleEntityNotFound(
            EntityNotFoundException ex,
            HttpServletRequest request
    ) {
        log.warn("Entity not found: {}", ex.getMessage(), ex);

        return buildProblemDetail(
                HttpStatus.NOT_FOUND,
                "Entity not found",
                ex.getMessage(),
                "entity-not-found",
                request
        );
    }

    @ExceptionHandler(AiRequestTimeoutException.class)
    public ProblemDetail handleAsyncTimeout(
            AiRequestTimeoutException ex,
            HttpServletRequest request
    ) {
        log.warn("Ai-request timed out: {}", ex.getMessage(), ex);
        return buildProblemDetail(
                HttpStatus.GATEWAY_TIMEOUT,
                "Ai-request timeout",
                ex.getMessage(),
                "ai-request-timeout",
                request
        );
    }

    private ProblemDetail buildProblemDetail(
            HttpStatus status,
            String title,
            String detail,
            String typeSuffix,
            HttpServletRequest request
    ) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                status, detail);
        pd.setTitle(title);
        pd.setType(URI.create("urn:problem:business-case-api:" + typeSuffix));
        if (request != null) {
            pd.setInstance(URI.create(request.getRequestURI()));
        }

        return pd;
    }

    private ProblemDetail buildProblemDetail(
            String detail,
            HttpServletRequest request,
            List<String> details
    ) {
      ProblemDetail pd = buildProblemDetail(
          HttpStatus.BAD_GATEWAY,
          "Ai-service validation error",
          detail,
          "ai-validation-error",
          request);
      pd.setProperty("details", details);
      return pd;
    }
}
