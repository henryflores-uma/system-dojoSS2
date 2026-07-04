package com.dojo.system.repository;

import com.dojo.system.entity.Cinturon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CinturonRepositorio extends JpaRepository<Cinturon, Long> {
    List<Cinturon> findAllByOrderByOrdenAsc();
}
