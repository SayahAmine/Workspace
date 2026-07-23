package org.core.workspace.apps.Notes.service;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Notes.domaine.Note;
import org.core.workspace.apps.Notes.dto.mapper.NoteMapper;
import org.core.workspace.apps.Notes.dto.request.CreateNoteRequest;
import org.core.workspace.apps.Notes.dto.request.UpdateNoteRequest;
import org.core.workspace.apps.Notes.dto.response.NoteResponse;

import org.core.workspace.apps.Notes.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements INoteService {

    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;

    @Override
    public List<NoteResponse> findAll() {
        return noteRepository.findAllByOrderByPinnedDescUpdatedAtDesc()
                .stream().map(noteMapper::toResponse).toList();
    }

    @Override
    public NoteResponse create(CreateNoteRequest request) {
        Note saved = noteRepository.save(noteMapper.toEntity(request));
        return noteMapper.toResponse(saved);
    }

    @Override
    public NoteResponse update(UUID id, UpdateNoteRequest request) {
        Note note = getOrThrow(id);
        noteMapper.updateEntity(request, note);
        return noteMapper.toResponse(noteRepository.save(note));
    }

    @Override
    public void delete(UUID id) {
        noteRepository.delete(getOrThrow(id));
    }

    @Override
    public NoteResponse togglePin(UUID id) {
        Note note = getOrThrow(id);
        note.setPinned(note.getPinned() == 1 ? 0 : 1);
        return noteMapper.toResponse(noteRepository.save(note));
    }

    private Note getOrThrow(UUID id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Note not found: " + id));
    }
}