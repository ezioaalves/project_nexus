# Diagrama de Entidade-Relacionamento (DER)

Este documento descreve o Diagrama de Entidade-Relacionamento (DER) do projeto, com base nas entidades JPA (`Usuario`, `Projeto`, `Tarefa`) encontradas no código fonte.

### Entidades e Atributos

1.  **`Usuario`** (Tabela: `usuarios`)
    *   `id` (PK, Long)
    *   `nome` (String)
    *   `email` (String, Unique)
    *   `senha` (String)
    *   `role` (Enum: `PROJECT_MANAGER`, `TEAM_MEMBER`)

2.  **`Projeto`** (Tabela: `projetos`)
    *   `id` (PK, Long)
    *   `nome` (String)
    *   `descricao` (String)
    *   `dataInicio` (LocalDate)
    *   `prazoFinal` (LocalDate)
    *   `status` (Enum: `PLANEJAMENTO`, `EM_ANDAMENTO`, `CONCLUIDO`, etc.)

3.  **`Tarefa`** (Tabela: `tarefas`)
    *   `id` (PK, Long)
    *   `titulo` (String)
    *   `descricao` (String)
    *   `prioridade` (Enum: `BAIXA`, `MEDIA`, `ALTA`)
    *   `status` (Enum: `A_FAZER`, `EM_PROGRESSO`, `CONCLUIDA`)
    *   `prazo` (LocalDate)
    *   `projeto_id` (FK ref. `projetos`)
    *   `usuario_id` (FK ref. `usuarios`)

### Relacionamentos

```mermaid
erDiagram
    USUARIO ||--o{ TAREFA : "é responsável por"
    USUARIO }|--|{ PROJETO : "é membro de"
    PROJETO ||--|{ TAREFA : "possui"

    USUARIO {
        Long id PK
        String nome
        String email
        String senha
        Role role
    }

    PROJETO {
        Long id PK
        String nome
        String descricao
        LocalDate dataInicio
        LocalDate prazoFinal
        ProjetoStatus status
    }

    TAREFA {
        Long id PK
        String titulo
        String descricao
        TarefaPrioridade prioridade
        TarefaStatus status
        LocalDate prazo
        Long projeto_id FK
        Long usuario_id FK
    }
```

**Detalhes dos Relacionamentos:**

1.  **Projeto 1:N Tarefa (Um para Muitos)**
    *   Um **Projeto** pode ter várias **Tarefas**.
    *   Uma **Tarefa** pertence obrigatoriamente a um único **Projeto**.
    *   *Configuração:* `CascadeType.ALL`, `orphanRemoval = true` (se excluir o projeto, exclui as tarefas).

2.  **Projeto N:N Usuario (Muitos para Muitos)**
    *   Um **Projeto** tem vários membros (**Usuarios**).
    *   Um **Usuario** pode ser membro de vários **Projetos**.
    *   *Implementação:* Tabela de junção `projeto_membros` (`projeto_id`, `usuario_id`).

3.  **Usuario 1:N Tarefa (Um para Muitos)**
    *   Um **Usuario** pode ser responsável por várias **Tarefas**.
    *   Uma **Tarefa** pode ter (opcionalmente) um **Usuario** responsável.
