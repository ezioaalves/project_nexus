package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.TarefaRequestDTO;
import com.nexus.project_nexus.dto.TarefaResponseDTO;
import com.nexus.project_nexus.model.TarefaStatus;

import java.util.List;

public interface TarefaService {
    TarefaResponseDTO getTaskById(Long id);
    List<TarefaResponseDTO> getTasksByProjectId(Long projectId);
    // In a real app, this would get the user from the security context
    List<TarefaResponseDTO> getTasksForUser(Long userId);
    TarefaResponseDTO createTask(TarefaRequestDTO tarefaDTO);
    TarefaResponseDTO updateTask(Long id, TarefaRequestDTO tarefaDTO);
    void deleteTask(Long id);
    TarefaResponseDTO assignTask(Long taskId, Long userId);
    TarefaResponseDTO updateTaskStatus(Long taskId, TarefaStatus status);
}
