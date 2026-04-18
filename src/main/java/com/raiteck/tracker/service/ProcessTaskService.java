package com.raiteck.tracker.service;

import com.raiteck.tracker.entity.ProcessTask;

import java.util.List;

public interface ProcessTaskService {
    ProcessTask createTaskForProcess(ProcessTask processTask);
    List<ProcessTask> getTasksForProcess(Long processId);
    List<ProcessTask> saveAllTasksForProcess(List<ProcessTask> processTasks);
}