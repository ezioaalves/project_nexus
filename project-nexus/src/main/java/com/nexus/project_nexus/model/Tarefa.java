package com.nexus.project_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
@Data
@EqualsAndHashCode(of = "id")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título da tarefa é obrigatório")
    @Size(min = 3, max = 255)
    private String titulo;

    @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "A prioridade da tarefa é obrigatória")
    private TarefaPrioridade prioridade;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status da tarefa é obrigatório")
    private TarefaStatus status;

    @NotNull(message = "O prazo da tarefa é obrigatório")
    private LocalDate prazo;

    // Relacionamento Many-to-One com Projeto (muitas tarefas pertencem a um
    // projeto)
    // Este é o lado "proprietário" do relacionamento bidirecional com Projeto
    @ManyToOne(fetch = FetchType.LAZY) // Carrega o Projeto apenas quando necessário
    @JoinColumn(name = "projeto_id", nullable = false) // Coluna de chave estrangeira na tabela de tarefas
    @NotNull(message = "A tarefa deve pertencer a um projeto")
    private Projeto projeto;

    // Relacionamento Many-to-One com Usuario (uma tarefa pode ser atribuída a um
    // usuário)
    @ManyToOne(fetch = FetchType.LAZY) // Carrega o Usuario apenas quando necessário
    @JoinColumn(name = "usuario_id") // Coluna de chave estrangeira na tabela de tarefas (pode ser nula)
    private Usuario usuarioResponsavel; // Pode ser nulo se a tarefa ainda não foi atribuída
}
