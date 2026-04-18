package com.raiteck.tracker.controller;

import com.raiteck.tracker.entity.ProcessTask;
import com.raiteck.tracker.service.ProcessTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/process-tasks")
@RequiredArgsConstructor
public class ProcessTaskController {
    private final ProcessTaskService processTaskService;

    @PostMapping
    public ResponseEntity<ProcessTask> createTaskForProcess(@RequestBody ProcessTask processTask) {
        ProcessTask savedTask = processTaskService.createTaskForProcess(processTask);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @GetMapping("/process/{processId}")
    public ResponseEntity<List<ProcessTask>> getTasksForProcess(@PathVariable Long processId) {
        List<ProcessTask> tasks = processTaskService.getTasksForProcess(processId);
        return ResponseEntity.ok(tasks);
    }
}