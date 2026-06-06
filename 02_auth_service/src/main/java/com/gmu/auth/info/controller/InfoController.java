package com.gmu.auth.info.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gmu.auth.info.response.AuthServiceInfoResponse;

@RestController
@RequestMapping("/api/auth")
public class InfoController {

    @Value("${spring.profiles.active:default}")
    private String environment;

    @GetMapping("/public/info")
    public AuthServiceInfoResponse getInfo() {

        return AuthServiceInfoResponse.builder()
                .serviceName("auth-service")
                .version("1.0.0")
                .status("UP")
                .description("Authentication and Authorization Service")
                .environment(environment)
                .build();
    }
}