package com.dojo.system.dto;

import com.dojo.system.entity.Rol;

public class UsuarioDTO {
    private Long id; private String dni; private String nombres; private String apellidos;
    private String email; private String contrasena; private String telefono;
    private Rol rol; private Long sedeId; private String sedeNombre;
    private String fotoPerfil; private boolean activo;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getDni() { return dni; } public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; } public void setNombres(String n) { this.nombres = n; }
    public String getApellidos() { return apellidos; } public void setApellidos(String a) { this.apellidos = a; }
    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public String getContrasena() { return contrasena; } public void setContrasena(String c) { this.contrasena = c; }
    public String getTelefono() { return telefono; } public void setTelefono(String t) { this.telefono = t; }
    public Rol getRol() { return rol; } public void setRol(Rol r) { this.rol = r; }
    public Long getSedeId() { return sedeId; } public void setSedeId(Long s) { this.sedeId = s; }
    public String getSedeNombre() { return sedeNombre; } public void setSedeNombre(String s) { this.sedeNombre = s; }
    public String getFotoPerfil() { return fotoPerfil; } public void setFotoPerfil(String f) { this.fotoPerfil = f; }
    public boolean isActivo() { return activo; } public void setActivo(boolean a) { this.activo = a; }
}
