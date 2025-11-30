package com.nexus.project_nexus.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjetoRequestDTO {

    @NotBlank(message = "O nome do projeto é obrigatório")
    @Size(min = 3, max = 255)
    private String nome;

    @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres")
    private String descricao;

    @NotNull(message = "A data de início é obrigatória")
    // @FutureOrPresent(message = "A data de início não pode ser no passado")
    private LocalDate dataInicio;

    @NotNull(message = "O prazo final é obrigatório")
    // @FutureOrPresent(message = "O prazo final não pode ser no passado")
    private LocalDate prazoFinal;
}
