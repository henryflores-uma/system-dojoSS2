package com.dojo.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cinturones")
public class Cinturon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    private Integer orden;

    private String descripcion;

    public Cinturon() {}

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre; private String color; private Integer orden; private String descripcion;

        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder color(String color) { this.color = color; return this; }
        public Builder orden(Integer orden) { this.orden = orden; return this; }
        public Builder descripcion(String descripcion) { this.descripcion = descripcion; return this; }
        public Cinturon build() {
            Cinturon c = new Cinturon(); c.nombre = nombre; c.color = color;
            c.orden = orden; c.descripcion = descripcion; return c;
        }
    }
}
