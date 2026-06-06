package com.gmu.auth.info.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthServiceInfoResponse {

    private String serviceName;

    private String version;

    private String status;

    private String description;

    private String environment;
}
