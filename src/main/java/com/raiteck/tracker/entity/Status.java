package com.raiteck.tracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "status")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Status {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_status;

    @Column(name = "id_previos_status")
    private Long id_previos_status;

    @Column(name = "id_next_status")
    private Long id_next_status;

    @Column(name = "status_name", nullable = false)
    private String status_name;

    @Column(name = "status_comment")
    private String status_comment;
}
