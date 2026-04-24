package com.gym.service;

import com.gym.dto.RutinaRequest;
import com.gym.exception.BusinessException;
import com.gym.exception.ResourceNotFoundException;
import com.gym.model.Rutina;
import com.gym.model.Usuario;
import com.gym.repository.RutinaRepository;
import com.gym.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RutinaService {

    private static final Logger log = LoggerFactory.getLogger(RutinaService.class);

    private final RutinaRepository rutinaRepository;
    private final UsuarioRepository usuarioRepository;

    public RutinaService(RutinaRepository rutinaRepository, UsuarioRepository usuarioRepository) {
        this.rutinaRepository = rutinaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Rutina crear(RutinaRequest request) {
        Usuario usuario = buscarUsuario(request.usuarioId());
        Usuario entrenador = buscarUsuario(request.entrenadorId());
        validarEntrenador(entrenador);

        Rutina rutina = new Rutina();
        rutina.setUsuario(usuario);
        rutina.setEntrenador(entrenador);
        rutina.setNombre(request.nombre());
        rutina.setDescripcion(request.descripcion());

        Rutina guardada = rutinaRepository.save(rutina);
        log.info("Rutina creada con id={} para usuario={} por entrenador={}",
                guardada.getId(), usuario.getId(), entrenador.getId());
        return guardada;
    }

    @Transactional(readOnly = true)
    public List<Rutina> listar(Long usuarioId, Long entrenadorId) {
        if (usuarioId != null) {
            return rutinaRepository.findByUsuarioId(usuarioId);
        }
        if (entrenadorId != null) {
            return rutinaRepository.findByEntrenadorId(entrenadorId);
        }
        return rutinaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Rutina obtenerPorId(Long id) {
        return rutinaRepository.findDetailedById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rutina no encontrada con id " + id));
    }

    public Rutina actualizar(Long id, RutinaRequest request) {
        Rutina rutina = obtenerPorId(id);
        Usuario usuario = buscarUsuario(request.usuarioId());
        Usuario entrenador = buscarUsuario(request.entrenadorId());
        validarEntrenador(entrenador);

        rutina.setUsuario(usuario);
        rutina.setEntrenador(entrenador);
        rutina.setNombre(request.nombre());
        rutina.setDescripcion(request.descripcion());

        Rutina actualizada = rutinaRepository.save(rutina);
        log.info("Rutina actualizada con id={}", actualizada.getId());
        return actualizada;
    }

    public void eliminar(Long id) {
        rutinaRepository.delete(obtenerPorId(id));
        log.info("Rutina eliminada con id={}", id);
    }

    private Usuario buscarUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + id));
    }

    private void validarEntrenador(Usuario entrenador) {
        if (entrenador.getRol() != Usuario.Rol.ENTRENADOR) {
            throw new BusinessException("El usuario " + entrenador.getId() + " no tiene rol ENTRENADOR");
        }
    }
}
