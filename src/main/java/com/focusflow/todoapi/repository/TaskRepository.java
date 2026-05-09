package com.focusflow.todoapi.repository;

import com.focusflow.todoapi.domain.entity.Task;
import com.focusflow.todoapi.domain.enums.Category;
import com.focusflow.todoapi.domain.enums.Priority;
import com.focusflow.todoapi.domain.enums.TaskColor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

// Acesso ao banco.
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByCompleted(boolean completed, Pageable pageable);

    Page<Task> findByPriority(Priority priority, Pageable pageable);

    Page<Task> findByColor(TaskColor color, Pageable pageable);

    Page<Task> findByCategory(Category category, Pageable pageable);

    List<Task> findByColorOrderByPriorityDescCreatedAtDesc(TaskColor color);

    List<Task> findByCategoryOrderByPriorityDescCreatedAtDesc(Category category);

    // Busca em título e descrição, ignorando caixa.
    @Query("""
           SELECT t FROM Task t
           WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    Page<Task> search(@Param("keyword") String keyword, Pageable pageable);

    long countByCompleted(boolean completed);

    long countByPriority(Priority priority);

    long countByColor(TaskColor color);

    long countByCategory(Category category);
}
