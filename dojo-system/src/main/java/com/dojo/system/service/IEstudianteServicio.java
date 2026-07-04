package com.dojo.system.service;

import com.dojo.system.dto.EstudianteDTO;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface IEstudianteServicio {
    List<EstudianteDTO> listarTodos();
    List<EstudianteDTO> listarActivos();
    List<EstudianteDTO> listarActivosPorSede(Long sedeId);
    EstudianteDTO buscarPorId(Long id);
    EstudianteDTO buscarPorUsuarioId(Long usuarioId);
    EstudianteDTO crear(EstudianteDTO dto, MultipartFile foto);
    EstudianteDTO actualizar(Long id, EstudianteDTO dto, MultipartFile foto);
    EstudianteDTO actualizarCinturon(Long id, Long cinturonId);
    EstudianteDTO asignarHorario(Long id, Long horarioId);
    void desactivar(Long id);
    void eliminar(Long id);
    List<EstudianteDTO> listarMorosos(int mes, int anio);
    List<EstudianteDTO> listarMorososPorSede(int mes, int anio, Long sedeId);
}
