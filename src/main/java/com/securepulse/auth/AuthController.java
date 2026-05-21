package com.securepulse.auth;

import com.securepulse.auth.dto.LoginRequest;
import com.securepulse.auth.dto.LoginResponse;
import com.securepulse.auth.dto.RegisterRequest;
import com.securepulse.auth.dto.RegisterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}