package org.vladimir.businesscaseapi.casegeneration.dto.ai.v1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AiCaseResponse(

        @NotBlank(message = "Отправитель письма не может быть пустым")
        @Size(max = 50, message = "Имя отправителя письма слишком длинное")
        String sender,

        @NotBlank(message = "Тема письма не может быть пустой")
        @Size(max = 80, message = "Тема письма слишком длинная")
        String subject,

        @NotBlank(message = "Контекст письма не может быть пустым")
        @Size(max = 270, message = "Контекст письма слишком длинный")
        String context,

        @NotBlank(message = "Текст письма не может быть пустым")
        @Size(max = 650, message = "Текст письма слишком большой")
        String letter,

        @NotBlank(message = "Текст задания письма не может быть пустым")
        @Size(max = 250, message = "Текст задания письма слишком большой")
        String task
) {}
