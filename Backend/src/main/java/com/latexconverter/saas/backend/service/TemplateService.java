package com.latexconverter.saas.backend.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TemplateService {

    public List<Map<String, Object>> getTemplates() {
        return List.of(Map.of("id", 1, "name", "Default Exam Template"));
    }
}
