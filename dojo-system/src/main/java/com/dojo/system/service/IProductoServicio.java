package com.dojo.system.service;

import com.dojo.system.dto.ProductoDTO;
import com.dojo.system.entity.Producto;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface IProductoServicio {
    List<ProductoDTO> listarActivos();
    List<ProductoDTO> listarActivos(Long sedeId);
    List<ProductoDTO> listarPorCategoria(Producto.CategoriaProducto categoria);
    List<ProductoDTO> listarPorCategoria(Producto.CategoriaProducto categoria, Long sedeId);
    ProductoDTO buscarPorId(Long id);
    ProductoDTO crear(ProductoDTO dto, MultipartFile imagen);
    ProductoDTO actualizar(Long id, ProductoDTO dto, MultipartFile imagen);
    void desactivar(Long id);
}
