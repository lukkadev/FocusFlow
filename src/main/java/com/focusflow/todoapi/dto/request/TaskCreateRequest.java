package com.focusflow.todoapi.dto.request;

import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Body pra criar tarefa.
@Schema(description = "Payload de criação de uma nova tarefa")
public record TaskCreateRequest(

        @Schema(example = "Revisar PR do João", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "title é obrigatório")
        @Size(max = 120, message = "title deve ter no máximo 120 caracteres")
        String title,

        @Schema(example = "Verificar lógica de paginação e cobertura de testes")
        @Size(max = 1000, message = "description deve ter no máximo 1000 caracteres")
        String description,

        @Schema(example = "HIGH", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "priority é obrigatório")
        Priority priority,

        @Schema(example = "RED", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "color é obrigatório")
        TaskColor color,

        @Schema(example = "WORK", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "category é obrigatório")
        Category category
) {
}
