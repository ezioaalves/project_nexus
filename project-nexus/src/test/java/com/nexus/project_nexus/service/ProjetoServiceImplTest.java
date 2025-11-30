package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.ProjetoRequestDTO;
import com.nexus.project_nexus.dto.ProjetoResponseDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;
import com.nexus.project_nexus.model.*;
import com.nexus.project_nexus.repository.ProjetoRepository;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProjetoService Unit Tests")
class ProjetoServiceImplTest {

    @Mock
    private ProjetoRepository projetoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProjetoServiceImpl projetoService;

    private Projeto projeto;
    private ProjetoRequestDTO projetoRequestDTO;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        projeto = new Projeto();
        projeto.setId(1L);
        projeto.setNome("Projeto Teste");
        projeto.setDescricao("Descrição do projeto teste");
        projeto.setDataInicio(LocalDate.of(2025, 1, 1));
        projeto.setPrazoFinal(LocalDate.of(2025, 12, 31));
        projeto.setStatus(ProjetoStatus.PLANEJADO);
        projeto.setMembros(new HashSet<>());
        projeto.setTarefas(new ArrayList<>());

        projetoRequestDTO = new ProjetoRequestDTO();
        projetoRequestDTO.setNome("Projeto Teste");
        projetoRequestDTO.setDescricao("Descrição do projeto teste");
        projetoRequestDTO.setDataInicio(LocalDate.of(2025, 1, 1));
        projetoRequestDTO.setPrazoFinal(LocalDate.of(2025, 12, 31));

        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Usuário Teste");
        usuario.setEmail("teste@teste.com");
        usuario.setRole(Usuario.Role.TEAM_MEMBER);
    }

    @Test
    @DisplayName("Should return all projects")
    void testGetAllProjects() {
        // Given
        List<Projeto> projetos = Arrays.asList(projeto);
        when(projetoRepository.findAll()).thenReturn(projetos);

        // When
        List<ProjetoResponseDTO> result = projetoService.getAllProjects();

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNome()).isEqualTo("Projeto Teste");
        verify(projetoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return project by ID when project exists")
    void testGetProjectById_Success() {
        // Given
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));

        // When
        ProjetoResponseDTO result = projetoService.getProjectById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getNome()).isEqualTo("Projeto Teste");
        assertThat(result.getDescricao()).isEqualTo("Descrição do projeto teste");
        verify(projetoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when project does not exist")
    void testGetProjectById_NotFound() {
        // Given
        when(projetoRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> projetoService.getProjectById(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Projeto com ID 999 não encontrado");
        verify(projetoRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Should create project successfully")
    void testCreateProject_Success() {
        // Given
        when(projetoRepository.save(any(Projeto.class))).thenReturn(projeto);

        // When
        ProjetoResponseDTO result = projetoService.createProject(projetoRequestDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getNome()).isEqualTo("Projeto Teste");
        verify(projetoRepository, times(1)).save(any(Projeto.class));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when end date is before start date")
    void testCreateProject_InvalidDates() {
        // Given
        projetoRequestDTO.setDataInicio(LocalDate.of(2025, 12, 31));
        projetoRequestDTO.setPrazoFinal(LocalDate.of(2025, 1, 1));

        // When / Then
        assertThatThrownBy(() -> projetoService.createProject(projetoRequestDTO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("prazo final do projeto não pode ser anterior à data de início");
        verify(projetoRepository, never()).save(any(Projeto.class));
    }

    @Test
    @DisplayName("Should update project successfully")
    void testUpdateProject_Success() {
        // Given
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        when(projetoRepository.save(any(Projeto.class))).thenReturn(projeto);

        projetoRequestDTO.setNome("Projeto Atualizado");

        // When
        ProjetoResponseDTO result = projetoService.updateProject(1L, projetoRequestDTO);

        // Then
        assertThat(result).isNotNull();
        verify(projetoRepository, times(1)).findById(1L);
        verify(projetoRepository, times(1)).save(any(Projeto.class));
    }

    @Test
    @DisplayName("Should delete project when it has no pending tasks")
    void testDeleteProject_Success() {
        // Given
        Tarefa tarefaConcluida = new Tarefa();
        tarefaConcluida.setStatus(TarefaStatus.DONE);
        projeto.getTarefas().add(tarefaConcluida);

        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        doNothing().when(projetoRepository).delete(projeto);

        // When
        projetoService.deleteProject(1L);

        // Then
        verify(projetoRepository, times(1)).findById(1L);
        verify(projetoRepository, times(1)).delete(projeto);
    }

    @Test
    @DisplayName("Should throw IllegalStateException when project has pending tasks")
    void testDeleteProject_WithPendingTasks() {
        // Given
        Tarefa tarefaPendente = new Tarefa();
        tarefaPendente.setStatus(TarefaStatus.TODO);
        projeto.getTarefas().add(tarefaPendente);

        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));

        // When / Then
        assertThatThrownBy(() -> projetoService.deleteProject(1L))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("possui tarefas pendentes");
        verify(projetoRepository, times(1)).findById(1L);
        verify(projetoRepository, never()).delete(any(Projeto.class));
    }

    @Test
    @DisplayName("Should allocate member to project successfully")
    void testAllocateMember_Success() {
        // Given
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(projetoRepository.save(any(Projeto.class))).thenReturn(projeto);

        // When
        ProjetoResponseDTO result = projetoService.allocateMember(1L, 1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(projeto.getMembros()).contains(usuario);
        verify(projetoRepository, times(1)).findById(1L);
        verify(usuarioRepository, times(1)).findById(1L);
        verify(projetoRepository, times(1)).save(projeto);
    }

    @Test
    @DisplayName("Should throw EntityNotFoundException when user does not exist")
    void testAllocateMember_UserNotFound() {
        // Given
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));
        when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> projetoService.allocateMember(1L, 999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Usuário com ID 999 não encontrado");
        verify(projetoRepository, times(1)).findById(1L);
        verify(usuarioRepository, times(1)).findById(999L);
        verify(projetoRepository, never()).save(any(Projeto.class));
    }

    @Test
    @DisplayName("Should get project members successfully")
    void testGetProjectMembers_Success() {
        // Given
        projeto.getMembros().add(usuario);
        when(projetoRepository.findById(1L)).thenReturn(Optional.of(projeto));

        // When
        List<UsuarioResponseDTO> result = projetoService.getProjectMembers(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNome()).isEqualTo("Usuário Teste");
        verify(projetoRepository, times(1)).findById(1L);
    }
}
