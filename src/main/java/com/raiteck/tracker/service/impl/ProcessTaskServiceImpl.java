package com.raiteck.tracker.service.impl;

import com.raiteck.tracker.entity.ProcessTask;
import com.raiteck.tracker.repository.ProcessRepository;
import com.raiteck.tracker.repository.ProcessTaskRepository;
import com.raiteck.tracker.service.ProcessTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessTaskServiceImpl implements ProcessTaskService {
    private final ProcessTaskRepository processTaskRepository;
    private final ProcessRepository processRepository;

    @Override
    public ProcessTask createTaskForProcess(ProcessTask processTask) {
        processRepository.findById(processTask.getIdProcess())
                .orElseThrow(() -> new RuntimeException("Process not found"));
        return processTaskRepository.save(processTask);
    }

    @Override
    public List<ProcessTask> getTasksForProcess(Long processId) {
        return processTaskRepository.findByIdProcess(processId);
    }

    @Override
    public List<ProcessTask> saveAllTasksForProcess(List<ProcessTask> processTasks) {
        return processTaskRepository.saveAll(processTasks);
    }
}