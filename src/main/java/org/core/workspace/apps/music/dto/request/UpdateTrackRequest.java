package org.core.workspace.apps.music.dto.request;

public record UpdateTrackRequest(
        String title,
        String artist,
        String album,
        Integer durationSeconds // browser reports this after the audio element loads metadata
) {}
