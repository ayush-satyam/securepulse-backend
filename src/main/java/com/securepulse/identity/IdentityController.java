package com.securepulse.identity;

import com.securepulse.identity.dto.AddIdentityRequest;
import com.securepulse.identity.dto.IdentityResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/identities")
@RequiredArgsConstructor
public class IdentityController {

    private final IdentityService identityService;

    @PostMapping
    public IdentityResponse addIdentity(
            @RequestBody AddIdentityRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return identityService.addIdentity(request, email);
    }
}