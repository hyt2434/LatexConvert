package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/users")
    public ApiResponse<List<Map<String, Object>>> users() {
        return ApiResponse.success("Admin users (mock)", List.of());
    }

    @GetMapping("/jobs")
    public ApiResponse<List<Map<String, Object>>> jobs() {
        return ApiResponse.success("Admin jobs (mock)", List.of());
    }

    @GetMapping("/payments")
    public ApiResponse<List<Map<String, Object>>> payments() {
        return ApiResponse.success("Admin payments (mock)", List.of());
    }

    @GetMapping("/dashboard")
    public ApiResponse<Map<String, Object>> dashboard() {
        return ApiResponse.success("Admin dashboard (mock)", Map.of("totalUsers", 0, "totalJobs", 0));
    }

    @PostMapping("/users/{id}/add-credit")
    public ApiResponse<Void> addCredit(@PathVariable Long id) {
        return ApiResponse.success("Credit adjusted (skeleton) for user: " + id);
    }
}
