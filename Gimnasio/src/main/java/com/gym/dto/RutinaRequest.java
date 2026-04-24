package com.gym.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RutinaRequest(
        @NotNull Long usuarioId,
        @NotNull Long entrenadorId,
        @NotBlank @Size(max = 100) String nombre,
        @NotBlank String descripcion
) {
}
