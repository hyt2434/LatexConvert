package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import com.latexconverter.saas.backend.service.TemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/templates")
public class TemplateController {

    private final TemplateService templateService;

    public TemplateController(TemplateService templateService) {
        this.templateService = templateService;
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> listTemplates() {
        return ApiResponse.success("Template list", templateService.getTemplates());
    }

    @PostMapping
    public ApiResponse<Void> createTemplate() {
        return ApiResponse.success("Template created (skeleton)");
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> updateTemplate(@PathVariable Long id) {
        return ApiResponse.success("Template updated (skeleton): " + id);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteTemplate(@PathVariable Long id) {
        return ApiResponse.success("Template deleted (skeleton): " + id);
    }
}
