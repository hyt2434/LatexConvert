package com.latexconverter.saas.backend.service;

import com.latexconverter.saas.backend.dto.LoginRequest;
import com.latexconverter.saas.backend.dto.RegisterRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    public Map<String, Object> register(RegisterRequest request) {
        return Map.of("email", request.getEmail(), "message", "Register skeleton success");
    }

    public Map<String, Object> login(LoginRequest request) {
        return Map.of("token", "mock-jwt-token", "email", request.getEmail());
    }
}
