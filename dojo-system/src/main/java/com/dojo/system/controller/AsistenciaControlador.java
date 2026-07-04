package com.dojo.system.controller;

import com.dojo.system.dto.AsistenciaDTO;
import com.dojo.system.service.IAsistenciaServicio;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaControlador {

    private final IAsistenciaServicio asistenciaServicio;

    public AsistenciaControlador(IAsistenciaServicio asistenciaServicio) {
        this.asistenciaServicio = asistenciaServicio;
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<AsistenciaDTO>> porFecha(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(asistenciaServicio.listarPorFecha(fecha));
    }

    @GetMapping("/mes/{mes}/anio/{anio}")
    public ResponseEntity<List<AsistenciaDTO>> porMes(
            @PathVariable int mes, @PathVariable int anio,
            @RequestParam(required = false) Long sedeId) {
        LocalDate inicio = LocalDate.of(anio, mes, 1);
        LocalDate fin = inicio.withDayOfMonth(inicio.lengthOfMonth());
        if (sedeId != null)
            return ResponseEntity.ok(asistenciaServicio.listarPorPeriodoYSede(inicio, fin, sedeId));
        return ResponseEntity.ok(asistenciaServicio.listarPorPeriodo(inicio, fin));
    }

    @GetMapping("/hoy")
    public ResponseEntity<List<AsistenciaDTO>> hoy() {
        return ResponseEntity.ok(asistenciaServicio.listarPorFecha(LocalDate.now()));
    }

    @GetMapping("/estudiante/{id}")
    public ResponseEntity<List<AsistenciaDTO>> porEstudiante(@PathVariable Long id) {
        return ResponseEntity.ok(asistenciaServicio.listarPorEstudiante(id));
    }

    @GetMapping("/estudiante/{id}/periodo")
    public ResponseEntity<List<AsistenciaDTO>> porPeriodo(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(asistenciaServicio.listarPorEstudianteYPeriodo(id, inicio, fin));
    }

    @PostMapping
    public ResponseEntity<AsistenciaDTO> registrar(@RequestBody AsistenciaDTO dto, Authentication auth) {
        Long userId = (Long) auth.getDetails();
        return ResponseEntity.ok(asistenciaServicio.registrar(dto, userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaDTO> actualizar(@PathVariable Long id, @RequestBody AsistenciaDTO dto) {
        return ResponseEntity.ok(asistenciaServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        asistenciaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
