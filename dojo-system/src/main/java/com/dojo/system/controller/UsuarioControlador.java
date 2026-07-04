package com.dojo.system.controller;

import com.dojo.system.dto.UsuarioDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.service.IUsuarioServicio;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioControlador {

    private final IUsuarioServicio usuarioServicio;

    public UsuarioControlador(IUsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarTodos() {
        return ResponseEntity.ok(usuarioServicio.listarTodos());
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<List<UsuarioDTO>> listarPorRol(@PathVariable Rol rol) {
        return ResponseEntity.ok(usuarioServicio.listarPorRol(rol));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioServicio.buscarPorId(id));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioDTO> crear(
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "foto", required = false) MultipartFile foto) throws Exception {
        UsuarioDTO dto = new ObjectMapper().readValue(datosJson, UsuarioDTO.class);
        return ResponseEntity.ok(usuarioServicio.crear(dto, foto));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioDTO> actualizar(
            @PathVariable Long id,
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "foto", required = false) MultipartFile foto) throws Exception {
        UsuarioDTO dto = new ObjectMapper().readValue(datosJson, UsuarioDTO.class);
        return ResponseEntity.ok(usuarioServicio.actualizarDatos(id, dto, foto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        usuarioServicio.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
