package com.dojo.system.dto;

import com.dojo.system.entity.Producto;
import java.math.BigDecimal;

public class ProductoDTO {
    private Long id; private String nombre; private String descripcion;
    private BigDecimal precio; private Integer stock;
    private Producto.CategoriaProducto categoria; private String imagen;
    private boolean activo; private Long sedeId;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; } public void setNombre(String n) { this.nombre = n; }
    public String getDescripcion() { return descripcion; } public void setDescripcion(String d) { this.descripcion = d; }
    public BigDecimal getPrecio() { return precio; } public void setPrecio(BigDecimal p) { this.precio = p; }
    public Integer getStock() { return stock; } public void setStock(Integer s) { this.stock = s; }
    public Producto.CategoriaProducto getCategoria() { return categoria; } public void setCategoria(Producto.CategoriaProducto c) { this.categoria = c; }
    public String getImagen() { return imagen; } public void setImagen(String i) { this.imagen = i; }
    public boolean isActivo() { return activo; } public void setActivo(boolean a) { this.activo = a; }
    public Long getSedeId() { return sedeId; } public void setSedeId(Long s) { this.sedeId = s; }
}
