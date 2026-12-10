package com.passioncolombia.backend.service;

import com.passioncolombia.backend.model.Rol;
import com.passioncolombia.backend.model.Usuario;
import com.passioncolombia.backend.repository.RolRepository;
import com.passioncolombia.backend.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        if (usuario.getCorreo() != null && usuarioRepository.existsByCorreoIgnoreCase(usuario.getCorreo().trim())) {
            throw new IllegalArgumentException("Ya existe un usuario registrado con ese correo.");
        }
        Integer idRol = (usuario.getRol() != null) ? usuario.getRol().getIdRol() : null;
        if (idRol == null) {
            throw new IllegalArgumentException("Debe indicar un idRol válido para el usuario.");
        }
        Rol rolExistente = rolRepository.findById(idRol)
                .orElseThrow(() -> new IllegalArgumentException("No existe un rol con ID: " + idRol));

        if (usuario.getCorreo() != null) {
            usuario.setCorreo(usuario.getCorreo().trim().toLowerCase());
        }
        usuario.setRol(rolExistente);
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario actualizar(Integer idUsuario, Usuario usuario) {
        Usuario existente = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + idUsuario));

        Integer idRol = (usuario.getRol() != null) ? usuario.getRol().getIdRol() : null;
        if (idRol != null) {
            Rol rolExistente = rolRepository.findById(idRol)
                    .orElseThrow(() -> new IllegalArgumentException("No existe un rol con ID: " + idRol));
            existente.setRol(rolExistente);
        }

        existente.setNombre(usuario.getNombre());
        if (usuario.getCorreo() != null) {
            existente.setCorreo(usuario.getCorreo().trim().toLowerCase());
        }
        if (usuario.getPasswordHash() != null && !usuario.getPasswordHash().isBlank()) {
            existente.setPasswordHash(usuario.getPasswordHash());
        }
        if (usuario.getEstado() != null) {
            existente.setEstado(usuario.getEstado());
        }
        return usuarioRepository.save(existente);
    }

    @Override
    public void eliminar(Integer idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + idUsuario);
        }
        usuarioRepository.deleteById(idUsuario);
    }
}