package com.dojo.system.service;

import com.dojo.system.dto.UsuarioDTO;
import com.dojo.system.entity.Rol;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface IUsuarioServicio {
    List<UsuarioDTO> listarTodos();
    List<UsuarioDTO> listarPorRol(Rol rol);
    UsuarioDTO buscarPorId(Long id);
    UsuarioDTO crear(UsuarioDTO dto, MultipartFile foto);
    UsuarioDTO actualizarDatos(Long id, UsuarioDTO dto, MultipartFile foto);
    void desactivar(Long id);
    void eliminar(Long id);
    UsuarioDTO buscarPorEmail(String email);
}
