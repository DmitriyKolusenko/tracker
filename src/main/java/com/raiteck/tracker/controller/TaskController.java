package com.raiteck.tracker.controller;

import com.raiteck.tracker.entity.ProcessTask;
import com.raiteck.tracker.entity.Status;
import com.raiteck.tracker.entity.Task;
import com.raiteck.tracker.entity.User;
import com.raiteck.tracker.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task savedTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @PutMapping("/{id}/user")
    public ResponseEntity<Task> setUser(@PathVariable Long id, @RequestBody User user) {
        try {
            Task updatedTask = taskService.setUser(id, user.getId_user());
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Task> setStatus(@PathVariable Long id, @RequestBody Status status) {
        try {
            Task updatedTask = taskService.setStatus(id, status.getId_status());
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PutMapping("/{id}/process-task")
    public ResponseEntity<Task> setProcessTask(@PathVariable Long id, @RequestBody ProcessTask processTask) {
        try {
            Task updatedTask = taskService.setProcessTask(id, processTask.getIdProcessTask());
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
}