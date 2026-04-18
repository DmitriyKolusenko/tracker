package com.raiteck.tracker.service;

import com.raiteck.tracker.entity.Proc;

import java.util.List;

public interface ProcessService {
    Proc createProcess(Proc process);
    Proc getProcess(Long id);
    List<Proc> getAllProcesses();
}
