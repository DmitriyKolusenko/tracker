package com.raiteck.tracker.service.impl;

import com.raiteck.tracker.entity.Proc;
import com.raiteck.tracker.repository.ProcessRepository;
import com.raiteck.tracker.service.ProcessService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessServiceImpl implements ProcessService {
    private final ProcessRepository processRepository;

    @Override
    public Proc createProcess(Proc process) {
        return processRepository.save(process);
    }

    @Override
    public Proc getProcess(Long id) {
        return processRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Process not found"));
    }

    @Override
    public List<Proc> getAllProcesses() {
        return processRepository.findAll();
    }
}