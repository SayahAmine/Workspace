package org.core.workspace.apps.Tasks.controller;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Tasks.dto.request.CreateTaskRequest;
import org.core.workspace.apps.Tasks.dto.request.UpdateTaskRequest;
import org.core.workspace.apps.Tasks.dto.response.TaskResponse;
import org.core.workspace.apps.Tasks.service.ITaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // fine for local single-user testing, tighten later
public class TaskController {

    private final ITaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll() {
        return ResponseEntity.ok(taskService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@RequestBody CreateTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable UUID id, @RequestBody UpdateTaskRequest request) {
        return ResponseEntity.ok(taskService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> toggleComplete(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.toggleComplete(id));
    }

    @PatchMapping("/{id}/my-day")
    public ResponseEntity<TaskResponse> toggleMyDay(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.toggleMyDay(id));
    }

    @PatchMapping("/{id}/important")
    public ResponseEntity<TaskResponse> toggleImportant(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.toggleImportant(id));
    }

    @GetMapping("/views/my-day")
    public ResponseEntity<List<TaskResponse>> myDay() {
        return ResponseEntity.ok(taskService.myDay());
    }

    @GetMapping("/views/important")
    public ResponseEntity<List<TaskResponse>> important() {
        return ResponseEntity.ok(taskService.important());
    }

    @GetMapping("/views/planned")
    public ResponseEntity<List<TaskResponse>> planned() {
        return ResponseEntity.ok(taskService.planned());
    }
}