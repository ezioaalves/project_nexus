package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.UsuarioRequestDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;
import com.nexus.project_nexus.model.Usuario;
import com.nexus.project_nexus.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UsuarioService Unit Tests")
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private Usuario usuario;
    private UsuarioRequestDTO usuarioRequestDTO;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("João Silva");
        usuario.setEmail("joao.silva@email.com");
        usuario.setSenha("senha123");
        usuario.setRole(Usuario.Role.TEAM_MEMBER);

        usuarioRequestDTO = new UsuarioRequestDTO();
        usuarioRequestDTO.setNome("João Silva");
        usuarioRequestDTO.setEmail("joao.silva@email.com");
        usuarioRequestDTO.setSenha("senha123");
        usuarioRequestDTO.setRole(Usuario.Role.TEAM_MEMBER);
    }

    @Test
    @DisplayName("Should return all users")
    void testGetAllUsers() {
        // Given
        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setNome("Maria Santos");
        usuario2.setEmail("maria.santos@email.com");
        usuario2.setRole(Usuario.Role.PROJECT_MANAGER);

        List<Usuario> usuarios = Arrays.asList(usuario, usuario2);
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        // When
        List<UsuarioResponseDTO> result = usuarioService.getAllUsers();

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getNome()).isEqualTo("João Silva");
        assertThat(result.get(1).getNome()).isEqualTo("Maria Santos");
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return empty list when no users exist")
    void testGetAllUsers_EmptyList() {
        // Given
        when(usuarioRepository.findAll()).thenReturn(Arrays.asList());

        // When
        List<UsuarioResponseDTO> result = usuarioService.getAllUsers();

        // Then
        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return user by ID when user exists")
    void testGetUserById_Success() {
        // Given
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        // When
        UsuarioResponseDTO result = usuarioService.getUserById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNome()).isEqualTo("João Silva");
        assertThat(result.getEmail()).isEqualTo("joao.silva@email.com");
        assertThat(result.getRole()).isEqualTo(Usuario.Role.TEAM_MEMBER);
        verify(usuarioRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when user does not exist")
    void testGetUserById_NotFound() {
        // Given
        when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> usuarioService.getUserById(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Usuário com ID 999 não encontrado");
        verify(usuarioRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Should create user successfully")
    void testCreateUser_Success() {
        // Given
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        // When
        UsuarioResponseDTO result = usuarioService.createUser(usuarioRequestDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getNome()).isEqualTo("João Silva");
        assertThat(result.getEmail()).isEqualTo("joao.silva@email.com");
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Should create project manager successfully")
    void testCreateUser_ProjectManager() {
        // Given
        usuarioRequestDTO.setRole(Usuario.Role.PROJECT_MANAGER);
        usuario.setRole(Usuario.Role.PROJECT_MANAGER);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        // When
        UsuarioResponseDTO result = usuarioService.createUser(usuarioRequestDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getRole()).isEqualTo(Usuario.Role.PROJECT_MANAGER);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Should update user successfully")
    void testUpdateUser_Success() {
        // Given
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        usuarioRequestDTO.setNome("João Silva Updated");
        usuarioRequestDTO.setEmail("joao.updated@email.com");

        // When
        UsuarioResponseDTO result = usuarioService.updateUser(1L, usuarioRequestDTO);

        // Then
        assertThat(result).isNotNull();
        verify(usuarioRepository, times(1)).findById(1L);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when updating non-existent user")
    void testUpdateUser_NotFound() {
        // Given
        when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> usuarioService.updateUser(999L, usuarioRequestDTO))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Usuário com ID 999 não encontrado");
        verify(usuarioRepository, times(1)).findById(999L);
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should delete user successfully")
    void testDeleteUser_Success() {
        // Given
        when(usuarioRepository.existsById(1L)).thenReturn(true);
        doNothing().when(usuarioRepository).deleteById(1L);

        // When
        usuarioService.deleteUser(1L);

        // Then
        verify(usuarioRepository, times(1)).existsById(1L);
        verify(usuarioRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when deleting non-existent user")
    void testDeleteUser_NotFound() {
        // Given
        when(usuarioRepository.existsById(999L)).thenReturn(false);

        // When / Then
        assertThatThrownBy(() -> usuarioService.deleteUser(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Usuário com ID 999 não encontrado");
        verify(usuarioRepository, times(1)).existsById(999L);
        verify(usuarioRepository, never()).deleteById(any());
    }
}
