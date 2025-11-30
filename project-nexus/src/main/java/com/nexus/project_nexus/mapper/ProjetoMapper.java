package com.nexus.project_nexus.mapper;

import com.nexus.project_nexus.dto.ProjetoRequestDTO;
import com.nexus.project_nexus.dto.ProjetoResponseDTO;
import com.nexus.project_nexus.model.Projeto;
import com.nexus.project_nexus.model.ProjetoStatus;

public class ProjetoMapper {

    private ProjetoMapper() {
        // Private constructor to prevent instantiation
    }

    public static Projeto toEntity(ProjetoRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Projeto projeto = new Projeto();
        projeto.setNome(dto.getNome());
        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setPrazoFinal(dto.getPrazoFinal());
        // A new project starts in the "PLANNED" state by default
        projeto.setStatus(ProjetoStatus.PLANEJADO);
        return projeto;
    }

    public static ProjetoResponseDTO toDTO(Projeto projeto) {
        if (projeto == null) {
            return null;
        }
        ProjetoResponseDTO dto = new ProjetoResponseDTO();
        dto.setId(projeto.getId());
        dto.setNome(projeto.getNome());
        dto.setDescricao(projeto.getDescricao());
        dto.setDataInicio(projeto.getDataInicio());
        dto.setPrazoFinal(projeto.getPrazoFinal());
        dto.setStatus(projeto.getStatus());
        return dto;
    }

    public static void updateEntityFromDTO(ProjetoRequestDTO dto, Projeto projeto) {
        if (dto == null || projeto == null) {
            return;
        }
        projeto.setNome(dto.getNome());
        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setPrazoFinal(dto.getPrazoFinal());
        // Status updates should be handled by a specific service method, not here.
    }
}
