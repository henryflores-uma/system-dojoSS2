package com.dojo.system.service.impl;

import com.dojo.system.dto.DetalleVentaDTO;
import com.dojo.system.dto.VentaDTO;
import com.dojo.system.entity.*;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.*;
import com.dojo.system.service.IVentaServicio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class VentaServicio implements IVentaServicio {

    private final VentaRepositorio ventaRepositorio;
    private final ProductoRepositorio productoRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public VentaServicio(VentaRepositorio ventaRepositorio, ProductoRepositorio productoRepositorio, UsuarioRepositorio usuarioRepositorio) {
        this.ventaRepositorio = ventaRepositorio;
        this.productoRepositorio = productoRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public List<VentaDTO> listarTodas() {
        return ventaRepositorio.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<VentaDTO> listarPorVendedor(Long vendedorId) {
        return ventaRepositorio.findByVendedorId(vendedorId).stream().map(this::toDTO).toList();
    }

    @Override
    public List<VentaDTO> listarPorSede(Long sedeId) {
        return ventaRepositorio.findBySedeId(sedeId).stream().map(this::toDTO).toList();
    }

    @Override
    public VentaDTO buscarPorId(Long id) {
        return toDTO(ventaRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Venta no encontrada")));
    }

    @Override
    @Transactional
    public VentaDTO registrar(VentaDTO dto, Long vendedorId) {
        Usuario vendedor = usuarioRepositorio.findById(vendedorId)
            .orElseThrow(() -> new RecursoNoEncontradoException("Vendedor no encontrado"));

        Venta venta = Venta.builder()
            .vendedor(vendedor)
            .sede(vendedor.getSede())
            .total(BigDecimal.ZERO)
            .build();

        if (dto.getClienteId() != null)
            venta.setCliente(usuarioRepositorio.findById(dto.getClienteId()).orElse(null));

        venta = ventaRepositorio.save(venta);

        BigDecimal total = BigDecimal.ZERO;
        List<DetalleVenta> detalles = new java.util.ArrayList<>();

        for (DetalleVentaDTO d : dto.getDetalles()) {
            Producto producto = productoRepositorio.findById(d.getProductoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + d.getProductoId()));

            if (producto.getStock() < d.getCantidad())
                throw new IllegalArgumentException("Stock insuficiente para: " + producto.getNombre());

            producto.setStock(producto.getStock() - d.getCantidad());
            productoRepositorio.save(producto);

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(d.getCantidad()));
            total = total.add(subtotal);

            detalles.add(DetalleVenta.builder()
                .venta(venta)
                .producto(producto)
                .cantidad(d.getCantidad())
                .precioUnitario(producto.getPrecio())
                .subtotal(subtotal)
                .build());
        }

        venta.setTotal(total);
        venta.setDetalles(detalles);
        return toDTO(ventaRepositorio.save(venta));
    }

    private VentaDTO toDTO(Venta v) {
        VentaDTO dto = new VentaDTO();
        dto.setId(v.getId());
        dto.setTotal(v.getTotal());
        dto.setCreadoEn(v.getCreadoEn());
        dto.setVendedorId(v.getVendedor().getId());
        dto.setVendedorNombre(v.getVendedor().getNombres() + " " + v.getVendedor().getApellidos());
        if (v.getSede() != null) dto.setSedeNombre(v.getSede().getNombre());
        if (v.getCliente() != null) {
            dto.setClienteId(v.getCliente().getId());
            dto.setClienteNombre(v.getCliente().getNombres() + " " + v.getCliente().getApellidos());
        }
        if (v.getDetalles() != null) {
            dto.setDetalles(v.getDetalles().stream().map(d -> {
                DetalleVentaDTO dd = new DetalleVentaDTO();
                dd.setProductoId(d.getProducto().getId());
                dd.setProductoNombre(d.getProducto().getNombre());
                dd.setCantidad(d.getCantidad());
                dd.setPrecioUnitario(d.getPrecioUnitario());
                dd.setSubtotal(d.getSubtotal());
                return dd;
            }).toList());
        }
        return dto;
    }
}
