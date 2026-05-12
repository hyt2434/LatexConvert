package com.latexconverter.saas.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConversionJobResponse {
    private Long jobId;
    private String status;
    private String mode;
    private Integer creditCost;
}
