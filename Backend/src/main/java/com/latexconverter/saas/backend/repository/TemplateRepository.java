package com.latexconverter.saas.backend.repository;

import com.latexconverter.saas.backend.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemplateRepository extends JpaRepository<Template, Long> {
}
