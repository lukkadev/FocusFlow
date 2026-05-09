package com.focusflow.todoapi.dto.response;

import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;

// Resumo geral das tarefas.
@Schema(description = "Estatísticas agregadas das tarefas")
public record TaskStatsResponse(

        @Schema(example = "127") long total,
        @Schema(example = "84")  long completed,
        @Schema(example = "43")  long pending,

        @Schema(example = "66.1", description = "% concluído (0-100)")
        double completionRate,

        @Schema(description = "Contagem de tarefas por prioridade")
        Map<Priority, Long> byPriority,

        @Schema(description = "Contagem de tarefas por cor")
        Map<TaskColor, Long> byColor,

        @Schema(description = "Contagem de tarefas por categoria")
        Map<Category, Long> byCategory
) {
}
