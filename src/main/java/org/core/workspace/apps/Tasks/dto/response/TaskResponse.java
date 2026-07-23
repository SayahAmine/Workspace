package org.core.workspace.apps.Tasks.dto.response;

import org.core.workspace.apps.Tasks.domaine.Priority;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        Instant createdAt,
        Instant updatedAt,
        String title,
        String notes,
        boolean completed,
        Instant completedAt,
        LocalDate dueDate,
        LocalDateTime reminderAt,
        boolean important,
        LocalDate myDayDate,
        Priority priority
) implements Serializable {
}