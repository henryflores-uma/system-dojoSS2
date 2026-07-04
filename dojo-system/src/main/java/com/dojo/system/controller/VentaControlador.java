package com.dojo.system.controller;

import com.dojo.system.dto.VentaDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IVentaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaControlador {

    private final IVentaServicio ventaServicio;
    private final UsuarioRepositorio usuarioRepositorio;

    public VentaControlador(IVentaServicio ventaServicio, UsuarioRepositorio usuarioRepositorio) {
        this.ventaServicio = ventaServicio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @GetMapping
    public ResponseEntity<List<VentaDTO>> listar(Authentication auth) {
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() == Rol.DIRECTOR)
            return ResponseEntity.ok(ventaServicio.listarTodas());
        Long sedeId = usuario.getSede() != null ? usuario.getSede().getId() : null;
        if (sedeId == null) return ResponseEntity.ok(ventaServicio.listarTodas());
        return ResponseEntity.ok(ventaServicio.listarPorSede(sedeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaServicio.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<VentaDTO> registrar(@RequestBody VentaDTO dto, Authentication auth) {
        Long userId = (Long) auth.getDetails();
        return ResponseEntity.ok(ventaServicio.registrar(dto, userId));
    }
}
