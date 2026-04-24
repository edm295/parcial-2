package com.gym.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MembresiaRequest(
        @NotBlank @Size(max = 60) String tipo,
        @NotNull @DecimalMin("0.0") BigDecimal precio,
        @NotNull @Min(1) Integer duracionDias,
        @NotNull @FutureOrPresent LocalDate fechaInicio,
        @NotNull Long usuarioId
) {
}
