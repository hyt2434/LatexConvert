package com.latexconverter.saas.backend.service;

import org.springframework.stereotype.Service;

@Service
public class StorageService {

    public String buildStorageUrl(String objectName) {
        return "s3://latexconverter-saas/" + objectName;
    }
}
