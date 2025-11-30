package com.nexus.project_nexus.service;

import com.nexus.project_nexus.dto.ProjetoRequestDTO;
import com.nexus.project_nexus.dto.ProjetoResponseDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;
import com.nexus.project_nexus.mapper.ProjetoMapper;
import com.nexus.project_nexus.mapper.UsuarioMapper;
import com.nexus.project_nexus.model.Projeto;
import com.nexus.project_nexus.model.Tarefa;
import com.nexus.project_nexus.model.TarefaStatus;
import com.nexus.project_nexus.model.Usuario;
import com.nexus.project_nexus.repository.ProjetoRepository;
import com.nexus.project_nexus.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjetoServiceImpl implements ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProjetoResponseDTO> getAllProjects() {
        return projetoRepository.findAll().stream()
                .map(ProjetoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProjetoResponseDTO getProjectById(Long id) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + id + " não encontrado."));
        return ProjetoMapper.toDTO(projeto);
    }

    @Override
    public ProjetoResponseDTO createProject(ProjetoRequestDTO projetoDTO) {
        validateProjectDates(projetoDTO.getDataInicio(), projetoDTO.getPrazoFinal());

        Projeto projeto = ProjetoMapper.toEntity(projetoDTO);
        projeto = projetoRepository.save(projeto);
        return ProjetoMapper.toDTO(projeto);
    }

    @Override
    public ProjetoResponseDTO updateProject(Long id, ProjetoRequestDTO projetoDTO) {
        validateProjectDates(projetoDTO.getDataInicio(), projetoDTO.getPrazoFinal());

        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + id + " não encontrado."));

        ProjetoMapper.updateEntityFromDTO(projetoDTO, projeto);
        projeto = projetoRepository.save(projeto);
        return ProjetoMapper.toDTO(projeto);
    }

    @Override
    public void deleteProject(Long id) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + id + " não encontrado."));

        // Business Rule: A project cannot be deleted if it has tasks that are not
        // "DONE"
        for (Tarefa tarefa : projeto.getTarefas()) {
            if (tarefa.getStatus() != TarefaStatus.DONE) {
                throw new IllegalStateException("O projeto não pode ser excluído pois possui tarefas pendentes.");
            }
        }

        projetoRepository.delete(projeto);
    }

    @Override
    public ProjetoResponseDTO allocateMember(Long projectId, Long userId) {
        Projeto projeto = projetoRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + projectId + " não encontrado."));
        Usuario usuario = usuarioRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuário com ID " + userId + " não encontrado."));

        projeto.getMembros().add(usuario);
        projeto = projetoRepository.save(projeto);

        return ProjetoMapper.toDTO(projeto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> getProjectMembers(Long projectId) {
        Projeto projeto = projetoRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Projeto com ID " + projectId + " não encontrado."));

        return projeto.getMembros().stream()
                .map(UsuarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    private void validateProjectDates(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("O prazo final do projeto não pode ser anterior à data de início.");
        }
    }
}
