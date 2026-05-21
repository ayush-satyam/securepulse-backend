package com.securepulse.identity;

import com.securepulse.common.AesUtil;
import com.securepulse.common.HashUtil;
import com.securepulse.identity.dto.AddIdentityRequest;
import com.securepulse.identity.dto.IdentityResponse;
import com.securepulse.user.User;
import com.securepulse.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IdentityService {

    private final MonitoredIdentityRepository identityRepository;
    private final UserRepository userRepository;

    public IdentityResponse addIdentity(
            AddIdentityRequest request,
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String hashedValue = HashUtil.sha256(request.getValue());

        MonitoredIdentity identity = MonitoredIdentity.builder()
                .type(request.getType())
                .encryptedValue(AesUtil.encrypt(request.getValue()))
                .hashedValue(hashedValue)
                .user(user)
                .build();

        MonitoredIdentity saved = identityRepository.save(identity);

        return IdentityResponse.builder()
                .id(saved.getId())
                .type(saved.getType())
                .message("Identity added successfully")
                .build();
    }
}