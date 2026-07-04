package com.dojo.system.controller;

import com.dojo.system.dto.ReporteFinancieroDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IPagoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/reportes")
public class ReporteControlador {

    private final IPagoServicio pagoServicio;
    private final UsuarioRepositorio usuarioRepositorio;

    public ReporteControlador(IPagoServicio pagoServicio, UsuarioRepositorio usuarioRepositorio) {
        this.pagoServicio = pagoServicio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @GetMapping("/financiero")
    public ResponseEntity<ReporteFinancieroDTO> reporte(
            @RequestParam(defaultValue = "0") int mes,
            @RequestParam(defaultValue = "0") int anio,
            @RequestParam(required = false) Long sedeId,
            Authentication auth) {
        LocalDate hoy = LocalDate.now();
        int m = mes == 0 ? hoy.getMonthValue() : mes;
        int a = anio == 0 ? hoy.getYear() : anio;

        if (sedeId != null)
            return ResponseEntity.ok(pagoServicio.generarReportePorSede(m, a, sedeId));

        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() == Rol.DIRECTOR)
            return ResponseEntity.ok(pagoServicio.generarReporte(m, a));

        Long userSedeId = usuario.getSede() != null ? usuario.getSede().getId() : null;
        if (userSedeId == null) return ResponseEntity.ok(pagoServicio.generarReporte(m, a));
        return ResponseEntity.ok(pagoServicio.generarReportePorSede(m, a, userSedeId));
    }
}
