package com.gym.service;

import com.gym.dto.UsuarioRequest;
import com.gym.exception.ResourceNotFoundException;
import com.gym.exception.UsuarioYaExisteException;
import com.gym.model.Usuario;
import com.gym.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario crear(UsuarioRequest request) {
        validarEmailDisponible(request.email(), null);

        Usuario usuario = new Usuario();
        aplicarCambios(usuario, request, true);
        Usuario guardado = usuarioRepository.save(usuario);
        log.info("Usuario creado con id={} y email={}", guardado.getId(), guardado.getEmail());
        return guardado;
    }

    @Transactional(readOnly = true)
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findDetailedById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + id));
    }

    public Usuario actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = obtenerPorId(id);
        validarEmailDisponible(request.email(), id);
        aplicarCambios(usuario, request, false);
        Usuario actualizado = usuarioRepository.save(usuario);
        log.info("Usuario actualizado con id={}", actualizado.getId());
        return actualizado;
    }

    public void eliminar(Long id) {
        Usuario usuario = obtenerPorId(id);
        usuarioRepository.delete(usuario);
        log.info("Usuario eliminado con id={}", id);
    }

    private void validarEmailDisponible(String email, Long usuarioId) {
        boolean existe = usuarioId == null
                ? usuarioRepository.existsByEmail(email)
                : usuarioRepository.existsByEmailAndIdNot(email, usuarioId);

        if (existe) {
            log.warn("Intento de registrar/actualizar usuario con email duplicado={}", email);
            throw new UsuarioYaExisteException("Ya existe un usuario con el email " + email);
        }
    }

    private void aplicarCambios(Usuario usuario, UsuarioRequest request, boolean encodePassword) {
        usuario.setNombre(request.nombre());
        usuario.setEmail(request.email());
        usuario.setRol(request.rol());
        usuario.setPassword(encodePassword || request.password() != null && !request.password().isBlank()
                ? passwordEncoder.encode(request.password())
                : usuario.getPassword());
    }
}
