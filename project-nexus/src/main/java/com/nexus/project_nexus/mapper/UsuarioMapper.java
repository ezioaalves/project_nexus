package com.nexus.project_nexus.mapper;

import com.nexus.project_nexus.dto.UsuarioRequestDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;
import com.nexus.project_nexus.model.Usuario;

public class UsuarioMapper {

    private UsuarioMapper() {
        // Private constructor to prevent instantiation
    }

    public static Usuario toEntity(UsuarioRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        // Temporarily, we'll store the password directly.
        // Once Spring Security is integrated, we'll hash it here.
        usuario.setSenha(dto.getSenha());
        usuario.setRole(dto.getRole());
        return usuario;
    }

    public static UsuarioResponseDTO toDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());
        dto.setRole(usuario.getRole());
        return dto;
    }

    // This method could be used for updating an existing user from a DTO
    public static void updateEntityFromDTO(UsuarioRequestDTO dto, Usuario usuario) {
        if (dto == null || usuario == null) {
            return;
        }
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        // Password update should be handled carefully, typically hashing here.
        usuario.setSenha(dto.getSenha()); // This will be hashed later
        usuario.setRole(dto.getRole());
    }
}
