package com.gmu.auth.sequence.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.gmu.auth.sequence.entity.EmployeeSequence;

import jakarta.persistence.LockModeType;

@Repository
public interface EmployeeSequenceRepository
        extends JpaRepository<EmployeeSequence, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM EmployeeSequence e WHERE e.id = 1")
    EmployeeSequence lockSequence();
}