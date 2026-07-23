package org.core.workspace.apps.Tasks.dto.request;

import jakarta.validation.constraints.NotBlank;
import org.core.workspace.apps.Tasks.domaine.Priority;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateTaskRequest(
        @NotBlank String title,
        String notes,
        LocalDate dueDate,
        LocalDateTime reminderAt,
        Priority priority
) implements Serializable {
}