package com.dojo.system.controller;

import com.dojo.system.dto.EstudianteDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IEstudianteServicio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteControlador {

    private final IEstudianteServicio estudianteServicio;
    private final UsuarioRepositorio usuarioRepositorio;

    public EstudianteControlador(IEstudianteServicio estudianteServicio, UsuarioRepositorio usuarioRepositorio) {
        this.estudianteServicio = estudianteServicio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @GetMapping
    public ResponseEntity<List<EstudianteDTO>> listar(@RequestParam(required = false) Long sedeId, Authentication auth) {
        if (sedeId != null)
            return ResponseEntity.ok(estudianteServicio.listarActivosPorSede(sedeId));
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() == Rol.DIRECTOR)
            return ResponseEntity.ok(estudianteServicio.listarActivos());
        Long userSedeId = usuario.getSede() != null ? usuario.getSede().getId() : null;
        if (userSedeId == null) return ResponseEntity.ok(estudianteServicio.listarActivos());
        return ResponseEntity.ok(estudianteServicio.listarActivosPorSede(userSedeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteServicio.buscarPorId(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<EstudianteDTO> buscarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(estudianteServicio.buscarPorUsuarioId(usuarioId));
    }

    @GetMapping("/morosos")
    public ResponseEntity<List<EstudianteDTO>> morosos(
            @RequestParam(defaultValue = "0") int mes,
            @RequestParam(defaultValue = "0") int anio,
            Authentication auth) {
        LocalDate hoy = LocalDate.now();
        int m = mes == 0 ? hoy.getMonthValue() : mes;
        int a = anio == 0 ? hoy.getYear() : anio;
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        if (usuario.getRol() == Rol.DIRECTOR)
            return ResponseEntity.ok(estudianteServicio.listarMorosos(m, a));
        Long sedeId = usuario.getSede() != null ? usuario.getSede().getId() : null;
        if (sedeId == null) return ResponseEntity.ok(estudianteServicio.listarMorosos(m, a));
        return ResponseEntity.ok(estudianteServicio.listarMorososPorSede(m, a, sedeId));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EstudianteDTO> crear(
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "foto", required = false) MultipartFile foto,
            Authentication auth) throws Exception {
        EstudianteDTO dto = new ObjectMapper().readValue(datosJson, EstudianteDTO.class);
        Long userId = (Long) auth.getDetails();
        Usuario usuario = usuarioRepositorio.findById(userId).orElseThrow();
        // Si no es DIRECTOR, asigna automáticamente la sede del usuario que crea
        if (usuario.getRol() != Rol.DIRECTOR && usuario.getSede() != null)
            dto.setSedeId(usuario.getSede().getId());
        return ResponseEntity.ok(estudianteServicio.crear(dto, foto));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EstudianteDTO> actualizar(
            @PathVariable Long id,
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "foto", required = false) MultipartFile foto) throws Exception {
        EstudianteDTO dto = new ObjectMapper().readValue(datosJson, EstudianteDTO.class);
        return ResponseEntity.ok(estudianteServicio.actualizar(id, dto, foto));
    }

    @PatchMapping("/{id}/cinturon")
    public ResponseEntity<EstudianteDTO> actualizarCinturon(
            @PathVariable Long id, @RequestBody Map<String, Long> body) {
        return ResponseEntity.ok(estudianteServicio.actualizarCinturon(id, body.get("cinturonId")));
    }

    @PatchMapping("/{id}/horario")
    public ResponseEntity<EstudianteDTO> asignarHorario(
            @PathVariable Long id, @RequestBody Map<String, Long> body) {
        return ResponseEntity.ok(estudianteServicio.asignarHorario(id, body.get("horarioId")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        estudianteServicio.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
