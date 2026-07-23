package org.core.workspace.apps.Tasks.service;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Tasks.domaine.Task;
import org.core.workspace.apps.Tasks.dto.mapper.TaskMapper;
import org.core.workspace.apps.Tasks.dto.request.CreateTaskRequest;
import org.core.workspace.apps.Tasks.dto.request.UpdateTaskRequest;
import org.core.workspace.apps.Tasks.dto.response.TaskResponse;
import org.core.workspace.apps.Tasks.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements ITaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public List<TaskResponse> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse findById(UUID id) {
        Task task = getOrThrow(id);
        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse create(CreateTaskRequest request) {
        Task task = taskMapper.toEntity(request);
        Task saved = taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }

    @Override
    public TaskResponse update(UUID id, UpdateTaskRequest request) {
        Task task = getOrThrow(id);
        taskMapper.updateEntity(request, task);
        Task updated = taskRepository.save(task);
        return taskMapper.toResponse(updated);
    }

    @Override
    public void delete(UUID id) {
        Task task = getOrThrow(id);
        taskRepository.delete(task);
    }

    @Override
    public TaskResponse toggleComplete(UUID id) {
        Task task = getOrThrow(id);
        task.setCompleted(!task.isCompleted());
        task.setCompletedAt(task.isCompleted() ? Instant.now() : null);
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse toggleMyDay(UUID id) {
        Task task = getOrThrow(id);
        task.setMyDayDate(task.getMyDayDate() == null ? LocalDate.now() : null);
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse toggleImportant(UUID id) {
        Task task = getOrThrow(id);
        task.setImportant(!task.isImportant());
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public List<TaskResponse> myDay() {
        return taskRepository.findByMyDayDate(LocalDate.now())
                .stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public List<TaskResponse> important() {
        return taskRepository.findByImportantTrueAndCompletedFalse()
                .stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public List<TaskResponse> planned() {
        return taskRepository.findByCompletedFalseAndDueDateIsNotNull()
                .stream().map(taskMapper::toResponse).toList();
    }

    private Task getOrThrow(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
    }
}