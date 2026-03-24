package com.evrisoftware.espacios.core.Reparto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record RepartoRecord(
    Long id,
    @NotBlank String description,
    @NotNull BigDecimal amount,
    @NotNull Long mesaId
) {
}
