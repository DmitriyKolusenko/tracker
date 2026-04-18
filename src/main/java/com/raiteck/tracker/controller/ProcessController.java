package com.raiteck.tracker.controller;

import com.raiteck.tracker.entity.Proc;
import com.raiteck.tracker.entity.ProcessTask;
import com.raiteck.tracker.service.ProcessService;
import com.raiteck.tracker.service.ProcessTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/processes")
@RequiredArgsConstructor
public class ProcessController {
    private final ProcessService processService;
    private final ProcessTaskService processTaskService;

    @PostMapping
    public ResponseEntity<Proc> createProcess(@RequestBody Proc process) {

        Proc savedProcess = processService.createProcess(process);
        for (ProcessTask processTask: process.getProcessTasks()) {
            processTask.setIdProcess(savedProcess.getId());
        }
        savedProcess.setProcessTasks(processTaskService.saveAllTasksForProcess(process.getProcessTasks()));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProcess);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proc> getProcess(@PathVariable Long id) {
        Proc process = processService.getProcess(id);
        return ResponseEntity.ok(process);
    }

    @GetMapping
    public ResponseEntity<List<Proc>> getAllProcesses() {
        List<Proc> processes = processService.getAllProcesses();
        return ResponseEntity.ok(processes);
    }
}
