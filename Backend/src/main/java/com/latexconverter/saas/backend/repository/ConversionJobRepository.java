package com.latexconverter.saas.backend.repository;

import com.latexconverter.saas.backend.entity.ConversionJob;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversionJobRepository extends JpaRepository<ConversionJob, Long> {
}
