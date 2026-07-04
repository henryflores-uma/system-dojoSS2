package com.dojo.system.controller;

import com.dojo.system.dto.LoginRequest;
import com.dojo.system.dto.LoginResponse;
import com.dojo.system.service.IAutenticacionServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AutenticacionControlador {

    private final IAutenticacionServicio autenticacionServicio;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(autenticacionServicio.login(request));
    }
}
