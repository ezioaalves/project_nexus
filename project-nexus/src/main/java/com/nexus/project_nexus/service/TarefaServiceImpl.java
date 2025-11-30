package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.TarefaRequestDTO;
import com.nexus.project_nexus.dto.TarefaResponseDTO;
import com.nexus.project_nexus.mapper.TarefaMapper;
import com.nexus.project_nexus.model.*;
import com.nexus.project_nexus.repository.ProjetoRepository;
import com.nexus.project_nexus.repository.TarefaRepository;
import com.nexus.project_nexus.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TarefaServiceImpl implements TarefaService {

    private final TarefaRepository tarefaRepository;
    private final ProjetoRepository projetoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public TarefaResponseDTO getTaskById(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa com ID " + id + " não encontrada."));
        return TarefaMapper.toDTO(tarefa);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> getTasksByProjectId(Long projectId) {
        if (!projetoRepository.existsById(projectId)) {
            throw new EntityNotFoundException("Projeto com ID " + projectId + " não encontrado.");
        }
        return tarefaRepository.findByProjetoId(projectId).stream()
                .map(TarefaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> getTasksForUser(Long userId) {
        if (!usuarioRepository.existsById(userId)) {
            throw new EntityNotFoundException("Usuário com ID " + userId + " não encontrado.");
        }
        return tarefaRepository.findByUsuarioResponsavelId(userId).stream()
                .map(TarefaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TarefaResponseDTO createTask(TarefaRequestDTO tarefaDTO) {
        Projeto projeto = projetoRepository.findById(tarefaDTO.getProjetoId())
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + tarefaDTO.getProjetoId() + " não encontrado."));

        // Business Rule: Task deadline cannot be after the project's deadline
        if (tarefaDTO.getPrazo().isAfter(projeto.getPrazoFinal())) {
            throw new IllegalArgumentException("O prazo da tarefa não pode ser superior ao prazo final do projeto.");
        }

        Tarefa tarefa = TarefaMapper.toEntity(tarefaDTO);
        tarefa.setProjeto(projeto);

        tarefa = tarefaRepository.save(tarefa);
        return TarefaMapper.toDTO(tarefa);
    }

    @Override
    public TarefaResponseDTO updateTask(Long id, TarefaRequestDTO tarefaDTO) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa com ID " + id + " não encontrada."));

        Projeto projeto = projetoRepository.findById(tarefaDTO.getProjetoId())
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + tarefaDTO.getProjetoId() + " não encontrado."));

        if (tarefaDTO.getPrazo().isAfter(projeto.getPrazoFinal())) {
            throw new IllegalArgumentException("O prazo da tarefa não pode ser superior ao prazo final do projeto.");
        }

        TarefaMapper.updateEntityFromDTO(tarefaDTO, tarefa);
        tarefa.setProjeto(projeto); // Re-associate project in case it's being changed

        tarefa = tarefaRepository.save(tarefa);
        return TarefaMapper.toDTO(tarefa);
    }

    @Override
    public void deleteTask(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new EntityNotFoundException("Tarefa com ID " + id + " não encontrada.");
        }
        tarefaRepository.deleteById(id);
    }

    @Override
    public TarefaResponseDTO assignTask(Long taskId, Long userId) {
        Tarefa tarefa = tarefaRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa com ID " + taskId + " não encontrada."));
        Usuario usuario = usuarioRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuário com ID " + userId + " não encontrado."));

        // Business Rule: A task can only be assigned to a user who is a member of the project
        if (!tarefa.getProjeto().getMembros().contains(usuario)) {
            throw new IllegalStateException("A tarefa só pode ser atribuída a um membro da equipe do projeto.");
        }

        tarefa.setUsuarioResponsavel(usuario);
        tarefa = tarefaRepository.save(tarefa);
        return TarefaMapper.toDTO(tarefa);
    }

    @Override
    public TarefaResponseDTO updateTaskStatus(Long taskId, TarefaStatus status) {
        Tarefa tarefa = tarefaRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa com ID " + taskId + " não encontrada."));

        // Here we could implement the status transition logic
        // For now, we'll just update the status
        tarefa.setStatus(status);
        tarefa = tarefaRepository.save(tarefa);
        return TarefaMapper.toDTO(tarefa);
    }
}
