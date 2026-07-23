package org.core.workspace.apps.Notes.dto.request;

import java.io.Serializable;

public record CreateNoteRequest(
        String content,
        String color
) implements Serializable {
}