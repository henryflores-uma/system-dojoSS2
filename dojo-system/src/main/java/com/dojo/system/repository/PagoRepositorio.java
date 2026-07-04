package com.dojo.system.repository;

import com.dojo.system.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PagoRepositorio extends JpaRepository<Pago, Long> {
    List<Pago> findByEstudianteId(Long estudianteId);
    Optional<Pago> findByEstudianteIdAndMesAndAnio(Long estudianteId, int mes, int anio);
    List<Pago> findByMesAndAnio(int mes, int anio);

    @Query("SELECT p FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estudiante.usuario.sede.id = :sedeId")
    List<Pago> findByMesAndAnioAndSedeId(@Param("mes") int mes, @Param("anio") int anio, @Param("sedeId") Long sedeId);

    @Query("SELECT COALESCE(SUM(p.monto), 0) FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO'")
    BigDecimal sumMontoByMesAndAnio(@Param("mes") int mes, @Param("anio") int anio);

    @Query("SELECT COALESCE(SUM(p.monto), 0) FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO' AND p.estudiante.usuario.sede.id = :sedeId")
    BigDecimal sumMontoByMesAndAnioAndSede(@Param("mes") int mes, @Param("anio") int anio, @Param("sedeId") Long sedeId);
}
