package com.dojo.system.service.impl;

import com.dojo.system.dto.LoginRequest;
import com.dojo.system.dto.LoginResponse;
import com.dojo.system.entity.Usuario;
import com.dojo.system.repository.UsuarioRepositorio;
import com.dojo.system.security.JwtUtil;
import com.dojo.system.service.IAutenticacionServicio;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionServicio implements IAutenticacionServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AutenticacionServicio(UsuarioRepositorio usuarioRepositorio, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepositorio.findByEmail(request.getEmail())
            .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

        if (!usuario.isActivo())
            throw new BadCredentialsException("Usuario inactivo");

        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena()))
            throw new BadCredentialsException("Credenciales inválidas");

        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol().name(), usuario.getId());
        String sedeNombre = usuario.getSede() != null ? usuario.getSede().getNombre() : null;

        return new LoginResponse(token, usuario.getId(), usuario.getNombres(),
            usuario.getApellidos(), usuario.getEmail(), usuario.getRol(), usuario.getFotoPerfil(), sedeNombre);
    }
}
