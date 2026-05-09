package com.focusflow.todoapi.service;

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
import org.springframework.data.domain.Pageable;

import java.util.List;

// Contrato do serviço de tarefas.
public interface TaskService {

    TaskResponse create(TaskCreateRequest request);

    TaskResponse findById(Long id);

    PageResponse<TaskResponse> findAll(Pageable pageable);

    PageResponse<TaskResponse> findByCompleted(boolean completed, Pageable pageable);

    PageResponse<TaskResponse> findByPriority(Priority priority, Pageable pageable);

    PageResponse<TaskResponse> findByColor(TaskColor color, Pageable pageable);

    PageResponse<TaskResponse> findByCategory(Category category, Pageable pageable);

    PageResponse<TaskResponse> search(String keyword, Pageable pageable);

    TaskResponse update(Long id, TaskUpdateRequest request);

    TaskResponse complete(Long id);

    void delete(Long id);

    TaskStatsResponse stats();

    List<ColorGroupResponse> groupByColor();

    List<CategoryGroupResponse> groupByCategory();
}
