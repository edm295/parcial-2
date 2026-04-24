package com.gym.service;

import com.gym.dto.AuthUserResponse;
import com.gym.dto.RegisterRequest;
import com.gym.dto.UsuarioRequest;
import com.gym.model.Usuario;
import com.gym.security.AuthenticatedUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final UsuarioService usuarioService;

    public AuthService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public Usuario registrar(RegisterRequest request) {
        log.info("Solicitud de registro para email={}", request.email());
        return usuarioService.crear(new UsuarioRequest(
                request.nombre(),
                request.email(),
                request.password(),
                Usuario.Rol.USUARIO
        ));
    }

    @Transactional(readOnly = true)
    public AuthUserResponse usuarioAutenticado(AuthenticatedUser authenticatedUser) {
        Usuario usuario = authenticatedUser.getUsuario();
        return new AuthUserResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol()
        );
    }
}
