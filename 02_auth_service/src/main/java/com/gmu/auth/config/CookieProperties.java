package com.gmu.auth.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@ConfigurationProperties(prefix = "app.cookie")
@Data
@Component
public class CookieProperties {

    private boolean secure;
}
