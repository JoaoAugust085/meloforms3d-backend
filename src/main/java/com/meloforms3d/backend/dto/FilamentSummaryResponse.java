package com.meloforms3d.backend.dto;

public record FilamentSummaryResponse(
        Long id,
        String material,
        String color
) {
}