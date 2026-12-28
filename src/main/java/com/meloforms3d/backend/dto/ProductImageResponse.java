package com.meloforms3d.backend.dto;

public record ProductImageResponse(
        Long id,
        String url,
        Integer displayOrder
) {
}