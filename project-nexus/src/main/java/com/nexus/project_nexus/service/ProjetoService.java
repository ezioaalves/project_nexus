package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.ProjetoRequestDTO;
import com.nexus.project_nexus.dto.ProjetoResponseDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;

import java.util.List;

public interface ProjetoService {
    List<ProjetoResponseDTO> getAllProjects();
    ProjetoResponseDTO getProjectById(Long id);
    ProjetoResponseDTO createProject(ProjetoRequestDTO projetoDTO);
    ProjetoResponseDTO updateProject(Long id, ProjetoRequestDTO projetoDTO);
    void deleteProject(Long id);
    ProjetoResponseDTO allocateMember(Long projectId, Long userId);
    List<UsuarioResponseDTO> getProjectMembers(Long projectId);
}
