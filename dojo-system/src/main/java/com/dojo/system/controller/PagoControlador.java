package com.dojo.system.controller;

import com.dojo.system.dto.PagoDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IPagoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoControlador {

    private final IPagoServicio pagoServicio;
    private final UsuarioRepositorio usuarioRepositorio;

    public PagoControlador(IPagoServicio pagoServicio, UsuarioRepositorio usuarioRepositorio) {
        this.pagoServicio = pagoServicio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @GetMapping("/estudiante/{id}")
    public ResponseEntity<List<PagoDTO>> porEstudiante(@PathVariable Long id) {
        return ResponseEntity.ok(pagoServicio.listarPorEstudiante(id));
    }

    @GetMapping("/mes/{mes}/anio/{anio}")
    public ResponseEntity<List<PagoDTO>> porMes(@PathVariable int mes, @PathVariable int anio,
            @RequestParam(required = false) Long sedeId,
            Authentication auth) {
        if (sedeId != null)
            return ResponseEntity.ok(pagoServicio.listarPorMesAnioYSede(mes, anio, sedeId));
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() == Rol.DIRECTOR)
            return ResponseEntity.ok(pagoServicio.listarPorMesAnio(mes, anio));
        Long userSedeId = usuario.getSede() != null ? usuario.getSede().getId() : null;
        if (userSedeId == null) return ResponseEntity.ok(pagoServicio.listarPorMesAnio(mes, anio));
        return ResponseEntity.ok(pagoServicio.listarPorMesAnioYSede(mes, anio, userSedeId));
    }

    @GetMapping("/estudiante/{id}/estado")
    public ResponseEntity<Boolean> estadoPago(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int mes,
            @RequestParam(defaultValue = "0") int anio) {
        LocalDate hoy = LocalDate.now();
        return ResponseEntity.ok(pagoServicio.estaAlDia(id,
            mes == 0 ? hoy.getMonthValue() : mes,
            anio == 0 ? hoy.getYear() : anio));
    }

    @PostMapping
    public ResponseEntity<PagoDTO> registrar(@RequestBody PagoDTO dto, Authentication auth) {
        Long userId = (Long) auth.getDetails();
        return ResponseEntity.ok(pagoServicio.registrar(dto, userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagoDTO> actualizar(@PathVariable Long id, @RequestBody PagoDTO dto) {
        return ResponseEntity.ok(pagoServicio.actualizar(id, dto));
    }
}
