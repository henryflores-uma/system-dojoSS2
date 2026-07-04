package com.dojo.system.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoriaProducto categoria;

    private String imagen;

    @ManyToOne
    @JoinColumn(name = "sede_id")
    private Sede sede;

    @Column(nullable = false)
    private boolean activo = true;

    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;

    public Producto() {}

    @PrePersist
    protected void onCreate() { creadoEn = LocalDateTime.now(); actualizadoEn = LocalDateTime.now(); }

    @PreUpdate
    protected void onUpdate() { actualizadoEn = LocalDateTime.now(); }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre; private String descripcion; private BigDecimal precio;
        private Integer stock; private CategoriaProducto categoria; private String imagen;
        private Sede sede; private boolean activo = true;

        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder descripcion(String descripcion) { this.descripcion = descripcion; return this; }
        public Builder precio(BigDecimal precio) { this.precio = precio; return this; }
        public Builder stock(Integer stock) { this.stock = stock; return this; }
        public Builder categoria(CategoriaProducto categoria) { this.categoria = categoria; return this; }
        public Builder imagen(String imagen) { this.imagen = imagen; return this; }
        public Builder sede(Sede sede) { this.sede = sede; return this; }
        public Builder activo(boolean activo) { this.activo = activo; return this; }
        public Producto build() {
            Producto p = new Producto(); p.nombre = nombre; p.descripcion = descripcion;
            p.precio = precio; p.stock = stock; p.categoria = categoria; p.imagen = imagen;
            p.sede = sede; p.activo = activo;
            return p;
        }
    }

    public enum CategoriaProducto {
        ROPA_ENTRENAMIENTO, PROTECCIONES, ARMAS, ACCESORIOS, BEBIDAS, SUPLEMENTOS, OTRO
    }
}
