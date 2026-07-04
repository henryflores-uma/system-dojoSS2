package com.dojo.system.service;

import com.dojo.system.dto.PagoDTO;
import com.dojo.system.dto.ReporteFinancieroDTO;
import java.util.List;

public interface IPagoServicio {
    List<PagoDTO> listarPorEstudiante(Long estudianteId);
    List<PagoDTO> listarPorMesAnio(int mes, int anio);
    List<PagoDTO> listarPorMesAnioYSede(int mes, int anio, Long sedeId);
    PagoDTO registrar(PagoDTO dto, Long usuarioId);
    PagoDTO actualizar(Long id, PagoDTO dto);
    boolean estaAlDia(Long estudianteId, int mes, int anio);
    ReporteFinancieroDTO generarReporte(int mes, int anio);
    ReporteFinancieroDTO generarReportePorSede(int mes, int anio, Long sedeId);
}
