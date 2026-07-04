package com.dojo.system.repository;

import com.dojo.system.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface VentaRepositorio extends JpaRepository<Venta, Long> {
    List<Venta> findByVendedorId(Long vendedorId);
    List<Venta> findBySedeId(Long sedeId);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v WHERE v.creadoEn BETWEEN :inicio AND :fin")
    BigDecimal sumTotalByPeriodo(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v WHERE v.sede.id = :sedeId AND v.creadoEn BETWEEN :inicio AND :fin")
    BigDecimal sumTotalBySedeAndPeriodo(@Param("sedeId") Long sedeId, @Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
}
