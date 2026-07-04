package com.dojo.system.dto;

import com.dojo.system.entity.Pago;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PagoDTO {
    private Long id; private Long estudianteId; private String estudianteNombres;
    private BigDecimal monto; private LocalDate fechaPago;
    private int mes; private int anio; private Pago.EstadoPago estado; private String comprobante;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getEstudianteId() { return estudianteId; } public void setEstudianteId(Long e) { this.estudianteId = e; }
    public String getEstudianteNombres() { return estudianteNombres; } public void setEstudianteNombres(String n) { this.estudianteNombres = n; }
    public BigDecimal getMonto() { return monto; } public void setMonto(BigDecimal m) { this.monto = m; }
    public LocalDate getFechaPago() { return fechaPago; } public void setFechaPago(LocalDate f) { this.fechaPago = f; }
    public int getMes() { return mes; } public void setMes(int m) { this.mes = m; }
    public int getAnio() { return anio; } public void setAnio(int a) { this.anio = a; }
    public Pago.EstadoPago getEstado() { return estado; } public void setEstado(Pago.EstadoPago e) { this.estado = e; }
    public String getComprobante() { return comprobante; } public void setComprobante(String c) { this.comprobante = c; }
}
