## **Projeto Prático – Desenvolvimento de Sistemas Corporativos (ADS)**

### **Objetivo:**  O projeto da disciplina de DSC tem como objetivo aplicar, de forma prática e integrada, os conceitos estudados ao longo da disciplina **Desenvolvimento de Sistemas Corporativos**. 

### O trabalho basicamente se concentra no **desenvolvimento de uma API RESTful** utilizando o **Spring Boot**, estruturada em camadas e seguindo **boas práticas de projetos corporativos**. 

O aluno deverá propor um **tema de aplicação** (como controle de vendas, gestão de cursos, biblioteca, estoque, pedidos, etc.) e definir as **entidades e APIs** que compõem o sistema. O projeto será desenvolvido em **duas etapas (bimestres)** que será evoluido gradualmente 

## **1ª Entrega – API Estruturada e Persistência (1º Bimestre)**

Objetivo: Construir uma API funcional e organizada, utilizando **Spring Boot**, **Spring Data JPA** e **arquitetura em camadas**.

### **Requisitos mínimos**

* Projeto estruturado em camadas:

  * `model`, `repository`, `service` e `controller`;

* Uso do **Spring Data JPA** com PostgreSQL;

* Validação de dados com **Bean Validation** (`@NotNull`, `@Email`, etc.);

* Uso de **DTOs** e boas práticas de retorno nas APIs;

* Aplicação de **regras de negócio** na camada Service;

* Documentação básica dos endpoints (README ou Swagger).

### **Entrega 1**

* Projeto publicado no **GitHub** (com README explicativo);  
* Documento ou slide contendo:

  * Tema do projeto e justificativa;  
  * Diagrama das entidades e relacionamentos;  
  * Lista de endpoints.  
  * Projeto dockerizado

## **2ª Entrega – Autenticação, Segurança e Boas Práticas (2º Bimestre)**

**Objetivo:** Evoluir a API desenvolvida no 1º bimestre adicionando **mecanismos de autenticação e autorização**, aplicando **Spring Security** e boas práticas de segurança corporativa e finalização dos endpoints.  
**Requisitos mínimos**

* Implementar **autenticação de usuários** utilizando **Spring Security**;  
* Melhorar documentação da API (Swagger com autenticação via token);  
  Revisar e aplicar **boas práticas de versionamento**, nomenclatura e status HTTP.  
  Documento ou apresentação contendo:  
  * Descrição da autenticação implementada;  
  * Fluxo de login e autorização;  
  * Rotas públicas e protegidas;  
  * Demonstração de requisições autenticadas (Postman ou Swagger).  
* Implementação de cache para os endpoint que seja possivel realizar.  
* Desenvolvimento de Teste unitário e teste de integração.  
* Implementação de CI/CD   
* Hosepagem da aplicação em uma VPS.

  

