package com.dojo.system.dto;

import java.math.BigDecimal;

public class DetalleVentaDTO {
    private Long productoId; private String productoNombre;
    private Integer cantidad; private BigDecimal precioUnitario; private BigDecimal subtotal;

    public Long getProductoId() { return productoId; } public void setProductoId(Long p) { this.productoId = p; }
    public String getProductoNombre() { return productoNombre; } public void setProductoNombre(String p) { this.productoNombre = p; }
    public Integer getCantidad() { return cantidad; } public void setCantidad(Integer c) { this.cantidad = c; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; } public void setPrecioUnitario(BigDecimal p) { this.precioUnitario = p; }
    public BigDecimal getSubtotal() { return subtotal; } public void setSubtotal(BigDecimal s) { this.subtotal = s; }
}
