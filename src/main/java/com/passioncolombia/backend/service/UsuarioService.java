package com.passioncolombia.backend.service;

import com.passioncolombia.backend.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listarTodos();

    Optional<Usuario> buscarPorId(Integer idUsuario);

    Usuario guardar(Usuario usuario);

    Usuario actualizar(Integer idUsuario, Usuario usuario);

    void eliminar(Integer idUsuario);
}