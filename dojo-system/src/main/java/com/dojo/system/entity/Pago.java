package com.dojo.system.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Column(nullable = false)
    private LocalDate fechaPago;

    @Column(nullable = false)
    private Integer mes;

    @Column(nullable = false)
    private Integer anio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPago estado;

    private String comprobante;

    @ManyToOne
    @JoinColumn(name = "registrado_por")
    private Usuario registradoPor;

    private LocalDateTime creadoEn;

    public Pago() {}

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now();
        if (fechaPago == null) fechaPago = LocalDate.now();
    }

    public Long getId() { return id; }
    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
    public Integer getMes() { return mes; }
    public void setMes(Integer mes) { this.mes = mes; }
    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }
    public EstadoPago getEstado() { return estado; }
    public void setEstado(EstadoPago estado) { this.estado = estado; }
    public String getComprobante() { return comprobante; }
    public void setComprobante(String comprobante) { this.comprobante = comprobante; }
    public Usuario getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(Usuario registradoPor) { this.registradoPor = registradoPor; }
    public LocalDateTime getCreadoEn() { return creadoEn; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Estudiante estudiante; private BigDecimal monto; private LocalDate fechaPago;
        private Integer mes; private Integer anio; private EstadoPago estado;
        private String comprobante; private Usuario registradoPor;

        public Builder estudiante(Estudiante e) { this.estudiante = e; return this; }
        public Builder monto(BigDecimal m) { this.monto = m; return this; }
        public Builder fechaPago(LocalDate f) { this.fechaPago = f; return this; }
        public Builder mes(Integer m) { this.mes = m; return this; }
        public Builder anio(Integer a) { this.anio = a; return this; }
        public Builder estado(EstadoPago e) { this.estado = e; return this; }
        public Builder comprobante(String c) { this.comprobante = c; return this; }
        public Builder registradoPor(Usuario u) { this.registradoPor = u; return this; }
        public Pago build() {
            Pago p = new Pago(); p.estudiante = estudiante; p.monto = monto;
            p.fechaPago = fechaPago; p.mes = mes; p.anio = anio; p.estado = estado;
            p.comprobante = comprobante; p.registradoPor = registradoPor; return p;
        }
    }

    public enum EstadoPago { PAGADO, PENDIENTE, VENCIDO }
}
