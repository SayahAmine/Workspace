package org.core.workspace.apps.music.dto.mapper;

import org.core.workspace.apps.music.domaine.Track;
import org.core.workspace.apps.music.dto.response.TrackResponse;
import org.springframework.stereotype.Component;

@Component
public class TrackMapper {
    public TrackResponse toResponse(Track t) {
        return new TrackResponse(
                t.getId(), t.getTitle(), t.getArtist(), t.getAlbum(),
                t.getDurationSeconds(), t.getContentType(), t.getSizeBytes()
        );
    }
}