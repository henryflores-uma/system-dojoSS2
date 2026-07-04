package com.dojo.system.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EstudianteDTO {
    private Long id; private Long usuarioId; private String dni; private String nombres;
    private String apellidos; private String email; private String telefono;
    private Long cinturonId; private String cinturonNombre; private String cinturonColor;
    private Long horarioId; private String horarioNombre; private LocalDate fechaInscripcion;
    private String foto; private boolean activo; private boolean alDia; private Long sedeId;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getUsuarioId() { return usuarioId; } public void setUsuarioId(Long u) { this.usuarioId = u; }
    public String getDni() { return dni; } public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; } public void setNombres(String n) { this.nombres = n; }
    public String getApellidos() { return apellidos; } public void setApellidos(String a) { this.apellidos = a; }
    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public String getTelefono() { return telefono; } public void setTelefono(String t) { this.telefono = t; }
    public Long getCinturonId() { return cinturonId; } public void setCinturonId(Long c) { this.cinturonId = c; }
    public String getCinturonNombre() { return cinturonNombre; } public void setCinturonNombre(String c) { this.cinturonNombre = c; }
    public String getCinturonColor() { return cinturonColor; } public void setCinturonColor(String c) { this.cinturonColor = c; }
    public Long getHorarioId() { return horarioId; } public void setHorarioId(Long h) { this.horarioId = h; }
    public String getHorarioNombre() { return horarioNombre; } public void setHorarioNombre(String h) { this.horarioNombre = h; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; } public void setFechaInscripcion(LocalDate f) { this.fechaInscripcion = f; }
    public String getFoto() { return foto; } public void setFoto(String f) { this.foto = f; }
    public boolean isActivo() { return activo; } public void setActivo(boolean a) { this.activo = a; }
    public boolean isAlDia() { return alDia; } public void setAlDia(boolean a) { this.alDia = a; }
    public Long getSedeId() { return sedeId; } public void setSedeId(Long s) { this.sedeId = s; }
}
