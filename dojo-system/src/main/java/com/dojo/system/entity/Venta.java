package com.dojo.system.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vendedor_id", nullable = false)
    private Usuario vendedor;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Usuario cliente;

    @ManyToOne
    @JoinColumn(name = "sede_id")
    private Sede sede;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<DetalleVenta> detalles;

    private LocalDateTime creadoEn;

    public Venta() {}

    @PrePersist
    protected void onCreate() { creadoEn = LocalDateTime.now(); }

    public Long getId() { return id; }
    public Usuario getVendedor() { return vendedor; }
    public void setVendedor(Usuario vendedor) { this.vendedor = vendedor; }
    public Usuario getCliente() { return cliente; }
    public void setCliente(Usuario cliente) { this.cliente = cliente; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public List<DetalleVenta> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleVenta> detalles) { this.detalles = detalles; }
    public LocalDateTime getCreadoEn() { return creadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Usuario vendedor; private Usuario cliente; private Sede sede; private BigDecimal total;

        public Builder vendedor(Usuario vendedor) { this.vendedor = vendedor; return this; }
        public Builder cliente(Usuario cliente) { this.cliente = cliente; return this; }
        public Builder sede(Sede sede) { this.sede = sede; return this; }
        public Builder total(BigDecimal total) { this.total = total; return this; }
        public Venta build() {
            Venta v = new Venta(); v.vendedor = vendedor; v.cliente = cliente;
            v.sede = sede; v.total = total;
            return v;
        }
    }
}
