package com.gym.dto;

import com.gym.model.Usuario;

public record AuthUserResponse(
        Long id,
        String nombre,
        String email,
        Usuario.Rol rol
) {
}
