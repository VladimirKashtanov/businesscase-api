package org.vladimir.businesscaseapi.businesscase.dto.v1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Describes a DTO-object received from an Ai-service.
 * Contains an information of new business case.
 *
 * @param sender user sending an e-mail with task
 * @param subject e-mail subject line
 * @param context e-mail situation context
 * @param letter e-mail body text
 * @param task a task that requires an answer
 */
public record AiCaseResponse(

    @NotBlank(message = "Sender can not be empty")
    @Size(max = 50, message = "Size of sender is too long")
    String sender,

    @NotBlank(message = "Subject can not be empty")
    @Size(max = 80, message = "Size of subject is too long")
    String subject,

    @NotBlank(message = "Context can not be empty")
    @Size(max = 270, message = "Size of context is too long")
    String context,

    @NotBlank(message = "Letter can not be empty")
    @Size(max = 650, message = "Size of letter is too long")
    String letter,

    @NotBlank(message = "Task can not be empty")
    @Size(max = 250, message = "Size of task is too long")
    String task
) {}