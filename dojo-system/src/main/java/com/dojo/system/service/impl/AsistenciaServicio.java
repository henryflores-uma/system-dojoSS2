package com.dojo.system.service.impl;

import com.dojo.system.dto.AsistenciaDTO;
import com.dojo.system.entity.Asistencia;
import com.dojo.system.entity.Estudiante;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.AsistenciaRepositorio;
import com.dojo.system.repository.EstudianteRepositorio;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.IAsistenciaServicio;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AsistenciaServicio implements IAsistenciaServicio {

    private final AsistenciaRepositorio asistenciaRepositorio;
    private final EstudianteRepositorio estudianteRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public AsistenciaServicio(AsistenciaRepositorio asistenciaRepositorio, EstudianteRepositorio estudianteRepositorio, UsuarioRepositorio usuarioRepositorio) {
        this.asistenciaRepositorio = asistenciaRepositorio;
        this.estudianteRepositorio = estudianteRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public List<AsistenciaDTO> listarPorFecha(LocalDate fecha) {
        return asistenciaRepositorio.findByFecha(fecha).stream().map(this::toDTO).toList();
    }

    @Override
    public List<AsistenciaDTO> listarPorPeriodo(LocalDate inicio, LocalDate fin) {
        return asistenciaRepositorio.findByFechaBetween(inicio, fin).stream().map(this::toDTO).toList();
    }

    @Override
    public List<AsistenciaDTO> listarPorPeriodoYSede(LocalDate inicio, LocalDate fin, Long sedeId) {
        return asistenciaRepositorio.findByFechaBetweenAndSedeId(inicio, fin, sedeId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<AsistenciaDTO> listarPorEstudiante(Long estudianteId) {
        return asistenciaRepositorio.findByEstudianteId(estudianteId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<AsistenciaDTO> listarPorEstudianteYPeriodo(Long estudianteId, LocalDate inicio, LocalDate fin) {
        return asistenciaRepositorio.findByEstudianteIdAndFechaBetween(estudianteId, inicio, fin)
            .stream().map(this::toDTO).toList();
    }

    @Override
    public AsistenciaDTO registrar(AsistenciaDTO dto, Long usuarioId) {
        Estudiante estudiante = estudianteRepositorio.findById(dto.getEstudianteId())
            .orElseThrow(() -> new RecursoNoEncontradoException("Estudiante no encontrado"));

        LocalDate fecha = dto.getFecha() != null ? dto.getFecha() : LocalDate.now();

        asistenciaRepositorio.findByEstudianteIdAndFecha(dto.getEstudianteId(), fecha)
            .ifPresent(a -> { throw new IllegalArgumentException("Ya existe asistencia para esta fecha"); });

        Asistencia asistencia = Asistencia.builder()
            .estudiante(estudiante)
            .fecha(fecha)
            .estado(dto.getEstado())
            .observacion(dto.getObservacion())
            .registradoPor(usuarioRepositorio.findById(usuarioId).orElse(null))
            .build();

        return toDTO(asistenciaRepositorio.save(asistencia));
    }

    @Override
    public AsistenciaDTO actualizar(Long id, AsistenciaDTO dto) {
        Asistencia asistencia = asistenciaRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Asistencia no encontrada"));
        if (dto.getEstado() != null) asistencia.setEstado(dto.getEstado());
        if (dto.getObservacion() != null) asistencia.setObservacion(dto.getObservacion());
        return toDTO(asistenciaRepositorio.save(asistencia));
    }

    @Override
    public void eliminar(Long id) {
        if (!asistenciaRepositorio.existsById(id))
            throw new RecursoNoEncontradoException("Asistencia no encontrada");
        asistenciaRepositorio.deleteById(id);
    }

    private AsistenciaDTO toDTO(Asistencia a) {
        AsistenciaDTO dto = new AsistenciaDTO();
        dto.setId(a.getId());
        dto.setEstudianteId(a.getEstudiante().getId());
        dto.setEstudianteNombres(a.getEstudiante().getUsuario().getNombres());
        dto.setEstudianteApellidos(a.getEstudiante().getUsuario().getApellidos());
        dto.setFecha(a.getFecha());
        dto.setEstado(a.getEstado());
        dto.setObservacion(a.getObservacion());
        return dto;
    }
}
