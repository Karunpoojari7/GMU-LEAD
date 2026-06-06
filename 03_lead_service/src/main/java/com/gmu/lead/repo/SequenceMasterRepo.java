package com.gmu.lead.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.gmu.lead.entity.SequenceMaster;

import jakarta.persistence.LockModeType;

public interface SequenceMasterRepo extends JpaRepository<SequenceMaster, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM SequenceMaster s WHERE s.sequenceName = :sequenceName")
    Optional<SequenceMaster> findForUpdate(String sequenceName);
}