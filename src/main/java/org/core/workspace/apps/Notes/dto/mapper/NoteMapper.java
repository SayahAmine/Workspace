package org.core.workspace.apps.Notes.dto.mapper;

import org.core.workspace.apps.Notes.domaine.Note;
import org.core.workspace.apps.Notes.dto.request.CreateNoteRequest;
import org.core.workspace.apps.Notes.dto.request.UpdateNoteRequest;
import org.core.workspace.apps.Notes.dto.response.NoteResponse;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {

    public Note toEntity(CreateNoteRequest request) {
        Note note = new Note();
        note.setContent(request.content());
        note.setColor(request.color() != null ? request.color() : "#fff176");
        return note;
    }

    public NoteResponse toResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getCreatedAt(),
                note.getUpdatedAt(),
                note.getContent(),
                note.getColor(),
                note.getPinned() == 1
        );
    }

    public void updateEntity(UpdateNoteRequest request, Note note) {
        if (request.content() != null) note.setContent(request.content());
        if (request.color() != null) note.setColor(request.color());
        if (request.pinned() != null) note.setPinned(request.pinned() ? 1 : 0);
    }
}