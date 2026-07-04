package com.dojo.system.repository;

import com.dojo.system.entity.Sede;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SedeRepositorio extends JpaRepository<Sede, Long> {
    List<Sede> findByActivoTrue();
}
