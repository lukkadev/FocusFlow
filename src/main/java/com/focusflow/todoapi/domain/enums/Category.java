package com.focusflow.todoapi.domain.enums;

import lombok.Getter;

// Categorias amplas, pra não dar trabalho de escolher.
@Getter
public enum Category {

    WORK("Trabalho", "Compromissos profissionais e entregas."),
    STUDY("Estudo", "Cursos, leituras e aprendizado."),
    PERSONAL("Pessoal", "Vida pessoal, autocuidado e rotina."),
    HEALTH("Saúde", "Consultas, exercícios, sono."),
    IDEAS("Ideias", "Projetos criativos e brainstorms."),
    HOME("Casa", "Organização doméstica e tarefas de casa."),
    FINANCE("Finanças", "Contas, investimentos, planejamento."),
    OTHER("Outros", "Tudo que não se encaixa em outra categoria.");

    private final String label;
    private final String description;

    Category(String label, String description) {
        this.label = label;
        this.description = description;
    }
}
