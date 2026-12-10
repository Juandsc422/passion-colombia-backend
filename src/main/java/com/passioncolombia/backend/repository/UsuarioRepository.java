package com.passioncolombia.backend.repository;

import com.passioncolombia.backend.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acceso a datos para la entidad Usuario mediante Spring Data JPA.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByCorreoIgnoreCase(String correo);

    boolean existsByCorreoIgnoreCase(String correo);

    List<Usuario> findByRol_IdRol(Integer idRol);

    List<Usuario> findByEstado(Boolean estado);
}