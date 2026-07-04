package com.dojo.system.service.impl;

import com.dojo.system.dto.ProductoDTO;
import com.dojo.system.entity.Producto;
import com.dojo.system.entity.Sede;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.ProductoRepositorio;
import com.dojo.system.repository.SedeRepositorio;
import com.dojo.system.service.ICloudinaryServicio;
import com.dojo.system.service.IProductoServicio;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class ProductoServicio implements IProductoServicio {

    private final ProductoRepositorio productoRepositorio;
    private final SedeRepositorio sedeRepositorio;
    private final ICloudinaryServicio cloudinaryServicio;

    public ProductoServicio(ProductoRepositorio productoRepositorio, SedeRepositorio sedeRepositorio,
                            ICloudinaryServicio cloudinaryServicio) {
        this.productoRepositorio = productoRepositorio;
        this.sedeRepositorio = sedeRepositorio;
        this.cloudinaryServicio = cloudinaryServicio;
    }

    @Override
    public List<ProductoDTO> listarActivos() {
        return productoRepositorio.findByActivoTrue().stream().map(this::toDTO).toList();
    }

    @Override
    public List<ProductoDTO> listarActivos(Long sedeId) {
        return productoRepositorio.findByActivoTrueAndSedeId(sedeId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<ProductoDTO> listarPorCategoria(Producto.CategoriaProducto categoria) {
        return productoRepositorio.findByActivoTrueAndCategoria(categoria).stream().map(this::toDTO).toList();
    }

    @Override
    public List<ProductoDTO> listarPorCategoria(Producto.CategoriaProducto categoria, Long sedeId) {
        return productoRepositorio.findByActivoTrueAndSedeIdAndCategoria(sedeId, categoria).stream().map(this::toDTO).toList();
    }

    @Override
    public ProductoDTO buscarPorId(Long id) {
        return toDTO(obtenerProducto(id));
    }

    @Override
    public ProductoDTO crear(ProductoDTO dto, MultipartFile imagen) {
        Sede sede = dto.getSedeId() != null ? sedeRepositorio.findById(dto.getSedeId()).orElse(null) : null;
        Producto producto = Producto.builder()
            .nombre(dto.getNombre())
            .descripcion(dto.getDescripcion())
            .precio(dto.getPrecio())
            .stock(dto.getStock())
            .categoria(dto.getCategoria())
            .sede(sede)
            .activo(true)
            .build();

        if (imagen != null && !imagen.isEmpty())
            producto.setImagen(cloudinaryServicio.subirImagen(imagen, "productos"));

        return toDTO(productoRepositorio.save(producto));
    }

    @Override
    public ProductoDTO actualizar(Long id, ProductoDTO dto, MultipartFile imagen) {
        Producto producto = obtenerProducto(id);

        if (dto.getNombre() != null) producto.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) producto.setDescripcion(dto.getDescripcion());
        if (dto.getPrecio() != null) producto.setPrecio(dto.getPrecio());
        if (dto.getStock() != null) producto.setStock(dto.getStock());
        if (dto.getCategoria() != null) producto.setCategoria(dto.getCategoria());
        if (imagen != null && !imagen.isEmpty())
            producto.setImagen(cloudinaryServicio.subirImagen(imagen, "productos"));

        return toDTO(productoRepositorio.save(producto));
    }

    @Override
    public void desactivar(Long id) {
        Producto producto = obtenerProducto(id);
        producto.setActivo(false);
        productoRepositorio.save(producto);
    }

    private Producto obtenerProducto(Long id) {
        return productoRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));
    }

    private ProductoDTO toDTO(Producto p) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecio(p.getPrecio());
        dto.setStock(p.getStock());
        dto.setCategoria(p.getCategoria());
        dto.setImagen(p.getImagen());
        dto.setActivo(p.isActivo());
        if (p.getSede() != null) dto.setSedeId(p.getSede().getId());
        return dto;
    }
}
