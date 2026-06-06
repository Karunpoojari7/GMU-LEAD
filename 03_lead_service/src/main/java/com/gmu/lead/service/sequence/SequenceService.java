package com.gmu.lead.service.sequence;

import org.springframework.stereotype.Service;

import com.gmu.lead.entity.SequenceMaster;
import com.gmu.lead.exceptions.NotFoundException;
import com.gmu.lead.repo.SequenceMasterRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SequenceService {

    private final SequenceMasterRepo sequenceMasterRepo;

    @Transactional
    public Long nextValue(String sequenceName) {

        SequenceMaster sequence = sequenceMasterRepo
                .findForUpdate(sequenceName)
                .orElseThrow(() ->
                        new NotFoundException("Sequence not found: " + sequenceName));

        Long nextValue = sequence.getCurrentValue() + 1;

        sequence.setCurrentValue(nextValue);

        return nextValue;
    }
}
