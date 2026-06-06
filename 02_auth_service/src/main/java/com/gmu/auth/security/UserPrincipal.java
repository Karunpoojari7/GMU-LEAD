package com.gmu.auth.security;

public record UserPrincipal(
        String userId,
        String role
) {}
