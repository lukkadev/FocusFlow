package com.focusflow.todoapi.domain.enums;

import lombok.Getter;

// Prioridade da tarefa. Peso maior = mais urgente.
@Getter
public enum Priority {

    LOW(1, "Baixa", "Pode esperar — sem impacto imediato."),
    MEDIUM(2, "Média", "Importante, mas não bloqueante."),
    HIGH(3, "Alta", "Precisa de atenção no curto prazo."),
    URGENT(4, "Urgente", "Bloqueia outras coisas — fazer agora.");

    private final int weight;
    private final String label;
    private final String description;

    Priority(int weight, String label, String description) {
        this.weight = weight;
        this.label = label;
        this.description = description;
    }
}
