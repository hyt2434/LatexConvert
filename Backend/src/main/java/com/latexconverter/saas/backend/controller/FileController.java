package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import com.latexconverter.saas.backend.dto.FileUploadResponse;
import com.latexconverter.saas.backend.service.FileService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<FileUploadResponse> upload(@RequestPart("file") MultipartFile file) {
        return ApiResponse.success("File uploaded (skeleton)", fileService.upload(file));
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> listFiles() {
        return ApiResponse.success("File list (mock)", fileService.listFiles());
    }

    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> getFile(@PathVariable Long id) {
        return ApiResponse.success("File detail (mock)", Map.of("id", id, "name", "sample.pdf"));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteFile(@PathVariable Long id) {
        return ApiResponse.success("File deleted (skeleton): " + id);
    }
}
