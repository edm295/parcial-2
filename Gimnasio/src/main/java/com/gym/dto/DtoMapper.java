package com.gym.dto;

import com.gym.model.Membresia;
import com.gym.model.Pago;
import com.gym.model.Rutina;
import com.gym.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {

    public UsuarioResponse toUsuarioResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                usuario.getMembresias().stream().map(this::toMembresiaResponse).toList(),
                usuario.getPagos().stream().map(this::toPagoResponse).toList(),
                usuario.getRutinasAsignadas().stream().map(this::toRutinaResponse).toList(),
                usuario.getRutinasCreadas().stream().map(this::toRutinaResponse).toList()
        );
    }

    public MembresiaResponse toMembresiaResponse(Membresia membresia) {
        return new MembresiaResponse(
                membresia.getId(),
                membresia.getTipo(),
                membresia.getPrecio(),
                membresia.getDuracionDias(),
                membresia.getFechaInicio(),
                membresia.getFechaFin(),
                membresia.getUsuario().getId()
        );
    }

    public PagoResponse toPagoResponse(Pago pago) {
        return new PagoResponse(
                pago.getId(),
                pago.getUsuario().getId(),
                pago.getUsuario().getNombre(),
                pago.getMonto(),
                pago.getFecha(),
                pago.getMetodo()
        );
    }

    public RutinaResponse toRutinaResponse(Rutina rutina) {
        return new RutinaResponse(
                rutina.getId(),
                rutina.getNombre(),
                rutina.getDescripcion(),
                rutina.getUsuario().getId(),
                rutina.getUsuario().getNombre(),
                rutina.getEntrenador().getId(),
                rutina.getEntrenador().getNombre()
        );
    }
}
