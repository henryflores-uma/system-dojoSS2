package com.dojo.system.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 8)
    private String dni;

    @Column(nullable = false)
    private String nombres;

    @Column(nullable = false)
    private String apellidos;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String contrasena;

    @Column(nullable = false)
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @ManyToOne
    @JoinColumn(name = "sede_id")
    private Sede sede;

    private String fotoPerfil;

    @Column(nullable = false)
    private boolean activo = true;

    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;

    public Usuario() {}

    @PrePersist
    protected void onCreate() { creadoEn = LocalDateTime.now(); actualizadoEn = LocalDateTime.now(); }

    @PreUpdate
    protected void onUpdate() { actualizadoEn = LocalDateTime.now(); }

    public Long getId() { return id; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String n) { this.nombres = n; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String a) { this.apellidos = a; }
    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String c) { this.contrasena = c; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String t) { this.telefono = t; }
    public Rol getRol() { return rol; }
    public void setRol(Rol r) { this.rol = r; }
    public Sede getSede() { return sede; }
    public void setSede(Sede s) { this.sede = s; }
    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String f) { this.fotoPerfil = f; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean a) { this.activo = a; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id; private String dni; private String nombres; private String apellidos;
        private String email; private String contrasena; private String telefono;
        private Rol rol; private Sede sede; private String fotoPerfil; private boolean activo = true;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder dni(String dni) { this.dni = dni; return this; }
        public Builder nombres(String n) { this.nombres = n; return this; }
        public Builder apellidos(String a) { this.apellidos = a; return this; }
        public Builder email(String e) { this.email = e; return this; }
        public Builder contrasena(String c) { this.contrasena = c; return this; }
        public Builder telefono(String t) { this.telefono = t; return this; }
        public Builder rol(Rol r) { this.rol = r; return this; }
        public Builder sede(Sede s) { this.sede = s; return this; }
        public Builder fotoPerfil(String f) { this.fotoPerfil = f; return this; }
        public Builder activo(boolean a) { this.activo = a; return this; }
        public Usuario build() {
            Usuario u = new Usuario(); u.id = id; u.dni = dni; u.nombres = nombres;
            u.apellidos = apellidos; u.email = email; u.contrasena = contrasena;
            u.telefono = telefono; u.rol = rol; u.sede = sede;
            u.fotoPerfil = fotoPerfil; u.activo = activo;
            return u;
        }
    }
}
