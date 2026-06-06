package com.gmu.auth.users.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

import com.gmu.auth.users.constants.UserRole;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String empId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private UserRole role;

    // 🔐 Account status
    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private boolean isLocked = false;
    
    
    
    @Column(updatable = false)
    private String createdBy;

    private String updatedBy;
   
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // 🔁 Auto timestamps
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}