package com.evrisoftware.espacios.core.Mesa;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MesaRecord(
    Long id,
    @NotBlank String number,
    @Min(1) int capacity,
    @NotNull Long fiestaId
) {
}
