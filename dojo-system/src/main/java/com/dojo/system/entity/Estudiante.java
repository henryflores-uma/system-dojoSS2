package com.dojo.system.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", unique = true, nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "cinturon_id")
    private Cinturon cinturon;

    @ManyToOne
    @JoinColumn(name = "horario_id")
    private Horario horario;

    private LocalDate fechaInscripcion;
    private String foto;

    @Column(nullable = false)
    private boolean activo = true;

    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;

    public Estudiante() {}

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now(); actualizadoEn = LocalDateTime.now();
        if (fechaInscripcion == null) fechaInscripcion = LocalDate.now();
    }

    @PreUpdate
    protected void onUpdate() { actualizadoEn = LocalDateTime.now(); }

    public Long getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Cinturon getCinturon() { return cinturon; }
    public void setCinturon(Cinturon cinturon) { this.cinturon = cinturon; }
    public Horario getHorario() { return horario; }
    public void setHorario(Horario horario) { this.horario = horario; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Usuario usuario; private Cinturon cinturon; private Horario horario;
        private LocalDate fechaInscripcion; private String foto; private boolean activo = true;

        public Builder usuario(Usuario usuario) { this.usuario = usuario; return this; }
        public Builder cinturon(Cinturon cinturon) { this.cinturon = cinturon; return this; }
        public Builder horario(Horario horario) { this.horario = horario; return this; }
        public Builder fechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; return this; }
        public Builder foto(String foto) { this.foto = foto; return this; }
        public Builder activo(boolean activo) { this.activo = activo; return this; }
        public Estudiante build() {
            Estudiante e = new Estudiante(); e.usuario = usuario; e.cinturon = cinturon;
            e.horario = horario; e.fechaInscripcion = fechaInscripcion; e.foto = foto; e.activo = activo;
            return e;
        }
    }
}
