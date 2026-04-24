package com.gym.repository;

import com.gym.model.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    Optional<Usuario> findByEmail(String email);

    @Query("select distinct u from Usuario u")
    @EntityGraph(attributePaths = {"membresias", "pagos", "rutinasAsignadas", "rutinasCreadas"})
    List<Usuario> findAll();

    @Query("select distinct u from Usuario u where u.id = :id")
    @EntityGraph(attributePaths = {"membresias", "pagos", "rutinasAsignadas", "rutinasCreadas"})
    Optional<Usuario> findDetailedById(@Param("id") Long id);
}
