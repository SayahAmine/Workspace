package org.core.workspace.apps.Notes.controller;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Notes.dto.request.CreateNoteRequest;
import org.core.workspace.apps.Notes.dto.request.UpdateNoteRequest;
import org.core.workspace.apps.Notes.dto.response.NoteResponse;
import org.core.workspace.apps.Notes.service.INoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final INoteService noteService;

    @GetMapping
    public ResponseEntity<List<NoteResponse>> findAll() {
        return ResponseEntity.ok(noteService.findAll());
    }

    @PostMapping
    public ResponseEntity<NoteResponse> create(@RequestBody CreateNoteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> update(@PathVariable UUID id, @RequestBody UpdateNoteRequest request) {
        return ResponseEntity.ok(noteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/pin")
    public ResponseEntity<NoteResponse> togglePin(@PathVariable UUID id) {
        return ResponseEntity.ok(noteService.togglePin(id));
    }
}