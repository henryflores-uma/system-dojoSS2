package com.dojo.system.repository;

import com.dojo.system.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AsistenciaRepositorio extends JpaRepository<Asistencia, Long> {
    List<Asistencia> findByFecha(LocalDate fecha);
    List<Asistencia> findByEstudianteId(Long estudianteId);
    Optional<Asistencia> findByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);
    List<Asistencia> findByFechaBetween(LocalDate inicio, LocalDate fin);

    @Query("SELECT a FROM Asistencia a JOIN a.estudiante e JOIN e.usuario u WHERE a.fecha BETWEEN :inicio AND :fin AND u.sede.id = :sedeId")
    List<Asistencia> findByFechaBetweenAndSedeId(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin, @Param("sedeId") Long sedeId);

    @Query("SELECT a FROM Asistencia a WHERE a.estudiante.id = :id AND a.fecha BETWEEN :inicio AND :fin")
    List<Asistencia> findByEstudianteIdAndFechaBetween(@Param("id") Long id, @Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);
}
