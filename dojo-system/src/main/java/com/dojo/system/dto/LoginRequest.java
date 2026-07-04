package com.dojo.system.dto;

public class LoginRequest {
    private String email;
    private String contrasena;

    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public String getContrasena() { return contrasena; } public void setContrasena(String c) { this.contrasena = c; }
}
