package com.nexus.project_nexus.dto;

import com.nexus.project_nexus.model.TarefaPrioridade;
import com.nexus.project_nexus.model.TarefaStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TarefaResponseDTO {
    private Long id;
    private String titulo;
    private String descricao;
    private TarefaPrioridade prioridade;
    private TarefaStatus status;
    private LocalDate prazo;
    private Long projetoId;
    private Long usuarioResponsavelId;
}
