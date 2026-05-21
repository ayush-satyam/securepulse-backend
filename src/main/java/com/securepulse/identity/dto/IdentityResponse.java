package com.securepulse.identity.dto;

import com.securepulse.identity.IdentityType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IdentityResponse {

    private Long id;

    private IdentityType type;

    private String message;
}