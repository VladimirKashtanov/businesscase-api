package org.vladimir.businesscaseapi.shared.exception;

public class AiValidationException
        extends RuntimeException
{
    public AiValidationException(String message){
        super(message);
    }

    public AiValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
