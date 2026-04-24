package com.gym.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagoRequest(
        @NotNull Long usuarioId,
        @NotNull @DecimalMin("0.0") BigDecimal monto,
        @NotNull LocalDate fecha,
        @NotBlank @Size(max = 40) String metodo
) {
}
