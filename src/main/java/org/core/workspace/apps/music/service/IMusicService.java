package org.core.workspace.apps.music.service;



import org.core.workspace.apps.music.dto.request.UpdateTrackRequest;
import org.core.workspace.apps.music.dto.response.TrackResponse;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

public interface IMusicService {
    List<TrackResponse> findAll();
    TrackResponse upload(MultipartFile file, String title, String artist, String album);
    TrackResponse update(UUID id, UpdateTrackRequest request);
    void delete(UUID id);
    Resource loadTrackResource(UUID id);
    String trackContentType(UUID id);
}
