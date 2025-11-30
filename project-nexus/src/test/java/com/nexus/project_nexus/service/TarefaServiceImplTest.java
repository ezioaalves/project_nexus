package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.TarefaRequestDTO;
import com.nexus.project_nexus.dto.TarefaResponseDTO;
import com.nexus.project_nexus.model.*;
import com.nexus.project_nexus.repository.ProjetoRepository;
import com.nexus.project_nexus.repository.TarefaRepository;
import com.nexus.project_nexus.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TarefaService Unit Tests")
class TarefaServiceImplTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @Mock
    private ProjetoRepository projetoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private TarefaServiceImpl tarefaService;

    private Tarefa tarefa;
    private TarefaRequestDTO tarefaRequestDTO;
    private Projeto projeto;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        projeto = new Projeto();
        projeto.setId(1L);
        projeto.setNome("Projeto Teste");
        projeto.setDataInicio(LocalDate.of(2025, 1, 1));
        projeto.setPrazoFinal(LocalDate.of(2025, 12, 31));
        projeto.setMembros(new HashSet<>());

        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Usuário Teste");
        usuario.setEmail("teste@teste.com");
        usuario.setRole(Usuario.Role.TEAM_MEMBER);

        projeto.getMembros().add(usuario);

        tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTitulo("Tarefa Teste");
        tarefa.setDescricao("Descrição da tarefa teste");
        tarefa.setPrioridade(TarefaPrioridade.MEDIA);
        tarefa.setPrazo(LocalDate.of(2025, 6, 30));
        tarefa.setStatus(TarefaStatus.TODO);
        tarefa.setProjeto(projeto);
        tarefa.setUsuarioResponsavel(usuario);

        tarefaRequestDTO = new TarefaRequestDTO();
        tarefaRequestDTO.setTitulo("Tarefa Teste");
        tarefaRequestDTO.setDescricao("Descrição da tarefa teste");
        tarefaRequestDTO.setPrioridade(TarefaPrioridade.MEDIA);
        tarefaRequestDTO.setPrazo(LocalDate.of(2025, 6, 30));
        tarefaRequestDTO.setProjetoId(1L);
    }

    @Test
    @DisplayName("Should return task by ID when task exists")
    void testGetTaskById_Success() {
        // Given
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));

        // When
        TarefaResponseDTO result = tarefaService.getTaskById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitulo()).isEqualTo("Tarefa Teste");
        assertThat(result.getPrioridade()).isEqualTo(TarefaPrioridade.MEDIA);
        verify(tarefaRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when task does not exist")
    void testGetTaskById_NotFound() {
        // Given
        when(tarefaRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> tarefaService.getTaskById(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Tarefa com ID 999 não encontrada");
        verify(tarefaRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Should return tasks by project ID")
    void testGetTasksByProjectId_Success() {
        // Given
        when(projetoRepository.existsById(1L)).thenReturn(true);
        when(tarefaRepository.findByProjetoId(1L)).thenReturn(Arrays.asList(tarefa));

        // When
        List<TarefaResponseDTO> result = tarefaService.getTasksByProjectId(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitulo()).isEqualTo("Tarefa Teste");
        verify(projetoRepository, times(1)).existsById(1L);
        verify(tarefaRepository, times(1)).findByProjetoId(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when project does not exist")
    void testGetTasksByProjectId_ProjectNotFound() {
        // Given
        when(projetoRepository.existsById(999L)).thenReturn(false);

        // When / Then
        assertThatThrownBy(() -> tarefaService.getTasksByProjectId(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Projeto com ID 999 não encontrado");
        verify(projetoRepository, times(1)).existsById(999L);
        verify(tarefaRepository, never()).findByProjetoId(any());
    }

    @Test
    @DisplayName("Should return tasks for user")
    void testGetTasksForUser_Success() {
        // Given
        when(usuarioRepository.existsById(1L)).thenReturn(true);
        when(tarefaRepository.findByUsuarioResponsavelId(1L)).thenReturn(Arrays.asList(tarefa));

        // When
        List<TarefaResponseDTO> result = tarefaService.getTasksForUser(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        verify(usuarioRepository, times(1)).existsById(1L);
        verify(tarefaRepository, times(1)).findByUsuarioResponsavelId(1L);
    }

    @Test
    @DisplayName("Should create task successfully")
    void testCreateTask_Success() {
        // Given
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        // When
        TarefaResponseDTO result = tarefaService.createTask(tarefaRequestDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitulo()).isEqualTo("Tarefa Teste");
        verify(projetoRepository, times(1)).findById(1L);
        verify(tarefaRepository, times(1)).save(any(Tarefa.class));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when task deadline is after project deadline")
    void testCreateTask_DeadlineAfterProjectDeadline() {
        // Given
        tarefaRequestDTO.setPrazo(LocalDate.of(2026, 1, 1)); // After project deadline
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));

        // When / Then
        assertThatThrownBy(() -> tarefaService.createTask(tarefaRequestDTO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("prazo da tarefa não pode ser superior ao prazo final do projeto");
        verify(projetoRepository, times(1)).findById(1L);
        verify(tarefaRepository, never()).save(any(Tarefa.class));
    }

    @Test
    @DisplayName("Should update task successfully")
    void testUpdateTask_Success() {
        // Given
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        tarefaRequestDTO.setTitulo("Tarefa Atualizada");

        // When
        TarefaResponseDTO result = tarefaService.updateTask(1L, tarefaRequestDTO);

        // Then
        assertThat(result).isNotNull();
        verify(tarefaRepository, times(1)).findById(1L);
        verify(projetoRepository, times(1)).findById(1L);
        verify(tarefaRepository, times(1)).save(any(Tarefa.class));
    }

    @Test
    @DisplayName("Should delete task successfully")
    void testDeleteTask_Success() {
        // Given
        when(tarefaRepository.existsById(1L)).thenReturn(true);
        doNothing().when(tarefaRepository).deleteById(1L);

        // When
        tarefaService.deleteTask(1L);

        // Then
        verify(tarefaRepository, times(1)).existsById(1L);
        verify(tarefaRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when deleting non-existent task")
    void testDeleteTask_NotFound() {
        // Given
        when(tarefaRepository.existsById(999L)).thenReturn(false);

        // When / Then
        assertThatThrownBy(() -> tarefaService.deleteTask(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Tarefa com ID 999 não encontrada");
        verify(tarefaRepository, times(1)).existsById(999L);
        verify(tarefaRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Should assign task to user successfully")
    void testAssignTask_Success() {
        // Given
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        // When
        TarefaResponseDTO result = tarefaService.assignTask(1L, 1L);

        // Then
        assertThat(result).isNotNull();
        verify(tarefaRepository, times(1)).findById(1L);
        verify(usuarioRepository, times(1)).findById(1L);
        verify(tarefaRepository, times(1)).save(tarefa);
    }

    @Test
    @DisplayName("Should throw IllegalStateException when user is not project member")
    void testAssignTask_UserNotProjectMember() {
        // Given
        Usuario usuarioExterno = new Usuario();
        usuarioExterno.setId(2L);
        usuarioExterno.setNome("Usuário Externo");

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(usuarioExterno));

        // When / Then
        assertThatThrownBy(() -> tarefaService.assignTask(1L, 2L))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("só pode ser atribuída a um membro da equipe do projeto");
        verify(tarefaRepository, times(1)).findById(1L);
        verify(usuarioRepository, times(1)).findById(2L);
        verify(tarefaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should update task status successfully")
    void testUpdateTaskStatus_Success() {
        // Given
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        // When
        TarefaResponseDTO result = tarefaService.updateTaskStatus(1L, TarefaStatus.DOING);

        // Then
        assertThat(result).isNotNull();
        verify(tarefaRepository, times(1)).findById(1L);
        verify(tarefaRepository, times(1)).save(tarefa);
    }
}
