package com.focusflow.todoapi.dto.request;

import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

// Update parcial: manda só o que mudou.
@Schema(description = "Payload de atualização parcial — envie apenas os campos que deseja alterar")
public record TaskUpdateRequest(

        @Schema(example = "Revisar PR do João — urgente")
        @Size(max = 120, message = "title deve ter no máximo 120 caracteres")
        String title,

        @Schema(example = "Verificar lógica de paginação, cobertura e logs")
        @Size(max = 1000, message = "description deve ter no máximo 1000 caracteres")
        String description,

        @Schema(example = "URGENT")
        Priority priority,

        @Schema(example = "ORANGE")
        TaskColor color,

        @Schema(example = "WORK")
        Category category,

        @Schema(example = "false")
        Boolean completed
) {
}
