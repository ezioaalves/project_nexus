package com.nexus.project_nexus.dto;

import com.nexus.project_nexus.model.ProjetoStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjetoResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate prazoFinal;
    private ProjetoStatus status;
    // In the future, we can add lists of tasks and members here
    // private List<TarefaResponseDTO> tarefas;
    // private List<UsuarioResponseDTO> membros;
}
