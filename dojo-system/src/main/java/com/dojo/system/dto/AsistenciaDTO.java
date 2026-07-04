package com.dojo.system.dto;

import com.dojo.system.entity.Asistencia;
import java.time.LocalDate;

public class AsistenciaDTO {
    private Long id; private Long estudianteId; private String estudianteNombres;
    private String estudianteApellidos; private LocalDate fecha;
    private Asistencia.EstadoAsistencia estado; private String observacion;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getEstudianteId() { return estudianteId; } public void setEstudianteId(Long e) { this.estudianteId = e; }
    public String getEstudianteNombres() { return estudianteNombres; } public void setEstudianteNombres(String n) { this.estudianteNombres = n; }
    public String getEstudianteApellidos() { return estudianteApellidos; } public void setEstudianteApellidos(String a) { this.estudianteApellidos = a; }
    public LocalDate getFecha() { return fecha; } public void setFecha(LocalDate f) { this.fecha = f; }
    public Asistencia.EstadoAsistencia getEstado() { return estado; } public void setEstado(Asistencia.EstadoAsistencia e) { this.estado = e; }
    public String getObservacion() { return observacion; } public void setObservacion(String o) { this.observacion = o; }
}
