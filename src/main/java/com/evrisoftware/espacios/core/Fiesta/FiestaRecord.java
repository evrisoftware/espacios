package com.evrisoftware.espacios.core.Fiesta;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public record FiestaRecord(
    Long id,
    @NotBlank String name,
    LocalDateTime date
) {
}
