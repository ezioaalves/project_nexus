package com.nexus.project_nexus.dto;

import com.nexus.project_nexus.model.Usuario;
import lombok.Data;

@Data
public class UsuarioResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private Usuario.Role role;
}
