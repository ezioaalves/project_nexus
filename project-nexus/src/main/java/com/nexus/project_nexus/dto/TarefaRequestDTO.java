package com.nexus.project_nexus.dto;

import com.nexus.project_nexus.model.TarefaPrioridade;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TarefaRequestDTO {

    @NotBlank(message = "O título da tarefa é obrigatório")
    @Size(min = 3, max = 255)
    private String titulo;

    @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres")
    private String descricao;

    @NotNull(message = "A prioridade da tarefa é obrigatória")
    private TarefaPrioridade prioridade;

    @NotNull(message = "O prazo da tarefa é obrigatório")
    @FutureOrPresent(message = "O prazo da tarefa não pode ser no passado")
    private LocalDate prazo;

    @NotNull(message = "A tarefa deve pertencer a um projeto")
    private Long projetoId;

    // The user responsible for the task can be assigned later
    private Long usuarioResponsavelId;
}
