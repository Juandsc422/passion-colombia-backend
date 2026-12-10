package com.passioncolombia.backend.service;

import com.passioncolombia.backend.model.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {

    List<Rol> listarTodos();

    Optional<Rol> buscarPorId(Integer idRol);

    Rol guardar(Rol rol);

    Rol actualizar(Integer idRol, Rol rol);

    void eliminar(Integer idRol);
}