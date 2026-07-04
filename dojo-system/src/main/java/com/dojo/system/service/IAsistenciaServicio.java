package com.dojo.system.service;

import com.dojo.system.dto.AsistenciaDTO;
import java.time.LocalDate;
import java.util.List;

public interface IAsistenciaServicio {
    List<AsistenciaDTO> listarPorFecha(LocalDate fecha);
    List<AsistenciaDTO> listarPorPeriodo(LocalDate inicio, LocalDate fin);
    List<AsistenciaDTO> listarPorPeriodoYSede(LocalDate inicio, LocalDate fin, Long sedeId);
    List<AsistenciaDTO> listarPorEstudiante(Long estudianteId);
    List<AsistenciaDTO> listarPorEstudianteYPeriodo(Long estudianteId, LocalDate inicio, LocalDate fin);
    AsistenciaDTO registrar(AsistenciaDTO dto, Long usuarioId);
    AsistenciaDTO actualizar(Long id, AsistenciaDTO dto);
    void eliminar(Long id);
}
