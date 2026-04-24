package com.gym.repository;

import com.gym.model.Rutina;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RutinaRepository extends JpaRepository<Rutina, Long> {

    @EntityGraph(attributePaths = {"usuario", "entrenador"})
    List<Rutina> findAll();

    @EntityGraph(attributePaths = {"usuario", "entrenador"})
    List<Rutina> findByUsuarioId(Long usuarioId);

    @EntityGraph(attributePaths = {"usuario", "entrenador"})
    List<Rutina> findByEntrenadorId(Long entrenadorId);

    @EntityGraph(attributePaths = {"usuario", "entrenador"})
    Optional<Rutina> findDetailedById(Long id);
}
