package com.example.projectmanagement.repository;

import com.example.projectmanagement.entity.Task;
import com.example.projectmanagement.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findAllByProjectId(Long projectId, Pageable pageable);

    Optional<Task> findByIdAndProjectUser(Long taskId, User user);

    @Query("""
            SELECT task
            FROM Task task
            WHERE task.project.user = :user
              AND (
                   task.title LIKE :searchPattern
                   OR task.description LIKE :searchPattern
              )
           """)
    Page<Task> findTasksByUserAndKeyword(
            @Param("user") User user,
            @Param("searchPattern") String searchPattern,
            Pageable pageable
    );
}
