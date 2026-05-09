package com.focusflow.todoapi.domain.enums;

import lombok.Getter;

// Paleta de cores da app. Pensada pra ajudar foco visual no TDAH.
@Getter
public enum TaskColor {

    RED("#EF4444", "URGÊNCIA",
            "Use para o que não pode esperar. Acionamento rápido e visualmente dominante."),

    ORANGE("#F97316", "ALERTA",
            "Use para coisas com prazo próximo, mas que ainda têm folga. Evita o estresse do vermelho."),

    YELLOW("#EAB308", "ATENÇÃO",
            "Use para tarefas que pedem foco mas não são críticas. Sinaliza 'não esqueça'."),

    GREEN("#22C55E", "CONCLUÍDO",
            "Use para celebrar progresso. Reforço positivo visual ao marcar tarefas como feitas."),

    BLUE("#3B82F6", "ESTUDO",
            "Use para tarefas de aprendizado e leitura. Cor que reduz ansiedade e favorece concentração."),

    PURPLE("#A855F7", "IDEIAS",
            "Use para projetos criativos e brainstorms. Espaço mental para o que ainda está se formando."),

    PINK("#EC4899", "PESSOAL",
            "Use para autocuidado, hobbies e relacionamentos. Separa vida pessoal do trabalho."),

    GRAY("#6B7280", "BACKLOG",
            "Use para o que está adiado ou esperando contexto. Reduz o ruído visual sem deletar.");

    private final String hex;
    private final String label;
    private final String purpose;

    TaskColor(String hex, String label, String purpose) {
        this.hex = hex;
        this.label = label;
        this.purpose = purpose;
    }
}
