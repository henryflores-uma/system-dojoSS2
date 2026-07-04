package com.dojo.system.controller;

import com.dojo.system.entity.Cinturon;
import com.dojo.system.entity.Horario;
import com.dojo.system.entity.Sede;
import com.dojo.system.repository.CinturonRepositorio;
import com.dojo.system.repository.HorarioRepositorio;
import com.dojo.system.repository.SedeRepositorio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cinturones")
class CinturonControlador {

    private final CinturonRepositorio repo;
    CinturonControlador(CinturonRepositorio repo) { this.repo = repo; }

    @GetMapping
    public ResponseEntity<List<Cinturon>> listar() {
        return ResponseEntity.ok(repo.findAllByOrderByOrdenAsc());
    }

    @PostMapping
    public ResponseEntity<Cinturon> crear(@RequestBody Cinturon c) {
        return ResponseEntity.ok(repo.save(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cinturon> actualizar(@PathVariable Long id, @RequestBody Cinturon datos) {
        Cinturon c = repo.findById(id).orElseThrow();
        c.setNombre(datos.getNombre()); c.setColor(datos.getColor());
        c.setOrden(datos.getOrden()); c.setDescripcion(datos.getDescripcion());
        return ResponseEntity.ok(repo.save(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

@RestController
@RequestMapping("/api/horarios")
class HorarioControlador {

    private final HorarioRepositorio repo;
    HorarioControlador(HorarioRepositorio repo) { this.repo = repo; }

    @GetMapping
    public ResponseEntity<List<java.util.Map<String,Object>>> listar(@RequestParam(required=false) Long sedeId) {
        List<Horario> horarios = sedeId != null ? repo.findByActivoTrueAndSedeId(sedeId) : repo.findByActivoTrue();
        return ResponseEntity.ok(horarios.stream().map(h -> {
            java.util.Map<String,Object> m = new java.util.LinkedHashMap<>();
            m.put("id", h.getId());
            m.put("nombre", h.getNombre());
            m.put("diasSemana", h.getDiasSemana());
            m.put("horaInicio", h.getHoraInicio());
            m.put("horaFin", h.getHoraFin());
            m.put("descripcion", h.getDescripcion());
            m.put("activo", h.isActivo());
            m.put("sedeId", h.getSede() != null ? h.getSede().getId() : null);
            m.put("sedeNombre", h.getSede() != null ? h.getSede().getNombre() : null);
            m.put("instructorNombre", h.getInstructor() != null ?
                h.getInstructor().getNombres() + " " + h.getInstructor().getApellidos() : null);
            return m;
        }).toList());
    }

    @PostMapping
    public ResponseEntity<Horario> crear(@RequestBody Horario h) {
        return ResponseEntity.ok(repo.save(h));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Horario> actualizar(@PathVariable Long id, @RequestBody Horario datos) {
        Horario h = repo.findById(id).orElseThrow();
        h.setNombre(datos.getNombre()); h.setDiasSemana(datos.getDiasSemana());
        h.setHoraInicio(datos.getHoraInicio()); h.setHoraFin(datos.getHoraFin());
        h.setActivo(datos.isActivo());
        return ResponseEntity.ok(repo.save(h));
    }
}

@RestController
@RequestMapping("/api/sedes")
class SedeControlador {

    private final SedeRepositorio repo;
    SedeControlador(SedeRepositorio repo) { this.repo = repo; }

    @GetMapping
    public ResponseEntity<List<Sede>> listar() {
        return ResponseEntity.ok(repo.findByActivoTrue());
    }

    @GetMapping("/todas")
    public ResponseEntity<List<Sede>> listarTodas() {
        return ResponseEntity.ok(repo.findAll());
    }

    @PostMapping
    public ResponseEntity<Sede> crear(@RequestBody Sede sede) {
        sede.setActivo(true);
        return ResponseEntity.ok(repo.save(sede));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sede> actualizar(@PathVariable Long id, @RequestBody Sede datos) {
        Sede s = repo.findById(id).orElseThrow();
        s.setNombre(datos.getNombre());
        s.setDireccion(datos.getDireccion());
        s.setTelefono(datos.getTelefono());
        return ResponseEntity.ok(repo.save(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        Sede s = repo.findById(id).orElseThrow();
        s.setActivo(false);
        repo.save(s);
        return ResponseEntity.noContent().build();
    }
}
