package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import com.latexconverter.saas.backend.dto.ConversionJobResponse;
import com.latexconverter.saas.backend.service.ConversionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conversions")
public class ConversionController {

    private final ConversionService conversionService;

    public ConversionController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    @PostMapping
    public ApiResponse<ConversionJobResponse> createJob() {
        return ApiResponse.success("Conversion job created", conversionService.createJob());
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> listJobs() {
        return ApiResponse.success("Conversion jobs (mock)", conversionService.listJobs());
    }

    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> getJob(@PathVariable Long id) {
        return ApiResponse.success("Conversion job detail", Map.of("id", id, "status", "PROCESSING"));
    }

    @PostMapping("/{id}/retry")
    public ApiResponse<Void> retry(@PathVariable Long id) {
        return ApiResponse.success("Retry queued for job: " + id);
    }

    @PostMapping("/{id}/cancel")
    public ApiResponse<Void> cancel(@PathVariable Long id) {
        return ApiResponse.success("Cancel requested for job: " + id);
    }

    @GetMapping("/{id}/download")
    public ApiResponse<Map<String, Object>> download(@PathVariable Long id) {
        return ApiResponse.success("Download ready (mock)", Map.of("jobId", id, "url", "/mock/output.zip"));
    }
}
