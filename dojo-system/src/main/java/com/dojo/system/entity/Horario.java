package com.dojo.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "horarios")
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String diasSemana;

    @Column(nullable = false)
    private String horaInicio;

    @Column(nullable = false)
    private String horaFin;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Usuario instructor;

    @ManyToOne
    @JoinColumn(name = "sede_id")
    private Sede sede;

    private String descripcion;
    private boolean activo = true;

    public Horario() {}

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDiasSemana() { return diasSemana; }
    public void setDiasSemana(String d) { this.diasSemana = d; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String h) { this.horaInicio = h; }
    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String h) { this.horaFin = h; }
    public Usuario getInstructor() { return instructor; }
    public void setInstructor(Usuario instructor) { this.instructor = instructor; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { this.descripcion = d; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean a) { this.activo = a; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre; private String diasSemana; private String horaInicio;
        private String horaFin; private Usuario instructor; private Sede sede;
        private String descripcion; private boolean activo = true;

        public Builder nombre(String n) { this.nombre = n; return this; }
        public Builder diasSemana(String d) { this.diasSemana = d; return this; }
        public Builder horaInicio(String h) { this.horaInicio = h; return this; }
        public Builder horaFin(String h) { this.horaFin = h; return this; }
        public Builder instructor(Usuario i) { this.instructor = i; return this; }
        public Builder sede(Sede s) { this.sede = s; return this; }
        public Builder descripcion(String d) { this.descripcion = d; return this; }
        public Builder activo(boolean a) { this.activo = a; return this; }
        public Horario build() {
            Horario h = new Horario(); h.nombre = nombre; h.diasSemana = diasSemana;
            h.horaInicio = horaInicio; h.horaFin = horaFin; h.instructor = instructor;
            h.sede = sede; h.descripcion = descripcion; h.activo = activo;
            return h;
        }
    }
}
