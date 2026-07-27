package org.core.workspace.apps.music.dto.response;

import java.util.UUID;

public record TrackResponse(
        UUID id,
        String title,
        String artist,
        String album,
        int durationSeconds,
        String contentType,
        long sizeBytes
) {}