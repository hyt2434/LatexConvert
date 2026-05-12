package com.latexconverter.saas.backend.utils;

import java.util.Set;

public final class FileUtils {

    private static final Set<String> ALLOWED = Set.of("pdf", "docx", "png", "jpg", "zip");

    private FileUtils() {
    }

    public static boolean isAllowedExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return false;
        }
        String ext = filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
        return ALLOWED.contains(ext);
    }
}
