package com.focusflow.todoapi.dto.response;

import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.OffsetDateTime;

// Tarefa que volta pro cliente. Já manda o hex pronto.
@Schema(description = "Tarefa serializada para o cliente")
public record TaskResponse(

        @Schema(example = "42")
        Long id,

        @Schema(example = "Revisar PR do João")
        String title,

        @Schema(example = "Verificar lógica de paginação e cobertura de testes")
        String description,

        @Schema(example = "false")
        boolean completed,

        @Schema(example = "HIGH")
        Priority priority,

        @Schema(example = "RED")
        TaskColor color,

        @Schema(example = "#EF4444", description = "Hex da cor pronto pro front")
        String colorHex,

        @Schema(example = "WORK")
        Category category,

        @Schema(example = "2026-05-08T14:32:11Z")
        OffsetDateTime createdAt,

        @Schema(example = "2026-05-08T15:01:42Z")
        OffsetDateTime updatedAt
) {
}
