package org.core.workspace.apps.Notes.dto.request;

import java.io.Serializable;

public record UpdateNoteRequest(
        String content,
        String color,
        Boolean pinned
) implements Serializable {
}