package com.dojo.system.controller;

import com.dojo.system.dto.UsuarioDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.repository.EstudianteRepositorio;
import com.dojo.system.security.JwtUtil;
import com.dojo.system.service.IUsuarioServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/perfil")
@RequiredArgsConstructor
public class PerfilControlador {

    private final IUsuarioServicio usuarioServicio;
    private final JwtUtil jwtUtil;
    private final EstudianteRepositorio estudianteRepositorio;

    @GetMapping
    public ResponseEntity<Map<String, Object>> miPerfil(Authentication auth) {
        Long userId = (Long) auth.getDetails();
        UsuarioDTO usuario = usuarioServicio.buscarPorId(userId);

        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("id", usuario.getId());
        resp.put("nombres", usuario.getNombres());
        resp.put("apellidos", usuario.getApellidos());
        resp.put("email", usuario.getEmail());
        resp.put("telefono", usuario.getTelefono());
        resp.put("rol", usuario.getRol());
        resp.put("fotoPerfil", usuario.getFotoPerfil());
        resp.put("sedeId", usuario.getSedeId());
        resp.put("sedeNombre", usuario.getSedeNombre());

        if (usuario.getRol() == Rol.ESTUDIANTE) {
            estudianteRepositorio.findByUsuarioId(userId).ifPresent(e -> {
                if (e.getHorario() != null) {
                    resp.put("horarioNombre", e.getHorario().getNombre());
                    resp.put("horarioHoraInicio", e.getHorario().getHoraInicio());
                    resp.put("horarioHoraFin", e.getHorario().getHoraFin());
                    resp.put("horarioDias", e.getHorario().getDiasSemana());
                }
            });
        }

        return ResponseEntity.ok(resp);
    }

    @PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioDTO> actualizarPerfil(
            Authentication auth,
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "foto", required = false) MultipartFile foto) throws Exception {
        Long userId = (Long) auth.getDetails();
        UsuarioDTO dto = new ObjectMapper().readValue(datosJson, UsuarioDTO.class);
        dto.setDni(null);
        return ResponseEntity.ok(usuarioServicio.actualizarDatos(userId, dto, foto));
    }
}
