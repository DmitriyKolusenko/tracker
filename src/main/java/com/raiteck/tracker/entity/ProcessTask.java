package com.raiteck.tracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "process_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProcessTask;

    @Column(name = "id_process")
    private Long idProcess;

    @Column(name = "task_name", nullable = false)
    private String taskName;

    @Column(name = "task_description")
    private String taskDescription;
}
