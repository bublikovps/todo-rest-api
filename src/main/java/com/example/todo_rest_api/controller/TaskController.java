package com.example.todo_rest_api.controller;

import com.example.todo_rest_api.model.Task;
import com.example.todo_rest_api.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks") // Alle Anfragen beginnen mit /api/tasks
@CrossOrigin(origins = "http://localhost:4200") // Erlaubt Zugriff von Angular
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1️⃣ Alle Aufgaben abrufen
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2️⃣ Neue Aufgabe erstellen
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    // 3️⃣ Aufgabe aktualisieren
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        return taskRepository.findById(id)
                .map(task -> {
                    task.setTitle(updatedTask.getTitle());
                    task.setDone(updatedTask.isDone());
                    return taskRepository.save(task);
                })
                .orElseThrow(() -> new RuntimeException("Aufgabe nicht gefunden"));
    }

    // 4️⃣ Aufgabe löschen
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}