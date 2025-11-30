package com.nexus.project_nexus.mapper;

import com.nexus.project_nexus.dto.TarefaRequestDTO;
import com.nexus.project_nexus.dto.TarefaResponseDTO;
import com.nexus.project_nexus.model.Tarefa;
import com.nexus.project_nexus.model.TarefaStatus;

public class TarefaMapper {

    private TarefaMapper() {
        // Private constructor
    }

    public static Tarefa toEntity(TarefaRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setPrioridade(dto.getPrioridade());
        tarefa.setPrazo(dto.getPrazo());
        // New tasks start with TODO status
        tarefa.setStatus(TarefaStatus.TODO);
        // The project and responsible user will be set in the service layer
        return tarefa;
    }

    public static TarefaResponseDTO toDTO(Tarefa tarefa) {
        if (tarefa == null) {
            return null;
        }
        TarefaResponseDTO dto = new TarefaResponseDTO();
        dto.setId(tarefa.getId());
        dto.setTitulo(tarefa.getTitulo());
        dto.setDescricao(tarefa.getDescricao());
        dto.setPrioridade(tarefa.getPrioridade());
        dto.setStatus(tarefa.getStatus());
        dto.setPrazo(tarefa.getPrazo());
        if (tarefa.getProjeto() != null) {
            dto.setProjetoId(tarefa.getProjeto().getId());
        }
        if (tarefa.getUsuarioResponsavel() != null) {
            dto.setUsuarioResponsavelId(tarefa.getUsuarioResponsavel().getId());
        }
        return dto;
    }

    public static void updateEntityFromDTO(TarefaRequestDTO dto, Tarefa tarefa) {
        if (dto == null || tarefa == null) {
            return;
        }
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setPrioridade(dto.getPrioridade());
        tarefa.setPrazo(dto.getPrazo());
        // Project and user assignment are handled in the service
    }
}
