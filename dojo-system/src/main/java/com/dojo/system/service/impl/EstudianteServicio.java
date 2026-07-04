package com.dojo.system.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dojo.system.dto.EstudianteDTO;
import com.dojo.system.entity.Estudiante;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Usuario;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.CinturonRepositorio;
import com.dojo.system.repository.EstudianteRepositorio;
import com.dojo.system.repository.HorarioRepositorio;
import com.dojo.system.repository.PagoRepositorio;
import com.dojo.system.repository.SedeRepositorio;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.ICloudinaryServicio;
import com.dojo.system.service.IEstudianteServicio;

@Service
public class EstudianteServicio implements IEstudianteServicio {

    private final EstudianteRepositorio estudianteRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final CinturonRepositorio cinturonRepositorio;
    private final HorarioRepositorio horarioRepositorio;
    private final PagoRepositorio pagoRepositorio;
    private final SedeRepositorio sedeRepositorio;
    private final ICloudinaryServicio cloudinaryServicio;
    private final PasswordEncoder passwordEncoder;

    public EstudianteServicio(EstudianteRepositorio estudianteRepositorio,
                             UsuarioRepositorio usuarioRepositorio,
                             CinturonRepositorio cinturonRepositorio,
                             HorarioRepositorio horarioRepositorio,
                             PagoRepositorio pagoRepositorio,
                             SedeRepositorio sedeRepositorio,
                             ICloudinaryServicio cloudinaryServicio,
                             PasswordEncoder passwordEncoder) {
        this.estudianteRepositorio = estudianteRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.cinturonRepositorio = cinturonRepositorio;
        this.horarioRepositorio = horarioRepositorio;
        this.pagoRepositorio = pagoRepositorio;
        this.sedeRepositorio = sedeRepositorio;
        this.cloudinaryServicio = cloudinaryServicio;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<EstudianteDTO> listarTodos() {
        return estudianteRepositorio.findByActivoTrue().stream().map(this::toDTO).toList();
    }

    @Override
    public List<EstudianteDTO> listarActivos() {
        return estudianteRepositorio.findByActivoTrue().stream().map(this::toDTO).toList();
    }

    @Override
    public List<EstudianteDTO> listarActivosPorSede(Long sedeId) {
        return estudianteRepositorio.findByActivoTrueAndUsuarioSedeId(sedeId).stream().map(this::toDTO).toList();
    }

    @Override
    public EstudianteDTO buscarPorId(Long id) {
        return toDTO(obtenerEstudiante(id));
    }

    @Override
    public EstudianteDTO buscarPorUsuarioId(Long usuarioId) {
        return toDTO(estudianteRepositorio.findByUsuarioId(usuarioId)
            .orElseThrow(() -> new RecursoNoEncontradoException("Estudiante no encontrado")));
    }

    @Override
    public EstudianteDTO crear(EstudianteDTO dto, MultipartFile foto) {
        if (usuarioRepositorio.existsByDni(dto.getDni()))
            throw new IllegalArgumentException("DNI ya registrado");
        if (usuarioRepositorio.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email ya registrado");

        Usuario usuario = Usuario.builder()
            .dni(dto.getDni())
            .nombres(dto.getNombres())
            .apellidos(dto.getApellidos())
            .email(dto.getEmail())
            .contrasena(passwordEncoder.encode(dto.getDni()))
            .telefono(dto.getTelefono())
            .rol(Rol.ESTUDIANTE)
            .sede(dto.getSedeId() != null ? sedeRepositorio.findById(dto.getSedeId()).orElse(null) : null)
            .activo(true)
            .build();

        if (foto != null && !foto.isEmpty()) {
            String url = cloudinaryServicio.subirImagen(foto, "estudiantes");
            usuario.setFotoPerfil(url);
        }

        usuarioRepositorio.save(usuario);

        Estudiante estudiante = Estudiante.builder()
            .usuario(usuario)
            .fechaInscripcion(dto.getFechaInscripcion() != null ? dto.getFechaInscripcion() : LocalDate.now())
            .activo(true)
            .build();

        if (foto != null && !foto.isEmpty())
            estudiante.setFoto(usuario.getFotoPerfil());

        if (dto.getCinturonId() != null)
            estudiante.setCinturon(cinturonRepositorio.findById(dto.getCinturonId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Cinturón no encontrado")));

        if (dto.getHorarioId() != null)
            estudiante.setHorario(horarioRepositorio.findById(dto.getHorarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Horario no encontrado")));

        return toDTO(estudianteRepositorio.save(estudiante));
    }

    @Override
    public EstudianteDTO actualizar(Long id, EstudianteDTO dto, MultipartFile foto) {
        Estudiante estudiante = obtenerEstudiante(id);
        Usuario usuario = estudiante.getUsuario();

        if (dto.getNombres() != null) usuario.setNombres(dto.getNombres());
        if (dto.getApellidos() != null) usuario.setApellidos(dto.getApellidos());
        if (dto.getTelefono() != null) usuario.setTelefono(dto.getTelefono());
        if (dto.getEmail() != null && !dto.getEmail().equals(usuario.getEmail())) {
            if (usuarioRepositorio.existsByEmail(dto.getEmail()))
                throw new IllegalArgumentException("Email ya en uso");
            usuario.setEmail(dto.getEmail());
        }

        if (foto != null && !foto.isEmpty()) {
            String url = cloudinaryServicio.subirImagen(foto, "estudiantes");
            usuario.setFotoPerfil(url);
            estudiante.setFoto(url);
        }

        if (dto.getCinturonId() != null)
            estudiante.setCinturon(cinturonRepositorio.findById(dto.getCinturonId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Cinturón no encontrado")));

        if (dto.getHorarioId() != null)
            estudiante.setHorario(horarioRepositorio.findById(dto.getHorarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Horario no encontrado")));

        usuarioRepositorio.save(usuario);
        return toDTO(estudianteRepositorio.save(estudiante));
    }

    @Override
    public EstudianteDTO actualizarCinturon(Long id, Long cinturonId) {
        Estudiante estudiante = obtenerEstudiante(id);
        estudiante.setCinturon(cinturonRepositorio.findById(cinturonId)
            .orElseThrow(() -> new RecursoNoEncontradoException("Cinturón no encontrado")));
        return toDTO(estudianteRepositorio.save(estudiante));
    }

    @Override
    public EstudianteDTO asignarHorario(Long id, Long horarioId) {
        Estudiante estudiante = obtenerEstudiante(id);
        estudiante.setHorario(horarioRepositorio.findById(horarioId)
            .orElseThrow(() -> new RecursoNoEncontradoException("Horario no encontrado")));
        return toDTO(estudianteRepositorio.save(estudiante));
    }

    @Override
    public void desactivar(Long id) {
        Estudiante estudiante = obtenerEstudiante(id);
        estudiante.setActivo(false);
        estudiante.getUsuario().setActivo(false);
        usuarioRepositorio.save(estudiante.getUsuario());
        estudianteRepositorio.save(estudiante);
    }

    @Override
    @org.springframework.transaction.annotation.Transactional
    public void eliminar(Long id) {
        Estudiante estudiante = obtenerEstudiante(id);
        pagoRepositorio.deleteAll(pagoRepositorio.findByEstudianteId(id));
        Usuario usuario = estudiante.getUsuario();
        estudianteRepositorio.delete(estudiante);
        usuarioRepositorio.delete(usuario);
    }

    @Override
    public List<EstudianteDTO> listarMorosos(int mes, int anio) {
        return estudianteRepositorio.findEstudiantesMorosos(mes, anio).stream().map(this::toDTO).toList();
    }

    @Override
    public List<EstudianteDTO> listarMorososPorSede(int mes, int anio, Long sedeId) {
        return estudianteRepositorio.findEstudiantesMorososBySede(mes, anio, sedeId).stream().map(this::toDTO).toList();
    }

    private Estudiante obtenerEstudiante(Long id) {
        return estudianteRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Estudiante no encontrado"));
    }

    private EstudianteDTO toDTO(Estudiante e) {
        EstudianteDTO dto = new EstudianteDTO();
        dto.setId(e.getId());
        dto.setUsuarioId(e.getUsuario().getId());
        dto.setDni(e.getUsuario().getDni());
        dto.setNombres(e.getUsuario().getNombres());
        dto.setApellidos(e.getUsuario().getApellidos());
        dto.setEmail(e.getUsuario().getEmail());
        dto.setTelefono(e.getUsuario().getTelefono());
        dto.setFechaInscripcion(e.getFechaInscripcion());
        dto.setFoto(e.getFoto() != null ? e.getFoto() : e.getUsuario().getFotoPerfil());
        dto.setActivo(e.isActivo());
        if (e.getCinturon() != null) {
            dto.setCinturonId(e.getCinturon().getId());
            dto.setCinturonNombre(e.getCinturon().getNombre());
            dto.setCinturonColor(e.getCinturon().getColor());
        }
        if (e.getHorario() != null) {
            dto.setHorarioId(e.getHorario().getId());
            dto.setHorarioNombre(e.getHorario().getNombre());
        }
        LocalDate hoy = LocalDate.now();
        dto.setAlDia(pagoRepositorio.findByEstudianteIdAndMesAndAnio(e.getId(), hoy.getMonthValue(), hoy.getYear()).isPresent());
        return dto;
    }
}
