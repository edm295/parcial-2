package com.gym.repository;

import com.gym.model.Membresia;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MembresiaRepository extends JpaRepository<Membresia, Long> {

    @EntityGraph(attributePaths = {"usuario"})
    List<Membresia> findAll();

    @EntityGraph(attributePaths = {"usuario"})
    List<Membresia> findByUsuarioId(Long usuarioId);

    @EntityGraph(attributePaths = {"usuario"})
    Optional<Membresia> findDetailedById(Long id);
}
