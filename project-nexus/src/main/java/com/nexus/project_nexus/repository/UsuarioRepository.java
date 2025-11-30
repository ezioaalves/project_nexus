package com.nexus.project_nexus.repository;

import com.nexus.project_nexus.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    java.util.Optional<Usuario> findByEmail(String email);
}

// JpaRepository é uma interface que fornece métodos para operações de banco de
// dados (Como save, findBy, delete, etc)