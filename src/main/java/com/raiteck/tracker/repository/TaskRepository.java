package com.raiteck.tracker.repository;

import com.raiteck.tracker.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProcessId(Long processId);
//    List<Task> findByTaskId(Long taskId);
}
