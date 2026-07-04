package com.dojo.system.controller;

import com.dojo.system.dto.ProductoDTO;
import com.dojo.system.entity.Producto;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IProductoServicio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {

    private final IProductoServicio productoServicio;
    private final UsuarioRepositorio usuarioRepositorio;

    public ProductoControlador(IProductoServicio productoServicio, UsuarioRepositorio usuarioRepositorio) {
        this.productoServicio = productoServicio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listar(
            @RequestParam(required = false) Producto.CategoriaProducto categoria,
            Authentication auth) {
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        boolean esDirector = usuario.getRol() == Rol.DIRECTOR;
        Long sedeId = esDirector ? null : (usuario.getSede() != null ? usuario.getSede().getId() : null);

        if (esDirector) {
            return ResponseEntity.ok(categoria != null
                ? productoServicio.listarPorCategoria(categoria)
                : productoServicio.listarActivos());
        }
        if (sedeId == null) return ResponseEntity.ok(List.of());
        return ResponseEntity.ok(categoria != null
            ? productoServicio.listarPorCategoria(categoria, sedeId)
            : productoServicio.listarActivos(sedeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoServicio.buscarPorId(id));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductoDTO> crear(
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen,
            Authentication auth) throws Exception {
        ProductoDTO dto = new ObjectMapper().readValue(datosJson, ProductoDTO.class);
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() != Rol.DIRECTOR && usuario.getSede() != null)
            dto.setSedeId(usuario.getSede().getId());
        return ResponseEntity.ok(productoServicio.crear(dto, imagen));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductoDTO> actualizar(
            @PathVariable Long id,
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) throws Exception {
        ProductoDTO dto = new ObjectMapper().readValue(datosJson, ProductoDTO.class);
        return ResponseEntity.ok(productoServicio.actualizar(id, dto, imagen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        productoServicio.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
