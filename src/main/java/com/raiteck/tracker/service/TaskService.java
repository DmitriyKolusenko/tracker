package com.raiteck.tracker.service;

import com.raiteck.tracker.entity.Task;

public interface TaskService {
    Task createTask(Task task);
    Task setUser(Long taskId, Long userId);
    Task setStatus(Long taskId, Long statusId);
    Task setProcessTask(Long taskId, Long processTaskId);
}
