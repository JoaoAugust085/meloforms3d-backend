package com.meloforms3d.backend.dto;

import jakarta.validation.constraints.*;

public record FilamentRequest(
        @NotBlank @Size(max = 50) String brand,
        @NotBlank @Size(max = 30) String material,
        @NotBlank @Size(max = 50) String color,
        @NotNull @PositiveOrZero Integer stockGrams
) {
}