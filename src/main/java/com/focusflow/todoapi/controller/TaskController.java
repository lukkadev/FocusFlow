package com.focusflow.todoapi.controller;

import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import com.focusflow.todoapi.dto.request.TaskCreateRequest;
import com.focusflow.todoapi.dto.request.TaskUpdateRequest;
import com.focusflow.todoapi.dto.response.CategoryGroupResponse;
import com.focusflow.todoapi.dto.response.ColorGroupResponse;
import com.focusflow.todoapi.dto.response.PageResponse;
import com.focusflow.todoapi.dto.response.TaskResponse;
import com.focusflow.todoapi.dto.response.TaskStatsResponse;
import com.focusflow.todoapi.exception.ApiError;
import com.focusflow.todoapi.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

// Endpoints REST das tarefas.
@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Operações de criação, leitura, atualização e exclusão de tarefas")
public class TaskController {

    private final TaskService service;

    @Operation(summary = "Cria uma nova tarefa")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Tarefa criada"),
            @ApiResponse(responseCode = "400", description = "Payload inválido",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskCreateRequest request) {
        TaskResponse created = service.create(request);
        URI location = UriComponentsBuilder.fromPath("/api/v1/tasks/{id}")
                .buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Lista todas as tarefas com paginação e ordenação",
            description = """
                    Suporta ordenação via parâmetro `sort=campo,direcao`.
                    Exemplo: `?sort=priority,desc&sort=createdAt,desc`.
                    Por padrão, ordena por prioridade (peso) decrescente e mais recentes primeiro.
                    """)
    @GetMapping
    public ResponseEntity<PageResponse<TaskResponse>> findAll(
            @ParameterObject
            @PageableDefault(size = 20, sort = {"priority", "createdAt"},
                    direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @Operation(summary = "Busca uma tarefa pelo ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa encontrada"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(
            @Parameter(description = "ID da tarefa", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @Operation(summary = "Atualiza parcialmente uma tarefa",
            description = "Apenas os campos enviados são alterados — comportamento PATCH.")
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable Long id,
                                               @Valid @RequestBody TaskUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @Operation(summary = "Marca a tarefa como concluída",
            description = "Operação idempotente — chamar várias vezes tem o mesmo efeito.")
    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> complete(@PathVariable Long id) {
        return ResponseEntity.ok(service.complete(id));
    }

    @Operation(summary = "Exclui uma tarefa")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tarefa excluída"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(summary = "Filtra tarefas por status (concluídas ou pendentes)")
    @GetMapping("/status")
    public ResponseEntity<PageResponse<TaskResponse>> findByStatus(
            @Parameter(description = "true = concluídas, false = pendentes", example = "false")
            @RequestParam boolean completed,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(service.findByCompleted(completed, pageable));
    }

    @Operation(summary = "Filtra tarefas por prioridade")
    @GetMapping("/priority/{priority}")
    public ResponseEntity<PageResponse<TaskResponse>> findByPriority(
            @PathVariable Priority priority,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(service.findByPriority(priority, pageable));
    }

    @Operation(summary = "Filtra tarefas por cor")
    @GetMapping("/color/{color}")
    public ResponseEntity<PageResponse<TaskResponse>> findByColor(
            @PathVariable TaskColor color,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(service.findByColor(color, pageable));
    }

    @Operation(summary = "Filtra tarefas por categoria")
    @GetMapping("/category/{category}")
    public ResponseEntity<PageResponse<TaskResponse>> findByCategory(
            @PathVariable Category category,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(service.findByCategory(category, pageable));
    }

    @Operation(summary = "Busca tarefas por palavra-chave",
            description = "Busca case-insensitive em título e descrição.")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<TaskResponse>> search(
            @Parameter(description = "Palavra-chave", example = "revisar")
            @RequestParam String q,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(service.search(q, pageable));
    }

    @Operation(summary = "Estatísticas agregadas das tarefas",
            description = "Totais, taxa de conclusão e distribuição por prioridade, cor e categoria.")
    @GetMapping("/stats")
    public ResponseEntity<TaskStatsResponse> stats() {
        return ResponseEntity.ok(service.stats());
    }

    @Operation(summary = "Tarefas agrupadas por cor — pronto para kanban visual",
            description = """
                    Retorna todas as cores com suas tarefas, ordenadas por
                    prioridade (peso) decrescente. Inclui metadados visuais
                    (hex, label, propósito) para que o frontend renderize
                    sem manter mapeamento próprio.
                    """)
    @GetMapping("/groups/color")
    public ResponseEntity<List<ColorGroupResponse>> groupByColor() {
        return ResponseEntity.ok(service.groupByColor());
    }

    @Operation(summary = "Tarefas agrupadas por categoria")
    @GetMapping("/groups/category")
    public ResponseEntity<List<CategoryGroupResponse>> groupByCategory() {
        return ResponseEntity.ok(service.groupByCategory());
    }
}
