package com.meloforms3d.backend.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductPublicResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        List<String> imageUrls
) {
}