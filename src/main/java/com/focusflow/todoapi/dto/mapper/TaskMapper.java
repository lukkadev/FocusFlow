package com.focusflow.todoapi.dto.mapper;

import com.focusflow.todoapi.domain.entity.Task;
import com.focusflow.todoapi.dto.request.TaskCreateRequest;
import com.focusflow.todoapi.dto.request.TaskUpdateRequest;
import com.focusflow.todoapi.dto.response.TaskResponse;
import org.springframework.stereotype.Component;

// Converte entre Task e DTOs. Manual mesmo, sem mágica.
@Component
public class TaskMapper {

    public Task toEntity(TaskCreateRequest request) {
        return Task.builder()
                .title(request.title())
                .description(request.description())
                .priority(request.priority())
                .color(request.color())
                .category(request.category())
                .completed(false)
                .build();
    }

    // Só sobrescreve o que veio preenchido.
    public void updateEntity(Task task, TaskUpdateRequest request) {
        if (request.title() != null)       task.setTitle(request.title());
        if (request.description() != null) task.setDescription(request.description());
        if (request.priority() != null)    task.setPriority(request.priority());
        if (request.color() != null)       task.setColor(request.color());
        if (request.category() != null)    task.setCategory(request.category());
        if (request.completed() != null)   task.setCompleted(request.completed());
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getPriority(),
                task.getColor(),
                task.getColor().getHex(),
                task.getCategory(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
