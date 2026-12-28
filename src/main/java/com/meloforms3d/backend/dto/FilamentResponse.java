package com.meloforms3d.backend.dto;

public record FilamentResponse(
        Long id,
        String brand,
        String material,
        String color,
        Integer stockGrams
) {
}