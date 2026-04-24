package com.gym.dto;

public record RutinaResponse(
        Long id,
        String nombre,
        String descripcion,
        Long usuarioId,
        String usuarioNombre,
        Long entrenadorId,
        String entrenadorNombre
) {
}
