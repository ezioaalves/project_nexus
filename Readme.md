# Project Nexus – API de Gerenciamento de Projetos Corporativos

## 1. Visão Geral

O **Project Nexus** é uma API RESTful desenvolvida para atuar como o *backend* de um sistema corporativo de gerenciamento de projetos. Diferente de listas de tarefas simples, o foco do sistema é o **gerenciamento de recursos** e a governança de múltiplos projetos simultâneos.



O projeto visa aplicar os conceitos de **Desenvolvimento de Sistemas Corporativos**, utilizando **Spring Boot**, arquitetura em camadas e boas práticas de engenharia de software.



## 2. Executando com Docker

O único pré-requisito para executar este projeto é ter o **Docker** e o **Docker Compose** instalados.



Com o Docker em execução, basta executar o seguinte comando na raiz do projeto para construir e iniciar a aplicação e o banco de dados:

```bash

docker-compose up --build

```

Após a execução, a API estará disponível em `http://localhost:8080` e a documentação interativa (Swagger UI) em `http://localhost:8080/swagger-ui.html`.



Para parar todos os serviços, pressione `Ctrl+C` no terminal ou execute `docker-compose down`.



## 3. Justificativa do Tema

A escolha do tema "Gerenciamento de Projetos" justifica-se pela sua complexidade inerente, que permite explorar todos os requisitos técnicos da disciplina:

* **Complexidade de Dados:** Relacionamentos claros entre Projetos, Tarefas e Usuários.

* **Regras de Negócio:** Validações lógicas robustas (ex: prazos, alocação) que justificam uma camada de `Service` rica.

* **Segurança (2º Bimestre):** Hierarquia clara de permissões (`Manager` vs `Member`), ideal para implementação do Spring Security.



## 4. Entidades e Relacionamentos

O sistema será fundamentado nas seguintes entidades principais:



* **Usuario:** Representa os atores do sistema.

    * *Atributos:* ID, Nome, Email, Senha, Role (`PROJECT_MANAGER`, `TEAM_MEMBER`).

* **Projeto:** O container principal de trabalho.

    * *Atributos:* ID, Nome, Descrição, Data de Início, Prazo Final, Status.

    * *Relacionamentos:* Possui muitas *Tarefas*; Possui muitos *Usuarios* (Equipe alocada).

* **Tarefa:** A unidade de trabalho.

    * *Atributos:* ID, Título, Descrição, Prioridade, Status (`TODO`, `DOING`, `DONE`), Prazo.

    * *Relacionamentos:* Pertence a um *Projeto*; Pode ser atribuída a um *Usuario*.



## 5. Funcionalidades Principais (Endpoints)



### 5.1. Gerenciamento de Usuários

* **POST** `/users` - Criar novo usuário.

* **GET** `/users` - Listar todos os usuários.

* **GET** `/users/{id}` - Obter usuário por ID.

* **PUT** `/users/{id}` - Atualizar usuário.

* **DELETE** `/users/{id}` - Excluir usuário.



### 5.2. Gerenciamento de Projetos

* **POST** `/projects` - Criar novo projeto.

* **GET** `/projects` - Listar todos os projetos.

* **GET** `/projects/{id}` - Detalhar projeto.

* **PUT** `/projects/{id}` - Atualizar dados do projeto.

* **DELETE** `/projects/{id}` - Excluir projeto (sujeito a regras de negócio).

* **POST** `/projects/{projectId}/allocation` - Alocar um membro da equipe ao projeto.

* **GET** `/projects/{projectId}/members` - Listar membros da equipe de um projeto.



### 5.3. Gerenciamento de Tarefas

* **POST** `/tasks` - Criar tarefa e vincular a um projeto.

* **GET** `/tasks/{id}` - Obter tarefa por ID.

* **PUT** `/tasks/{id}` - Atualizar dados da tarefa.

* **DELETE** `/tasks/{id}` - Excluir tarefa.

* **GET** `/tasks/project/{projectId}` - Listar tarefas de um projeto.

* **PUT** `/tasks/{taskId}/assign` - Atribuir tarefa a um membro.

* **PATCH** `/tasks/{taskId}/status` - Atualizar status da tarefa.

* **GET** `/tasks/my-tasks?userId={userId}` - Listar tarefas atribuídas a um usuário.



## 6. Regras de Negócio (Camada Service)

Estas regras foram implementadas para garantir a integridade do sistema:



1.  **Consistência de Prazos:** O prazo de uma `Tarefa` não pode ser superior ao prazo final do `Projeto` ao qual pertence.

2.  **Restrição de Alocação:** Uma `Tarefa` só pode ser atribuída a um `Usuario` se este estiver previamente alocado na equipe do `Projeto`.

3.  **Integridade de Exclusão:** Um `Projeto` não pode ser excluído se possuir tarefas com status diferente de "Concluída" (`DONE`).

4.  **Validação de Status:** A transição de status das tarefas deve seguir um fluxo lógico. *(Obs: A estrutura para esta regra está implementada, mas a lógica de transição específica ainda não foi adicionada.)*



## 7. Roadmap Técnico



### 1ª Entrega: Estrutura e Persistência

* [x] Configuração do Spring Boot com PostgreSQL.

* [x] Modelagem das entidades e Repositories (Spring Data JPA).

* [x] Implementação dos DTOs e Mappers.

* [x] Camada Service com as Regras de Negócio citadas.

* [x] Controllers com documentação básica e validação (`@Valid`).

* [x] Dockerização da aplicação.



### 2ª Entrega: Segurança e Qualidade

* [ ] Implementação do Spring Security (JWT).

* [ ] Definição de Roles (`ROLE_PROJECT_MANAGER`, `ROLE_TEAM_MEMBER`).

* [ ] Testes Unitários e de Integração.

* [ ] Pipeline de CI/CD.

* [ ] Hospedagem em VPS.
