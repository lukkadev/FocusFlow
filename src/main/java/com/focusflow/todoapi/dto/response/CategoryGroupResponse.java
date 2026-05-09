package com.focusflow.todoapi.dto.response;

import com.focusflow.todoapi.domain.enums.Category;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

// Tarefas agrupadas por categoria.
@Schema(description = "Grupo de tarefas que compartilham a mesma categoria")
public record CategoryGroupResponse(

        @Schema(example = "WORK")
        Category category,

        @Schema(example = "Trabalho")
        String label,

        @Schema(example = "12")
        int count,

        List<TaskResponse> tasks
) {
}
