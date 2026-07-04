package com.dojo.system.service.impl;

import com.dojo.system.dto.PagoDTO;
import com.dojo.system.dto.ReporteFinancieroDTO;
import com.dojo.system.entity.Estudiante;
import com.dojo.system.entity.Pago;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.*;
import com.dojo.system.service.IPagoServicio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoServicio implements IPagoServicio {

    private final PagoRepositorio pagoRepositorio;
    private final EstudianteRepositorio estudianteRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final VentaRepositorio ventaRepositorio;

    public PagoServicio(PagoRepositorio pagoRepositorio, EstudianteRepositorio estudianteRepositorio,
                        UsuarioRepositorio usuarioRepositorio, VentaRepositorio ventaRepositorio) {
        this.pagoRepositorio = pagoRepositorio;
        this.estudianteRepositorio = estudianteRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.ventaRepositorio = ventaRepositorio;
    }

    @Value("${app.mensualidad.monto:130.00}")
    private BigDecimal montoMensualidad;

    @Override
    public List<PagoDTO> listarPorEstudiante(Long estudianteId) {
        return pagoRepositorio.findByEstudianteId(estudianteId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<PagoDTO> listarPorMesAnio(int mes, int anio) {
        return pagoRepositorio.findByMesAndAnio(mes, anio).stream().map(this::toDTO).toList();
    }

    @Override
    public List<PagoDTO> listarPorMesAnioYSede(int mes, int anio, Long sedeId) {
        return pagoRepositorio.findByMesAndAnioAndSedeId(mes, anio, sedeId).stream().map(this::toDTO).toList();
    }

    @Override
    public PagoDTO registrar(PagoDTO dto, Long usuarioId) {
        Estudiante estudiante = estudianteRepositorio.findById(dto.getEstudianteId())
            .orElseThrow(() -> new RecursoNoEncontradoException("Estudiante no encontrado"));

        pagoRepositorio.findByEstudianteIdAndMesAndAnio(dto.getEstudianteId(), dto.getMes(), dto.getAnio())
            .ifPresent(p -> { throw new IllegalArgumentException("El estudiante ya tiene pago registrado para este mes"); });

        Pago pago = Pago.builder()
            .estudiante(estudiante)
            .monto(dto.getMonto() != null ? dto.getMonto() : montoMensualidad)
            .mes(dto.getMes())
            .anio(dto.getAnio())
            .estado(Pago.EstadoPago.PAGADO)
            .fechaPago(LocalDate.now())
            .registradoPor(usuarioRepositorio.findById(usuarioId).orElse(null))
            .build();

        return toDTO(pagoRepositorio.save(pago));
    }

    @Override
    public PagoDTO actualizar(Long id, PagoDTO dto) {
        Pago pago = pagoRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Pago no encontrado"));
        if (dto.getEstado() != null) pago.setEstado(dto.getEstado());
        if (dto.getMonto() != null) pago.setMonto(dto.getMonto());
        return toDTO(pagoRepositorio.save(pago));
    }

    @Override
    public boolean estaAlDia(Long estudianteId, int mes, int anio) {
        return pagoRepositorio.findByEstudianteIdAndMesAndAnio(estudianteId, mes, anio)
            .map(p -> p.getEstado() == Pago.EstadoPago.PAGADO)
            .orElse(false);
    }

    @Override
    public ReporteFinancieroDTO generarReporte(int mes, int anio) {
        long totalEstudiantes = estudianteRepositorio.findByActivoTrue().size();
        long morosos = estudianteRepositorio.countEstudiantesMorosos(mes, anio);
        long alDia = totalEstudiantes - morosos;
        BigDecimal totalMensualidades = pagoRepositorio.sumMontoByMesAndAnio(mes, anio);

        LocalDateTime inicio = LocalDateTime.of(anio, mes, 1, 0, 0);
        LocalDateTime fin = inicio.plusMonths(1).minusSeconds(1);
        BigDecimal totalVentas = ventaRepositorio.sumTotalByPeriodo(inicio, fin);

        return new ReporteFinancieroDTO(mes, anio, totalEstudiantes, alDia, morosos,
            totalMensualidades, totalVentas, totalMensualidades.add(totalVentas));
    }

    @Override
    public ReporteFinancieroDTO generarReportePorSede(int mes, int anio, Long sedeId) {
        long totalEstudiantes = estudianteRepositorio.findByActivoTrueAndUsuarioSedeId(sedeId).size();
        long morosos = estudianteRepositorio.countEstudiantesMorososBySede(mes, anio, sedeId);
        long alDia = totalEstudiantes - morosos;
        BigDecimal totalMensualidades = pagoRepositorio.sumMontoByMesAndAnioAndSede(mes, anio, sedeId);

        LocalDateTime inicio = LocalDateTime.of(anio, mes, 1, 0, 0);
        LocalDateTime fin = inicio.plusMonths(1).minusSeconds(1);
        BigDecimal totalVentas = ventaRepositorio.sumTotalBySedeAndPeriodo(sedeId, inicio, fin);

        return new ReporteFinancieroDTO(mes, anio, totalEstudiantes, alDia, morosos,
            totalMensualidades, totalVentas, totalMensualidades.add(totalVentas));
    }

    private PagoDTO toDTO(Pago p) {
        PagoDTO dto = new PagoDTO();
        dto.setId(p.getId());
        dto.setEstudianteId(p.getEstudiante().getId());
        dto.setEstudianteNombres(p.getEstudiante().getUsuario().getNombres() + " " + p.getEstudiante().getUsuario().getApellidos());
        dto.setMonto(p.getMonto());
        dto.setFechaPago(p.getFechaPago());
        dto.setMes(p.getMes());
        dto.setAnio(p.getAnio());
        dto.setEstado(p.getEstado());
        dto.setComprobante(p.getComprobante());
        return dto;
    }
}
