package com.nexus.project_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity // Diz ao código que isso é uma tabela
@Table(name = "usuarios") // Dá o nome "usuarios" para a tabela
@Data // Boilerplate
@EqualsAndHashCode(of = "id") // Garante que a comparação seja feita apenas pelo id
public class Usuario {

    @Id // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 100)
    private String nome;

    @Email(message = "Formato de email inválido")
    @NotBlank(message = "O email é obrigatório")
    @Column(unique = true) // Garante que o email seja único
    private String email;

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 6)
    private String senha;

    @Enumerated(EnumType.STRING) // Garante que o role seja um enum
    @Column(length = 50)
    private Role role;

    public enum Role { // Enum para o role
        PROJECT_MANAGER,
        TEAM_MEMBER
    }
}
