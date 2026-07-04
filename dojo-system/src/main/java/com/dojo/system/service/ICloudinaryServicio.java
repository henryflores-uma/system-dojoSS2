package com.dojo.system.service;

import org.springframework.web.multipart.MultipartFile;

public interface ICloudinaryServicio {
    String subirImagen(MultipartFile archivo, String carpeta);
    void eliminarImagen(String publicId);
}
