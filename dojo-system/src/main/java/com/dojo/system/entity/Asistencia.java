package com.dojo.system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "asistencias")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoAsistencia estado;

    private String observacion;

    @ManyToOne
    @JoinColumn(name = "registrado_por")
    private Usuario registradoPor;

    private LocalDateTime creadoEn;

    public Asistencia() {}

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now();
        if (fecha == null) fecha = LocalDate.now();
    }

    public Long getId() { return id; }
    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public EstadoAsistencia getEstado() { return estado; }
    public void setEstado(EstadoAsistencia estado) { this.estado = estado; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public Usuario getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(Usuario registradoPor) { this.registradoPor = registradoPor; }
    public LocalDateTime getCreadoEn() { return creadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Estudiante estudiante; private LocalDate fecha; private EstadoAsistencia estado;
        private String observacion; private Usuario registradoPor;

        public Builder estudiante(Estudiante e) { this.estudiante = e; return this; }
        public Builder fecha(LocalDate f) { this.fecha = f; return this; }
        public Builder estado(EstadoAsistencia e) { this.estado = e; return this; }
        public Builder observacion(String o) { this.observacion = o; return this; }
        public Builder registradoPor(Usuario u) { this.registradoPor = u; return this; }
        public Asistencia build() {
            Asistencia a = new Asistencia(); a.estudiante = estudiante; a.fecha = fecha;
            a.estado = estado; a.observacion = observacion; a.registradoPor = registradoPor;
            return a;
        }
    }

    public enum EstadoAsistencia { PRESENTE, AUSENTE, TARDANZA, JUSTIFICADO }
}
