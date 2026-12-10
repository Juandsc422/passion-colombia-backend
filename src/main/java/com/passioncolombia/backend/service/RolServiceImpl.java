package com.passioncolombia.backend.service;

import com.passioncolombia.backend.model.Rol;
import com.passioncolombia.backend.repository.RolRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> listarTodos() {
        return rolRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Rol> buscarPorId(Integer idRol) {
        return rolRepository.findById(idRol);
    }

    @Override
    public Rol guardar(Rol rol) {
        if (rol.getNombreRol() != null && rolRepository.existsByNombreRolIgnoreCase(rol.getNombreRol().trim())) {
            throw new IllegalArgumentException("Ya existe un rol con ese nombre.");
        }
        if (rol.getNombreRol() != null) {
            rol.setNombreRol(rol.getNombreRol().trim());
        }
        return rolRepository.save(rol);
    }

    @Override
    public Rol actualizar(Integer idRol, Rol rol) {
        Rol existente = rolRepository.findById(idRol)
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado con ID: " + idRol));
        if (rol.getNombreRol() != null) {
            existente.setNombreRol(rol.getNombreRol().trim());
        }
        existente.setDescripcion(rol.getDescripcion());
        if (rol.getEstado() != null) {
            existente.setEstado(rol.getEstado());
        }
        return rolRepository.save(existente);
    }

    @Override
    public void eliminar(Integer idRol) {
        if (!rolRepository.existsById(idRol)) {
            throw new IllegalArgumentException("Rol no encontrado con ID: " + idRol);
        }
        rolRepository.deleteById(idRol);
    }
}
