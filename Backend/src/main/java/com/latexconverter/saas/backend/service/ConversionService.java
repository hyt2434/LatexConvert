package com.latexconverter.saas.backend.service;

import com.latexconverter.saas.backend.dto.ConversionJobResponse;
import com.latexconverter.saas.backend.enums.JobStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ConversionService {

    public ConversionJobResponse createJob() {
        return new ConversionJobResponse(1L, JobStatus.CREATED.name(), "STANDARD", 0);
    }

    public List<Map<String, Object>> listJobs() {
        return List.of(Map.of("id", 1, "status", JobStatus.PROCESSING.name()));
    }
}
