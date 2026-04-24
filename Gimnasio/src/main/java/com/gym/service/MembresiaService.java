package com.gym.service;

import com.gym.dto.MembresiaRequest;
import com.gym.exception.ResourceNotFoundException;
import com.gym.model.Membresia;
import com.gym.model.Usuario;
import com.gym.repository.MembresiaRepository;
import com.gym.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MembresiaService {

    private static final Logger log = LoggerFactory.getLogger(MembresiaService.class);

    private final MembresiaRepository membresiaRepository;
    private final UsuarioRepository usuarioRepository;

    public MembresiaService(MembresiaRepository membresiaRepository, UsuarioRepository usuarioRepository) {
        this.membresiaRepository = membresiaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Membresia crear(MembresiaRequest request) {
        Usuario usuario = buscarUsuario(request.usuarioId());

        Membresia membresia = new Membresia();
        membresia.setTipo(request.tipo());
        membresia.setPrecio(request.precio());
        membresia.setDuracionDias(request.duracionDias());
        membresia.setFechaInicio(request.fechaInicio());
        membresia.setFechaFin(request.fechaInicio().plusDays(request.duracionDias()));
        membresia.setUsuario(usuario);

        Membresia guardada = membresiaRepository.save(membresia);
        log.info("Membresia creada con id={} para usuario={}", guardada.getId(), usuario.getId());
        return guardada;
    }

    @Transactional(readOnly = true)
    public List<Membresia> listar(Long usuarioId) {
        return usuarioId == null ? membresiaRepository.findAll() : membresiaRepository.findByUsuarioId(usuarioId);
    }

    @Transactional(readOnly = true)
    public Membresia obtenerPorId(Long id) {
        return membresiaRepository.findDetailedById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membresia no encontrada con id " + id));
    }

    public Membresia actualizar(Long id, MembresiaRequest request) {
        Membresia membresia = obtenerPorId(id);
        Usuario usuario = buscarUsuario(request.usuarioId());

        membresia.setTipo(request.tipo());
        membresia.setPrecio(request.precio());
        membresia.setDuracionDias(request.duracionDias());
        membresia.setFechaInicio(request.fechaInicio());
        membresia.setFechaFin(request.fechaInicio().plusDays(request.duracionDias()));
        membresia.setUsuario(usuario);

        Membresia actualizada = membresiaRepository.save(membresia);
        log.info("Membresia actualizada con id={}", actualizada.getId());
        return actualizada;
    }

    public void eliminar(Long id) {
        membresiaRepository.delete(obtenerPorId(id));
        log.info("Membresia eliminada con id={}", id);
    }

    private Usuario buscarUsuario(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
    }
}
