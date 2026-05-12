package com.latexconverter.saas.backend.repository;

import com.latexconverter.saas.backend.entity.UploadedFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UploadedFileRepository extends JpaRepository<UploadedFile, Long> {
}
