package com.gym.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MembresiaResponse(
        Long id,
        String tipo,
        BigDecimal precio,
        Integer duracionDias,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        Long usuarioId
) {
}
