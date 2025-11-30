package com.nexus.project_nexus.controller;

import com.nexus.project_nexus.dto.TarefaRequestDTO;
import com.nexus.project_nexus.dto.TarefaResponseDTO;
import com.nexus.project_nexus.model.TarefaStatus;
import com.nexus.project_nexus.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> createTask(@Valid @RequestBody TarefaRequestDTO tarefaDTO) {
        TarefaResponseDTO createdTask = tarefaService.createTask(tarefaDTO);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> getTaskById(@PathVariable Long id) {
        TarefaResponseDTO task = tarefaService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TarefaResponseDTO>> getTasksByProjectId(@PathVariable Long projectId) {
        List<TarefaResponseDTO> tasks = tarefaService.getTasksByProjectId(projectId);
        return ResponseEntity.ok(tasks);
    }

    // In a real app, the user ID would come from the security context
    @GetMapping("/my-tasks")
    public ResponseEntity<List<TarefaResponseDTO>> getMyTasks(@RequestParam Long userId) {
        List<TarefaResponseDTO> tasks = tarefaService.getTasksForUser(userId);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> updateTask(@PathVariable Long id, @Valid @RequestBody TarefaRequestDTO tarefaDTO) {
        TarefaResponseDTO updatedTask = tarefaService.updateTask(id, tarefaDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        tarefaService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{taskId}/assign")
    public ResponseEntity<TarefaResponseDTO> assignTask(@PathVariable Long taskId, @RequestBody Map<String, Long> payload) {
        Long userId = payload.get("userId");
        TarefaResponseDTO assignedTask = tarefaService.assignTask(taskId, userId);
        return ResponseEntity.ok(assignedTask);
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TarefaResponseDTO> updateTaskStatus(@PathVariable Long taskId, @RequestBody Map<String, String> payload) {
        TarefaStatus status = TarefaStatus.valueOf(payload.get("status").toUpperCase());
        TarefaResponseDTO updatedTask = tarefaService.updateTaskStatus(taskId, status);
        return ResponseEntity.ok(updatedTask);
    }
}
