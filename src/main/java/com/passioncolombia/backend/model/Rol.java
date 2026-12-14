package com.passioncolombia.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Representa un rol del sistema en la tabla ROL de Passion Colombia.
 */
@Entity
@Table(name = "rol")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol", nullable = false)
    private Integer idRol;

    @NotBlank(message = "El nombre del rol es obligatorio.")
    @Size(max = 50, message = "El nombre del rol admite máximo 50 caracteres.")
    @Pattern(
    regexp = "^[a-zA-Z0-9 áéíóúÁÉÍÓÚñÑ_-]+$",
    message = "El nombre del rol contiene caracteres no permitidos."
)
    @Column(name = "nombre_rol", nullable = false, length = 50, unique = true)
    private String nombreRol;

    @Size(max = 200, message = "La descripción admite máximo 200 caracteres.")
    @Column(name = "descripcion", length = 200)
    private String descripcion;

    @NotNull(message = "Debe indicar el estado del rol.")
    @Column(name = "estado", nullable = false)
    private Boolean estado;

    /** Constructor sin parámetros requerido por JPA. */
    protected Rol() {
    }

    public Integer getIdRol() { return idRol; }
    public void setIdRol(Integer idRol) { this.idRol = idRol; }

    public String getNombreRol() { return nombreRol; }
    public void setNombreRol(String nombreRol) { this.nombreRol = nombreRol; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }
}