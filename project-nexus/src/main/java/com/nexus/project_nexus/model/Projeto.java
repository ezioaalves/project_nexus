package com.nexus.project_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "projetos")
@Data
@EqualsAndHashCode(of = "id")
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status do projeto é obrigatório")
    private ProjetoStatus status;

    // Relacionamento One-to-Many com Tarefas (um projeto tem muitas tarefas)
    // "mappedBy" indica que o relacionamento é gerenciado pelo campo "projeto" na classe Tarefa
    // CascadeType.ALL significa que operações como persistir, remover, etc., no Projeto
    // também se aplicam às Tarefas associadas.
    // orphanRemoval = true significa que se uma Tarefa for removida da lista de tarefas do projeto,
    // ela será deletada do banco de dados.
    @OneToMany(mappedBy = "projeto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarefa> tarefas;

    // Relacionamento Many-to-Many com Usuarios (um projeto pode ter muitos membros, e um membro pode estar em muitos projetos)
    // @JoinTable define a tabela de junção para o relacionamento muitos-para-muitos
    @ManyToMany
    @JoinTable(
        name = "projeto_membros", // Nome da tabela de junção
        joinColumns = @JoinColumn(name = "projeto_id"), // Coluna que referencia o Projeto nesta tabela
        inverseJoinColumns = @JoinColumn(name = "usuario_id") // Coluna que referencia o Usuario nesta tabela
    )
    private Set<Usuario> membros = new HashSet<>(); // Usar HashSet para evitar duplicatas e para melhor performance
}
