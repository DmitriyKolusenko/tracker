package com.raiteck.tracker.service.impl;

import com.raiteck.tracker.entity.ProcessTask;
import com.raiteck.tracker.entity.Status;
import com.raiteck.tracker.entity.Task;
import com.raiteck.tracker.entity.User;
import com.raiteck.tracker.repository.ProcessTaskRepository;
import com.raiteck.tracker.repository.StatusRepository;
import com.raiteck.tracker.repository.TaskRepository;
import com.raiteck.tracker.repository.UserRepository;
import com.raiteck.tracker.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final StatusRepository statusRepository;
    private final ProcessTaskRepository processTaskRepository;

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task setUser(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setUser(user);
        return taskRepository.save(task);
    }

    @Override
    public Task setStatus(Long taskId, Long statusId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        Status status = statusRepository.findById(statusId)
                .orElseThrow(() -> new RuntimeException("Status not found"));

        task.setStatus(status);
        return taskRepository.save(task);
    }

    @Override
    public Task setProcessTask(Long taskId, Long processTaskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        ProcessTask processTask = processTaskRepository.findById(processTaskId)
                .orElseThrow(() -> new RuntimeException("Process Task not found"));

        task.setProcessTask(processTask);
        return taskRepository.save(task);
    }
}