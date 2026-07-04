package com.dojo.system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class VentaDTO {
    private Long id; private Long clienteId; private String clienteNombre;
    private BigDecimal total; private List<DetalleVentaDTO> detalles;
    private LocalDateTime creadoEn; private String vendedorNombre;
    private Long vendedorId; private String sedeNombre;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getClienteId() { return clienteId; } public void setClienteId(Long c) { this.clienteId = c; }
    public String getClienteNombre() { return clienteNombre; } public void setClienteNombre(String c) { this.clienteNombre = c; }
    public BigDecimal getTotal() { return total; } public void setTotal(BigDecimal t) { this.total = t; }
    public List<DetalleVentaDTO> getDetalles() { return detalles; } public void setDetalles(List<DetalleVentaDTO> d) { this.detalles = d; }
    public LocalDateTime getCreadoEn() { return creadoEn; } public void setCreadoEn(LocalDateTime c) { this.creadoEn = c; }
    public String getVendedorNombre() { return vendedorNombre; } public void setVendedorNombre(String v) { this.vendedorNombre = v; }
    public Long getVendedorId() { return vendedorId; } public void setVendedorId(Long v) { this.vendedorId = v; }
    public String getSedeNombre() { return sedeNombre; } public void setSedeNombre(String s) { this.sedeNombre = s; }
}
