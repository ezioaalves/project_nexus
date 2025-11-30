package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.UsuarioRequestDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {
    List<UsuarioResponseDTO> getAllUsers();
    UsuarioResponseDTO getUserById(Long id);
    UsuarioResponseDTO createUser(UsuarioRequestDTO usuarioDTO);
    UsuarioResponseDTO updateUser(Long id, UsuarioRequestDTO usuarioDTO);
    void deleteUser(Long id);
}
