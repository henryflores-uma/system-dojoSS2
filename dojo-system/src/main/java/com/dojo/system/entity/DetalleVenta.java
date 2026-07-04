package com.dojo.system.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_ventas")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "venta_id", nullable = false)
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    public DetalleVenta() {}

    public Long getId() { return id; }
    public Venta getVenta() { return venta; }
    public void setVenta(Venta venta) { this.venta = venta; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Venta venta; private Producto producto; private Integer cantidad;
        private BigDecimal precioUnitario; private BigDecimal subtotal;

        public Builder venta(Venta v) { this.venta = v; return this; }
        public Builder producto(Producto p) { this.producto = p; return this; }
        public Builder cantidad(Integer c) { this.cantidad = c; return this; }
        public Builder precioUnitario(BigDecimal p) { this.precioUnitario = p; return this; }
        public Builder subtotal(BigDecimal s) { this.subtotal = s; return this; }
        public DetalleVenta build() {
            DetalleVenta d = new DetalleVenta(); d.venta = venta; d.producto = producto;
            d.cantidad = cantidad; d.precioUnitario = precioUnitario; d.subtotal = subtotal; return d;
        }
    }
}
