package com.dojo.system.repository;

import com.dojo.system.entity.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HorarioRepositorio extends JpaRepository<Horario, Long> {
    List<Horario> findByActivoTrue();
    List<Horario> findByActivoTrueAndSedeId(Long sedeId);
    List<Horario> findBySedeId(Long sedeId);
}
