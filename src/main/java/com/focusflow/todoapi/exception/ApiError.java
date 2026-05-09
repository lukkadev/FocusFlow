package com.focusflow.todoapi.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.OffsetDateTime;
import java.util.List;

// Formato padrão de erro da API.
@Schema(description = "Resposta padronizada de erro da API")
public record ApiError(

        @Schema(example = "2026-05-08T14:32:11Z")
        OffsetDateTime timestamp,

        @Schema(example = "404")
        int status,

        @Schema(example = "Not Found")
        String error,

        @Schema(example = "Tarefa não encontrada com id=99")
        String message,

        @Schema(example = "/api/v1/tasks/99")
        String path,

        @Schema(description = "Detalhes de validação por campo, quando aplicável")
        List<FieldError> fieldErrors
) {

    @Schema(description = "Erro específico de um campo do payload")
    public record FieldError(
            @Schema(example = "title") String field,
            @Schema(example = "title é obrigatório") String message
    ) {
    }
}
