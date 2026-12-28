package com.meloforms3d.backend.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record ProductAdminResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer weightGrams,
        Integer printTimeMinutes,
        Boolean active,
        Instant createdAt,
        List<ProductImageResponse> images,
        List<FilamentSummaryResponse> filaments
) {
}