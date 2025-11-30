package com.nexus.project_nexus.controller;

import com.nexus.project_nexus.dto.ProjetoRequestDTO;
import com.nexus.project_nexus.dto.ProjetoResponseDTO;
import com.nexus.project_nexus.dto.UsuarioResponseDTO;
import com.nexus.project_nexus.service.ProjetoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjetoController {

    private final ProjetoService projetoService;

    @GetMapping
    public ResponseEntity<List<ProjetoResponseDTO>> getAllProjects() {
        List<ProjetoResponseDTO> projects = projetoService.getAllProjects();
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetoResponseDTO> getProjectById(@PathVariable Long id) {
        ProjetoResponseDTO project = projetoService.getProjectById(id);
        return ResponseEntity.ok(project);
    }

    @PostMapping
    public ResponseEntity<ProjetoResponseDTO> createProject(@Valid @RequestBody ProjetoRequestDTO projetoDTO) {
        ProjetoResponseDTO createdProject = projetoService.createProject(projetoDTO);
        return new ResponseEntity<>(createdProject, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetoResponseDTO> updateProject(@PathVariable Long id, @Valid @RequestBody ProjetoRequestDTO projetoDTO) {
        ProjetoResponseDTO updatedProject = projetoService.updateProject(id, projetoDTO);
        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projetoService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{projectId}/allocation")
    public ResponseEntity<ProjetoResponseDTO> allocateMember(@PathVariable Long projectId, @RequestBody Map<String, Long> payload) {
        Long userId = payload.get("userId");
        ProjetoResponseDTO updatedProject = projetoService.allocateMember(projectId, userId);
        return ResponseEntity.ok(updatedProject);
    }

    @GetMapping("/{projectId}/members")
    public ResponseEntity<List<UsuarioResponseDTO>> getProjectMembers(@PathVariable Long projectId) {
        List<UsuarioResponseDTO> members = projetoService.getProjectMembers(projectId);
        return ResponseEntity.ok(members);
    }
}
