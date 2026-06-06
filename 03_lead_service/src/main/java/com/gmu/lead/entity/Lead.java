package com.gmu.lead.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
    name = "leads",
    indexes = {
        @Index(name = "idx_lead_mobile", columnList = "mobile"),
        @Index(name = "idx_lead_email", columnList = "email"),
        @Index(name = "idx_lead_status", columnList = "status"),
    }
)
@Getter
@Setter
public class Lead extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String leadNumber;

    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @Column(length = 120)
    private String email;

    @Column(nullable = false, length = 20)
    private String mobile;

    private String alternateMobile;
    
    
    // We can extra fields based on requirement

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "source_id" )
    private LeadSource source;

    private String sourceReference;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "status_id" )
    private LeadStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "category_id" )
    private LeadCategory category;


    @Column(name = "assigned_to_user_id")
    private String assignedToUserId;
    
    private String assignedToName;

    private LocalDateTime assignedAt;
}
