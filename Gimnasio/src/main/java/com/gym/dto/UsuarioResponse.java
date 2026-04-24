package com.gym.dto;

import com.gym.model.Usuario;

import java.util.List;

public record UsuarioResponse(
        Long id,
        String nombre,
        String email,
        Usuario.Rol rol,
        List<MembresiaResponse> membresias,
        List<PagoResponse> pagos,
        List<RutinaResponse> rutinasAsignadas,
        List<RutinaResponse> rutinasCreadas
) {
}
