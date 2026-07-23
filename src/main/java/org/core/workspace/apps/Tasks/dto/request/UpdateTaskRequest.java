package org.core.workspace.apps.Tasks.dto.request;

import org.core.workspace.apps.Tasks.domaine.Priority;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record UpdateTaskRequest(
        String title,
        String notes,
        Boolean completed,
        LocalDate dueDate,
        LocalDateTime reminderAt,
        Boolean important,
        Priority priority
) implements Serializable {
}