package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import com.latexconverter.saas.backend.dto.LoginRequest;
import com.latexconverter.saas.backend.dto.RegisterRequest;
import com.latexconverter.saas.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<Map<String, Object>> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.success("Registered (skeleton)", authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success("Login success (mock)", authService.login(request));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        return ApiResponse.success("Logged out (skeleton)");
    }

    @PostMapping("/forgot-password")
    public ApiResponse<Void> forgotPassword() {
        return ApiResponse.success("Forgot password email queued (skeleton)");
    }

    @PostMapping("/reset-password")
    public ApiResponse<Void> resetPassword() {
        return ApiResponse.success("Password reset (skeleton)");
    }

    @GetMapping("/me")
    public ApiResponse<Map<String, Object>> me() {
        return ApiResponse.success("Current user (mock)", Map.of("id", 1, "email", "demo@latexconverter-saas.com"));
    }
}
