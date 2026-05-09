package com.focusflow.todoapi.service.impl;

import com.focusflow.todoapi.domain.entity.Task;
import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import com.focusflow.todoapi.dto.mapper.TaskMapper;
import com.focusflow.todoapi.dto.request.TaskCreateRequest;
import com.focusflow.todoapi.dto.request.TaskUpdateRequest;
import com.focusflow.todoapi.dto.response.CategoryGroupResponse;
import com.focusflow.todoapi.dto.response.ColorGroupResponse;
import com.focusflow.todoapi.dto.response.PageResponse;
import com.focusflow.todoapi.dto.response.TaskResponse;
import com.focusflow.todoapi.dto.response.TaskStatsResponse;
import com.focusflow.todoapi.exception.ResourceNotFoundException;
import com.focusflow.todoapi.repository.TaskRepository;
import com.focusflow.todoapi.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// Onde a regra de negócio acontece.
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    @Override
    @Transactional
    public TaskResponse create(TaskCreateRequest request) {
        Task task = mapper.toEntity(request);
        Task saved = repository.save(task);
        log.info("Tarefa criada id={} title='{}' color={}",
                saved.getId(), saved.getTitle(), saved.getColor());
        return mapper.toResponse(saved);
    }

    @Override
    public TaskResponse findById(Long id) {
        return mapper.toResponse(loadOrThrow(id));
    }

    @Override
    public PageResponse<TaskResponse> findAll(Pageable pageable) {
        return PageResponse.from(repository.findAll(pageable).map(mapper::toResponse));
    }

    @Override
    public PageResponse<TaskResponse> findByCompleted(boolean completed, Pageable pageable) {
        return PageResponse.from(
                repository.findByCompleted(completed, pageable).map(mapper::toResponse));
    }

    @Override
    public PageResponse<TaskResponse> findByPriority(Priority priority, Pageable pageable) {
        return PageResponse.from(
                repository.findByPriority(priority, pageable).map(mapper::toResponse));
    }

    @Override
    public PageResponse<TaskResponse> findByColor(TaskColor color, Pageable pageable) {
        return PageResponse.from(
                repository.findByColor(color, pageable).map(mapper::toResponse));
    }

    @Override
    public PageResponse<TaskResponse> findByCategory(Category category, Pageable pageable) {
        return PageResponse.from(
                repository.findByCategory(category, pageable).map(mapper::toResponse));
    }

    @Override
    public PageResponse<TaskResponse> search(String keyword, Pageable pageable) {
        String safe = keyword == null ? "" : keyword.trim();
        return PageResponse.from(repository.search(safe, pageable).map(mapper::toResponse));
    }

    @Override
    @Transactional
    public TaskResponse update(Long id, TaskUpdateRequest request) {
        Task task = loadOrThrow(id);
        mapper.updateEntity(task, request);
        log.info("Tarefa atualizada id={}", id);
        return mapper.toResponse(task);
    }

    @Override
    @Transactional
    public TaskResponse complete(Long id) {
        Task task = loadOrThrow(id);
        if (task.isCompleted()) {
            // Já tava feita, devolve igual.
            log.debug("Tarefa id={} já estava concluída", id);
            return mapper.toResponse(task);
        }
        task.setCompleted(true);
        log.info("Tarefa marcada como concluída id={}", id);
        return mapper.toResponse(task);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Tarefa", id);
        }
        repository.deleteById(id);
        log.info("Tarefa removida id={}", id);
    }

    @Override
    public TaskStatsResponse stats() {
        long total = repository.count();
        long completed = repository.countByCompleted(true);
        long pending = total - completed;
        double rate = total == 0 ? 0.0 : (completed * 100.0) / total;

        Map<Priority, Long> byPriority = new EnumMap<>(Priority.class);
        for (Priority p : Priority.values()) {
            byPriority.put(p, repository.countByPriority(p));
        }

        Map<TaskColor, Long> byColor = new EnumMap<>(TaskColor.class);
        for (TaskColor c : TaskColor.values()) {
            byColor.put(c, repository.countByColor(c));
        }

        Map<Category, Long> byCategory = new EnumMap<>(Category.class);
        for (Category c : Category.values()) {
            byCategory.put(c, repository.countByCategory(c));
        }

        return new TaskStatsResponse(
                total, completed, pending,
                round(rate),
                byPriority, byColor, byCategory
        );
    }

    @Override
    public List<ColorGroupResponse> groupByColor() {
        return Arrays.stream(TaskColor.values())
                .map(color -> {
                    List<TaskResponse> tasks = repository
                            .findByColorOrderByPriorityDescCreatedAtDesc(color)
                            .stream()
                            .map(mapper::toResponse)
                            .toList();
                    return new ColorGroupResponse(
                            color,
                            color.getHex(),
                            color.getLabel(),
                            color.getPurpose(),
                            tasks.size(),
                            tasks
                    );
                })
                .toList();
    }

    @Override
    public List<CategoryGroupResponse> groupByCategory() {
        return Arrays.stream(Category.values())
                .map(cat -> {
                    List<TaskResponse> tasks = repository
                            .findByCategoryOrderByPriorityDescCreatedAtDesc(cat)
                            .stream()
                            .map(mapper::toResponse)
                            .toList();
                    return new CategoryGroupResponse(cat, cat.getLabel(), tasks.size(), tasks);
                })
                .toList();
    }

    private Task loadOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa", id));
    }

    private double round(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
