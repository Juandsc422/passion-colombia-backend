package com.passioncolombia.backend.repository;

import com.passioncolombia.backend.model.Rol;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Integer> {

    boolean existsByNombreRolIgnoreCase(String nombreRol);

    List<Rol> findByEstado(Boolean estado);
}