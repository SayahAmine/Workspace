package org.core.workspace.apps.Tasks.dto.mapper;

import org.core.workspace.apps.Tasks.domaine.Task;
import org.core.workspace.apps.Tasks.dto.request.CreateTaskRequest;
import org.core.workspace.apps.Tasks.dto.request.UpdateTaskRequest;
import org.core.workspace.apps.Tasks.dto.response.TaskResponse;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toEntity(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setNotes(request.notes());
        task.setDueDate(request.dueDate());
        task.setReminderAt(request.reminderAt());
        task.setPriority(request.priority() != null ? request.priority()
                : org.core.workspace.apps.Tasks.domaine.Priority.MEDIUM);
        return task;
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getCreatedAt(),
                task.getUpdatedAt(),
                task.getTitle(),
                task.getNotes(),
                task.isCompleted(),
                task.getCompletedAt(),
                task.getDueDate(),
                task.getReminderAt(),
                task.isImportant(),
                task.getMyDayDate(),
                task.getPriority()
        );
    }

    public void updateEntity(UpdateTaskRequest request, Task task) {
        if (request.title() != null) task.setTitle(request.title());
        if (request.notes() != null) task.setNotes(request.notes());
        if (request.dueDate() != null) task.setDueDate(request.dueDate());
        if (request.reminderAt() != null) task.setReminderAt(request.reminderAt());
        if (request.important() != null) task.setImportant(request.important());
        if (request.priority() != null) task.setPriority(request.priority());
        if (request.completed() != null) {
            task.setCompleted(request.completed());
            task.setCompletedAt(request.completed() ? java.time.Instant.now() : null);
        }
    }
}