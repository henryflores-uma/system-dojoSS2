package com.dojo.system.repository;

import com.dojo.system.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface EstudianteRepositorio extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByUsuarioId(Long usuarioId);
    List<Estudiante> findByActivoTrue();
    List<Estudiante> findByActivoTrueAndUsuarioSedeId(Long sedeId);

    @Query("SELECT COUNT(e) FROM Estudiante e WHERE e.activo = true AND e.id NOT IN " +
           "(SELECT p.estudiante.id FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO')")
    long countEstudiantesMorosos(@Param("mes") int mes, @Param("anio") int anio);

    @Query("SELECT COUNT(e) FROM Estudiante e WHERE e.activo = true AND e.usuario.sede.id = :sedeId AND e.id NOT IN " +
           "(SELECT p.estudiante.id FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO')")
    long countEstudiantesMorososBySede(@Param("mes") int mes, @Param("anio") int anio, @Param("sedeId") Long sedeId);

    @Query("SELECT e FROM Estudiante e WHERE e.activo = true AND e.id NOT IN " +
           "(SELECT p.estudiante.id FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO')")
    List<Estudiante> findEstudiantesMorosos(@Param("mes") int mes, @Param("anio") int anio);

    @Query("SELECT e FROM Estudiante e WHERE e.activo = true AND e.usuario.sede.id = :sedeId AND e.id NOT IN " +
           "(SELECT p.estudiante.id FROM Pago p WHERE p.mes = :mes AND p.anio = :anio AND p.estado = 'PAGADO')")
    List<Estudiante> findEstudiantesMorososBySede(@Param("mes") int mes, @Param("anio") int anio, @Param("sedeId") Long sedeId);
}
