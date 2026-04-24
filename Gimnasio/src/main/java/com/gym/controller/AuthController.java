package com.gym.controller;

import com.gym.dto.AuthResponse;
import com.gym.dto.AuthUserResponse;
import com.gym.dto.RegisterRequest;
import com.gym.dto.UsuarioResponse;
import com.gym.dto.DtoMapper;
import com.gym.security.AuthenticatedUser;
import com.gym.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping({"/api/auth", "/auth"})
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final DtoMapper mapper;

    public AuthController(AuthService authService, DtoMapper mapper) {
        this.authService = authService;
        this.mapper = mapper;
    }

    @GetMapping("/health")
    public AuthResponse health() {
        log.info("Acceso al endpoint health de autenticacion");
        return new AuthResponse("API operativa", "Autenticacion activa con HTTP Basic usando email y password");
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse register(@Valid @RequestBody RegisterRequest request) {
        log.info("Acceso al endpoint register para email={}", request.email());
        return mapper.toUsuarioResponse(authService.registrar(request));
    }

    @GetMapping("/me")
    public AuthUserResponse me(@AuthenticationPrincipal AuthenticatedUser authenticatedUser) {
        log.info("Consulta del usuario autenticado");
        return authService.usuarioAutenticado(authenticatedUser);
    }
}
