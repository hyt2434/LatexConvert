package com.latexconverter.saas.backend.enums;

public enum JobStatus {
    CREATED,
    UPLOADED,
    WAITING,
    PROCESSING,
    OCR_PROCESSING,
    AI_PROCESSING,
    LATEX_RENDERING,
    COMPILING,
    SUCCESS,
    FAILED,
    CANCELLED
}
