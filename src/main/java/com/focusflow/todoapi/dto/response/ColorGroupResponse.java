package com.focusflow.todoapi.dto.response;

import com.focusflow.todoapi.domain.enums.TaskColor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

// Tarefas agrupadas por cor (pra kanban).
@Schema(description = "Grupo de tarefas que compartilham a mesma cor")
public record ColorGroupResponse(

        @Schema(example = "RED")
        TaskColor color,

        @Schema(example = "#EF4444")
        String hex,

        @Schema(example = "URGÊNCIA")
        String label,

        @Schema(example = "Use para o que não pode esperar...")
        String purpose,

        @Schema(example = "5")
        int count,

        List<TaskResponse> tasks
) {
}
