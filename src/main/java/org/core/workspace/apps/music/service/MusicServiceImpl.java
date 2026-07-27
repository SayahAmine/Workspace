package org.core.workspace.apps.music.service;



import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.music.domaine.Track;
import org.core.workspace.apps.music.dto.mapper.TrackMapper;
import org.core.workspace.apps.music.dto.request.UpdateTrackRequest;
import org.core.workspace.apps.music.dto.response.TrackResponse;
import org.core.workspace.apps.music.repository.TrackRepository;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MusicServiceImpl implements IMusicService {

    private final TrackRepository trackRepository;
    private final MusicStorageService storageService;
    private final TrackMapper mapper;

    @Override
    public List<TrackResponse> findAll() {
        return trackRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public TrackResponse upload(MultipartFile file, String title, String artist, String album) {
        String storedName = storageService.store(file);
        Track track = new Track();
        track.setTitle(title != null && !title.isBlank() ? title : stripExtension(file.getOriginalFilename()));
        track.setArtist(artist);
        track.setAlbum(album);
        track.setContentType(file.getContentType());
        track.setSizeBytes(file.getSize());
        track.setStoredFileName(storedName);
        return mapper.toResponse(trackRepository.save(track));
    }

    @Override
    public TrackResponse update(UUID id, UpdateTrackRequest request) {
        Track track = getOrThrow(id);
        if (request.title() != null) track.setTitle(request.title());
        if (request.artist() != null) track.setArtist(request.artist());
        if (request.album() != null) track.setAlbum(request.album());
        if (request.durationSeconds() != null) track.setDurationSeconds(request.durationSeconds());
        return mapper.toResponse(trackRepository.save(track));
    }

    @Override
    public void delete(UUID id) {
        Track track = getOrThrow(id);
        storageService.delete(track.getStoredFileName());
        trackRepository.delete(track);
    }

    @Override
    public Resource loadTrackResource(UUID id) {
        return storageService.loadAsResource(getOrThrow(id).getStoredFileName());
    }

    @Override
    public String trackContentType(UUID id) {
        return getOrThrow(id).getContentType();
    }

    private String stripExtension(String filename) {
        if (filename == null) return "Untitled";
        int dot = filename.lastIndexOf('.');
        return dot > 0 ? filename.substring(0, dot) : filename;
    }

    private Track getOrThrow(UUID id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Track not found: " + id));
    }
}