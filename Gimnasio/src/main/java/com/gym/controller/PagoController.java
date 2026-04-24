package com.gym.controller;

import com.gym.dto.DtoMapper;
import com.gym.dto.PagoRequest;
import com.gym.dto.PagoResponse;
import com.gym.service.PagoService;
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
@RequestMapping("/api/pagos")
public class PagoController {

    private static final Logger log = LoggerFactory.getLogger(PagoController.class);

    private final PagoService pagoService;
    private final DtoMapper mapper;

    public PagoController(PagoService pagoService, DtoMapper mapper) {
        this.pagoService = pagoService;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','USUARIO')")
    public PagoResponse crear(@Valid @RequestBody PagoRequest request) {
        log.info("POST /api/pagos para usuarioId={}", request.usuarioId());
        return mapper.toPagoResponse(pagoService.crear(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USUARIO')")
    public List<PagoResponse> listar(@RequestParam(required = false) Long usuarioId) {
        log.info("GET /api/pagos usuarioId={}", usuarioId);
        return pagoService.listar(usuarioId).stream().map(mapper::toPagoResponse).toList();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USUARIO')")
    public PagoResponse obtener(@PathVariable Long id) {
        log.info("GET /api/pagos/{}", id);
        return mapper.toPagoResponse(pagoService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USUARIO')")
    public PagoResponse actualizar(@PathVariable Long id, @Valid @RequestBody PagoRequest request) {
        log.info("PUT /api/pagos/{}", id);
        return mapper.toPagoResponse(pagoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void eliminar(@PathVariable Long id) {
        log.info("DELETE /api/pagos/{}", id);
        pagoService.eliminar(id);
    }
}
