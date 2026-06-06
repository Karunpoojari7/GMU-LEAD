package com.gmu.auth.user.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {

    private Long id;
    
    private String userId;

    private String name;

    private String email;

    private String role;

    private boolean active;

    private boolean locked;

    private LocalDateTime createdAt;
}
