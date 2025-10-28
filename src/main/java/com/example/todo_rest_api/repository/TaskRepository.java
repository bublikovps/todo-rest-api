package com.example.todo_rest_api.repository;

import com.example.todo_rest_api.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
