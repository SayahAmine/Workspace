package org.core.workspace.apps.Notes.repository;

import org.core.workspace.apps.Notes.domaine.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NoteRepository extends JpaRepository<Note, UUID> {
    List<Note> findAllByOrderByPinnedDescUpdatedAtDesc();
}