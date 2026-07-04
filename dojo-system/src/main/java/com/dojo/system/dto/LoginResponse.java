package com.dojo.system.dto;

import com.dojo.system.entity.Rol;

public class LoginResponse {
    private String token; private Long id; private String nombres; private String apellidos;
    private String email; private Rol rol; private String fotoPerfil; private String sedeNombre;

    public LoginResponse(String token, Long id, String nombres, String apellidos,
                         String email, Rol rol, String fotoPerfil, String sedeNombre) {
        this.token = token; this.id = id; this.nombres = nombres; this.apellidos = apellidos;
        this.email = email; this.rol = rol; this.fotoPerfil = fotoPerfil; this.sedeNombre = sedeNombre;
    }

    public String getToken() { return token; }
    public Long getId() { return id; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getEmail() { return email; }
    public Rol getRol() { return rol; }
    public String getFotoPerfil() { return fotoPerfil; }
    public String getSedeNombre() { return sedeNombre; }
}
