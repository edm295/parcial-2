package com.gym.service;

import com.gym.dto.PagoRequest;
import com.gym.exception.ResourceNotFoundException;
import com.gym.model.Pago;
import com.gym.model.Usuario;
import com.gym.repository.PagoRepository;
import com.gym.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PagoService {

    private static final Logger log = LoggerFactory.getLogger(PagoService.class);

    private final PagoRepository pagoRepository;
    private final UsuarioRepository usuarioRepository;

    public PagoService(PagoRepository pagoRepository, UsuarioRepository usuarioRepository) {
        this.pagoRepository = pagoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Pago crear(PagoRequest request) {
        Usuario usuario = buscarUsuario(request.usuarioId());

        Pago pago = new Pago();
        pago.setUsuario(usuario);
        pago.setMonto(request.monto());
        pago.setFecha(request.fecha());
        pago.setMetodo(request.metodo());

        Pago guardado = pagoRepository.save(pago);
        log.info("Pago creado con id={} para usuario={}", guardado.getId(), usuario.getId());
        return guardado;
    }

    @Transactional(readOnly = true)
    public List<Pago> listar(Long usuarioId) {
        return usuarioId == null ? pagoRepository.findAll() : pagoRepository.findByUsuarioIdOrderByFechaDesc(usuarioId);
    }

    @Transactional(readOnly = true)
    public Pago obtenerPorId(Long id) {
        return pagoRepository.findDetailedById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con id " + id));
    }

    public Pago actualizar(Long id, PagoRequest request) {
        Pago pago = obtenerPorId(id);
        Usuario usuario = buscarUsuario(request.usuarioId());

        pago.setUsuario(usuario);
        pago.setMonto(request.monto());
        pago.setFecha(request.fecha());
        pago.setMetodo(request.metodo());

        Pago actualizado = pagoRepository.save(pago);
        log.info("Pago actualizado con id={}", actualizado.getId());
        return actualizado;
    }

    public void eliminar(Long id) {
        pagoRepository.delete(obtenerPorId(id));
        log.info("Pago eliminado con id={}", id);
    }

    private Usuario buscarUsuario(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
    }
}
