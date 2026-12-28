package com.meloforms3d.backend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Set;

public record ProductRequest(
        @NotBlank @Size(max = 120) String name,
        String description,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal price,
        @NotNull @Positive Integer weightGrams,
        @NotNull @Positive Integer printTimeMinutes,
        @NotNull Boolean active,
        @NotEmpty Set<@NotNull Long> filamentIds
) {
}