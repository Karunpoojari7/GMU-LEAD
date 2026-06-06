package com.gmu.lead.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "sequence_master")
public class SequenceMaster {

	@Id
    @Column(name = "sequence_name", length = 100)
    private String sequenceName;

    @Column(name = "current_value", nullable = false)
    private Long currentValue;
}
