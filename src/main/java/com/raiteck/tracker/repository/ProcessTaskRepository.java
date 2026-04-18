package com.raiteck.tracker.repository;

import com.raiteck.tracker.entity.ProcessTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProcessTaskRepository extends JpaRepository<ProcessTask, Long> {
    List<ProcessTask> findByIdProcess(Long processId);
}
