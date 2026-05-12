package com.latexconverter.saas.backend.mapper;

import com.latexconverter.saas.backend.dto.ConversionJobResponse;
import com.latexconverter.saas.backend.entity.ConversionJob;
import org.springframework.stereotype.Component;

@Component
public class ConversionJobMapper {

    public ConversionJobResponse toResponse(ConversionJob entity) {
        return new ConversionJobResponse(
                entity.getId(),
                entity.getStatus().name(),
                entity.getMode(),
                entity.getCreditCost()
        );
    }
}
