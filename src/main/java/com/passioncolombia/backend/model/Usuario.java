package com.passioncolombia.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Representa un usuario del sistema con relación a Rol en Passion Colombia.
 */
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 100, message = "El nombre admite máximo 100 caracteres.")
    @Pattern(
    regexp = "^[a-zA-Z áéíóúÁÉÍÓÚñÑ'-]+$",
    message = "El nombre solo puede contener letras y espacios."
)
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @NotBlank(message = "El apellido es obligatorio.")
    @Size(max = 100, message = "El apellido admite máximo 100 caracteres.")
    @Pattern(
    regexp = "^[a-zA-Z áéíóúÁÉÍÓÚñÑ'-]+$",
    message = "El apellido solo puede contener letras y espacios."
)
   @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;
    @NotBlank(message = "El correo electrónico es obligatorio.")
    @Email(message = "Debe ingresar un correo electrónico válido.")
    @Size(max = 120, message = "El correo admite máximo 120 caracteres.")
    @Column(name = "correo", nullable = false, length = 120, unique = true)
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria.")
    @Size(min = 6, max = 255, message = "La contraseña debe tener entre 6 y 255 caracteres.")
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @NotNull(message = "Debe indicar el estado del usuario.")
    @Column(name = "estado", nullable = false)
    private Boolean estado;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @NotNull(message = "Debe asignar un rol al usuario.")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_rol", nullable = false)
    private Rol rol;

    protected Usuario() {
    }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
    public String getApellido() { return apellido; }
public void setApellido(String apellido) { this.apellido = apellido; }
}