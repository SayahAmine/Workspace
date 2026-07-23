package org.core.workspace.apps.Notes.service;

import org.core.workspace.apps.Notes.dto.request.CreateNoteRequest;
import org.core.workspace.apps.Notes.dto.request.UpdateNoteRequest;
import org.core.workspace.apps.Notes.dto.response.NoteResponse;

import java.util.List;
import java.util.UUID;

public interface INoteService {

    List<NoteResponse> findAll();
    NoteResponse create(CreateNoteRequest request);
    NoteResponse update(UUID id, UpdateNoteRequest request);
    void delete(UUID id);
    NoteResponse togglePin(UUID id);
}
