package org.core.workspace.apps.Notes.dto.response;

import org.core.workspace.apps.Notes.domaine.Note;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for {@link Note}
 */
public record NoteResponse(UUID id, Instant createdAt, Instant updatedAt, String content, String color,
                           boolean pinned) implements Serializable {
}