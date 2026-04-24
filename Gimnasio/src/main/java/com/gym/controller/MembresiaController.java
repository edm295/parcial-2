package com.gym.controller;

import com.gym.dto.DtoMapper;
import com.gym.dto.MembresiaRequest;
import com.gym.dto.MembresiaResponse;
import com.gym.service.MembresiaService;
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
@RequestMapping("/api/membresias")
public class MembresiaController {

    private static final Logger log = LoggerFactory.getLogger(MembresiaController.class);

    private final MembresiaService membresiaService;
    private final DtoMapper mapper;

    public MembresiaController(MembresiaService membresiaService, DtoMapper mapper) {
        this.membresiaService = membresiaService;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public MembresiaResponse crear(@Valid @RequestBody MembresiaRequest request) {
        log.info("POST /api/membresias para usuarioId={}", request.usuarioId());
        return mapper.toMembresiaResponse(membresiaService.crear(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public List<MembresiaResponse> listar(@RequestParam(required = false) Long usuarioId) {
        log.info("GET /api/membresias usuarioId={}", usuarioId);
        return membresiaService.listar(usuarioId).stream().map(mapper::toMembresiaResponse).toList();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public MembresiaResponse obtener(@PathVariable Long id) {
        log.info("GET /api/membresias/{}", id);
        return mapper.toMembresiaResponse(membresiaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public MembresiaResponse actualizar(@PathVariable Long id, @Valid @RequestBody MembresiaRequest request) {
        log.info("PUT /api/membresias/{}", id);
        return mapper.toMembresiaResponse(membresiaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN','ENTRENADOR')")
    public void eliminar(@PathVariable Long id) {
        log.info("DELETE /api/membresias/{}", id);
        membresiaService.eliminar(id);
    }
}
