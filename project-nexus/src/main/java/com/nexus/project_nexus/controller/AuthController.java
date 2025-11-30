package com.nexus.project_nexus.controller;

import com.nexus.project_nexus.dto.LoginRequestDTO;
import com.nexus.project_nexus.mapper.UsuarioMapper;
import com.nexus.project_nexus.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        return usuarioRepository.findByEmail(loginRequest.getEmail())
                .map(usuario -> {
                    if (usuario.getSenha().equals(loginRequest.getSenha())) {
                        return ResponseEntity.ok(UsuarioMapper.toDTO(usuario));
                    }
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");
                })
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas"));
    }
}
