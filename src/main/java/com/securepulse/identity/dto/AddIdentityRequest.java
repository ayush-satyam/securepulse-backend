package com.securepulse.identity.dto;

import com.securepulse.identity.IdentityType;
import lombok.Data;

@Data
public class AddIdentityRequest {

    private IdentityType type;

    private String value;
}