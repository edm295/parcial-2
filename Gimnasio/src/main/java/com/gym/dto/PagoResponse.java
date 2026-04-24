package com.gym.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagoResponse(
        Long id,
        Long usuarioId,
        String usuarioNombre,
        BigDecimal monto,
        LocalDate fecha,
        String metodo
) {
}
