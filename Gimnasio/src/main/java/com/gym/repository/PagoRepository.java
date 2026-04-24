package com.gym.repository;

import com.gym.model.Pago;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    @EntityGraph(attributePaths = {"usuario"})
    List<Pago> findAll();

    @EntityGraph(attributePaths = {"usuario"})
    List<Pago> findByUsuarioIdOrderByFechaDesc(Long usuarioId);

    @EntityGraph(attributePaths = {"usuario"})
    Optional<Pago> findDetailedById(Long id);
}
