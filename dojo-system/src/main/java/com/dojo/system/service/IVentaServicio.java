package com.dojo.system.service;

import com.dojo.system.dto.VentaDTO;
import java.util.List;

public interface IVentaServicio {
    List<VentaDTO> listarTodas();
    List<VentaDTO> listarPorVendedor(Long vendedorId);
    List<VentaDTO> listarPorSede(Long sedeId);
    VentaDTO buscarPorId(Long id);
    VentaDTO registrar(VentaDTO dto, Long vendedorId);
}
