package com.dojo.system.dto;

import java.math.BigDecimal;

public class ReporteFinancieroDTO {
    private int mes; private int anio; private long totalEstudiantes;
    private long estudiantesAlDia; private long estudiantesMorosos;
    private BigDecimal totalRecaudado; private BigDecimal totalVentas; private BigDecimal totalGeneral;

    public ReporteFinancieroDTO(int mes, int anio, long totalEstudiantes, long estudiantesAlDia,
                                long estudiantesMorosos, BigDecimal totalRecaudado,
                                BigDecimal totalVentas, BigDecimal totalGeneral) {
        this.mes = mes; this.anio = anio; this.totalEstudiantes = totalEstudiantes;
        this.estudiantesAlDia = estudiantesAlDia; this.estudiantesMorosos = estudiantesMorosos;
        this.totalRecaudado = totalRecaudado; this.totalVentas = totalVentas; this.totalGeneral = totalGeneral;
    }

    public int getMes() { return mes; }
    public int getAnio() { return anio; }
    public long getTotalEstudiantes() { return totalEstudiantes; }
    public long getEstudiantesAlDia() { return estudiantesAlDia; }
    public long getEstudiantesMorosos() { return estudiantesMorosos; }
    public BigDecimal getTotalRecaudado() { return totalRecaudado; }
    public BigDecimal getTotalVentas() { return totalVentas; }
    public BigDecimal getTotalGeneral() { return totalGeneral; }
}
