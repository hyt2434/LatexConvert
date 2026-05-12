package com.latexconverter.saas.backend.service;

import com.latexconverter.saas.backend.dto.FileUploadResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class FileService {

    public FileUploadResponse upload(MultipartFile file) {
        return new FileUploadResponse(1L, file.getOriginalFilename(), "UPLOADED");
    }

    public List<Map<String, Object>> listFiles() {
        return List.of(Map.of("id", 1, "name", "sample.pdf", "status", "UPLOADED"));
    }
}
