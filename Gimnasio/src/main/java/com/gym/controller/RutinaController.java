package com.gym.controller;

import com.gym.dto.DtoMapper;
import com.gym.dto.RutinaRequest;
import com.gym.dto.RutinaResponse;
import com.gym.service.RutinaService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rutinas")
public class RutinaController {

    private static final Logger log = LoggerFactory.getLogger(RutinaController.class);

    private final RutinaService rutinaService;
    private final DtoMapper mapper;

    public RutinaController(RutinaService rutinaService, DtoMapper mapper) {
        this.rutinaService = rutinaService;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public RutinaResponse crear(@Valid @RequestBody RutinaRequest request) {
        log.info("POST /api/rutinas usuarioId={} entrenadorId={}", request.usuarioId(), request.entrenadorId());
        return mapper.toRutinaResponse(rutinaService.crear(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR','USUARIO')")
    public List<RutinaResponse> listar(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) Long entrenadorId
    ) {
        log.info("GET /api/rutinas usuarioId={} entrenadorId={}", usuarioId, entrenadorId);
        return rutinaService.listar(usuarioId, entrenadorId).stream().map(mapper::toRutinaResponse).toList();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR','USUARIO')")
    public RutinaResponse obtener(@PathVariable Long id) {
        log.info("GET /api/rutinas/{}", id);
        return mapper.toRutinaResponse(rutinaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public RutinaResponse actualizar(@PathVariable Long id, @Valid @RequestBody RutinaRequest request) {
        log.info("PUT /api/rutinas/{}", id);
        return mapper.toRutinaResponse(rutinaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public void eliminar(@PathVariable Long id) {
        log.info("DELETE /api/rutinas/{}", id);
        rutinaService.eliminar(id);
    }
}
