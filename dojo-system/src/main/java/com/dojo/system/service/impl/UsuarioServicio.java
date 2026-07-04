package com.dojo.system.service.impl;

import com.dojo.system.dto.UsuarioDTO;
import com.dojo.system.entity.Rol;
import com.dojo.system.entity.Sede;
import com.dojo.system.entity.Usuario;
import com.dojo.system.exception.RecursoNoEncontradoException;
import com.dojo.system.repository.EstudianteRepositorio;
import com.dojo.system.repository.SedeRepositorio;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.service.ICloudinaryServicio;
import com.dojo.system.service.IUsuarioServicio;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class UsuarioServicio implements IUsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final SedeRepositorio sedeRepositorio;
    private final EstudianteRepositorio estudianteRepositorio;
    private final PasswordEncoder passwordEncoder;
    private final ICloudinaryServicio cloudinaryServicio;

    public UsuarioServicio(UsuarioRepositorio usuarioRepositorio, SedeRepositorio sedeRepositorio,
                           EstudianteRepositorio estudianteRepositorio,
                           PasswordEncoder passwordEncoder, ICloudinaryServicio cloudinaryServicio) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.sedeRepositorio = sedeRepositorio;
        this.estudianteRepositorio = estudianteRepositorio;
        this.passwordEncoder = passwordEncoder;
        this.cloudinaryServicio = cloudinaryServicio;
    }

    @Override
    public List<UsuarioDTO> listarTodos() {
        return usuarioRepositorio.findByActivoTrue().stream().map(this::toDTO).toList();
    }

    @Override
    public List<UsuarioDTO> listarPorRol(Rol rol) {
        return usuarioRepositorio.findByRol(rol).stream().map(this::toDTO).toList();
    }

    @Override
    public UsuarioDTO buscarPorId(Long id) {
        return toDTO(obtenerUsuario(id));
    }

    @Override
    public UsuarioDTO buscarPorEmail(String email) {
        return toDTO(usuarioRepositorio.findByEmail(email)
            .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado")));
    }

    @Override
    public UsuarioDTO crear(UsuarioDTO dto, MultipartFile foto) {
        if (usuarioRepositorio.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("El email ya está registrado");
        if (usuarioRepositorio.existsByDni(dto.getDni()))
            throw new IllegalArgumentException("El DNI ya está registrado");

        Sede sede = null;
        if (dto.getRol() != Rol.DIRECTOR && dto.getSedeId() != null)
            sede = sedeRepositorio.findById(dto.getSedeId()).orElse(null);

        Usuario usuario = Usuario.builder()
            .dni(dto.getDni())
            .nombres(dto.getNombres())
            .apellidos(dto.getApellidos())
            .email(dto.getEmail())
            .contrasena(passwordEncoder.encode(dto.getContrasena()))
            .telefono(dto.getTelefono() != null ? dto.getTelefono() : "")
            .rol(dto.getRol())
            .sede(sede)
            .activo(true)
            .build();

        if (foto != null && !foto.isEmpty())
            usuario.setFotoPerfil(cloudinaryServicio.subirImagen(foto, "usuarios"));

        return toDTO(usuarioRepositorio.save(usuario));
    }

    @Override
    public UsuarioDTO actualizarDatos(Long id, UsuarioDTO dto, MultipartFile foto) {
        Usuario usuario = obtenerUsuario(id);

        if (dto.getNombres() != null) usuario.setNombres(dto.getNombres());
        if (dto.getApellidos() != null) usuario.setApellidos(dto.getApellidos());
        if (dto.getEmail() != null && !dto.getEmail().equals(usuario.getEmail())) {
            if (usuarioRepositorio.existsByEmail(dto.getEmail()))
                throw new IllegalArgumentException("El email ya está en uso");
            usuario.setEmail(dto.getEmail());
        }
        if (dto.getTelefono() != null) usuario.setTelefono(dto.getTelefono());
        if (dto.getContrasena() != null && !dto.getContrasena().isBlank())
            usuario.setContrasena(passwordEncoder.encode(dto.getContrasena()));
        if (dto.getSedeId() != null && usuario.getRol() != Rol.DIRECTOR)
            usuario.setSede(sedeRepositorio.findById(dto.getSedeId()).orElse(null));
        if (foto != null && !foto.isEmpty())
            usuario.setFotoPerfil(cloudinaryServicio.subirImagen(foto, "usuarios"));

        return toDTO(usuarioRepositorio.save(usuario));
    }

    @Override
    public void desactivar(Long id) {
        Usuario usuario = obtenerUsuario(id);
        usuario.setActivo(false);
        usuarioRepositorio.save(usuario);
        estudianteRepositorio.findByUsuarioId(id).ifPresent(e -> {
            e.setActivo(false);
            estudianteRepositorio.save(e);
        });
    }

    @Override
    public void eliminar(Long id) {
        Usuario usuario = obtenerUsuario(id);
        estudianteRepositorio.findByUsuarioId(usuario.getId())
            .ifPresent(estudianteRepositorio::delete);
        usuarioRepositorio.delete(usuario);
    }

    private Usuario obtenerUsuario(Long id) {
        return usuarioRepositorio.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
    }

    private UsuarioDTO toDTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(u.getId());
        dto.setDni(u.getDni());
        dto.setNombres(u.getNombres());
        dto.setApellidos(u.getApellidos());
        dto.setEmail(u.getEmail());
        dto.setTelefono(u.getTelefono());
        dto.setRol(u.getRol());
        dto.setFotoPerfil(u.getFotoPerfil());
        dto.setActivo(u.isActivo());
        if (u.getSede() != null) {
            dto.setSedeId(u.getSede().getId());
            dto.setSedeNombre(u.getSede().getNombre());
        }
        return dto;
    }
}
