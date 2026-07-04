package com.dojo.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sedes")
public class Sede {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String direccion;

    private String telefono;

    @Column(nullable = false)
    private boolean activo = true;

    public Sede() {}

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre; private String direccion; private String telefono; private boolean activo = true;
        public Builder nombre(String n) { this.nombre = n; return this; }
        public Builder direccion(String d) { this.direccion = d; return this; }
        public Builder telefono(String t) { this.telefono = t; return this; }
        public Builder activo(boolean a) { this.activo = a; return this; }
        public Sede build() {
            Sede s = new Sede(); s.nombre = nombre; s.direccion = direccion;
            s.telefono = telefono; s.activo = activo; return s;
        }
    }
}
