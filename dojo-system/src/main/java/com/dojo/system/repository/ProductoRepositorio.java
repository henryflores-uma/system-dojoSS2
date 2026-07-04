package com.dojo.system.repository;

import com.dojo.system.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
    List<Producto> findByActivoTrue();
    List<Producto> findByActivoTrueAndCategoria(Producto.CategoriaProducto categoria);
    List<Producto> findByActivoTrueAndSedeId(Long sedeId);
    List<Producto> findByActivoTrueAndSedeIdAndCategoria(Long sedeId, Producto.CategoriaProducto categoria);
}
