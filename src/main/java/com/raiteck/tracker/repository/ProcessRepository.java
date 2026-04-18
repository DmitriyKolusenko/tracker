package com.raiteck.tracker.repository;

import com.raiteck.tracker.entity.Proc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessRepository extends JpaRepository<Proc, Long> {}
