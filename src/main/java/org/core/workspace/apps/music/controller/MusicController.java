package org.core.workspace.apps.music.controller;



import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.music.dto.request.UpdateTrackRequest;
import org.core.workspace.apps.music.dto.response.TrackResponse;
import org.core.workspace.apps.music.service.IMusicService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/music/tracks")
@RequiredArgsConstructor
public class MusicController {

    private static final long CHUNK_SIZE = 1_000_000; // ~1MB per range chunk

    private final IMusicService musicService;

    @GetMapping
    public ResponseEntity<List<TrackResponse>> findAll() {
        return ResponseEntity.ok(musicService.findAll());
    }

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<TrackResponse> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String artist,
            @RequestParam(required = false) String album) {
        return ResponseEntity.status(HttpStatus.CREATED).body(musicService.upload(file, title, artist, album));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TrackResponse> update(@PathVariable UUID id, @RequestBody UpdateTrackRequest request) {
        return ResponseEntity.ok(musicService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        musicService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/stream")
    public ResponseEntity<ResourceRegion> stream(@PathVariable UUID id, @RequestHeader HttpHeaders headers) {
        Resource resource = musicService.loadTrackResource(id);
        long contentLength;
        try { contentLength = resource.contentLength(); }
        catch (Exception e) { throw new RuntimeException(e); }

        List<HttpRange> ranges = headers.getRange();
        ResourceRegion region;
        if (!ranges.isEmpty()) {
            HttpRange range = ranges.get(0);
            long start = range.getRangeStart(contentLength);
            long end = range.getRangeEnd(contentLength);
            long rangeLength = Math.min(CHUNK_SIZE, end - start + 1);
            region = new ResourceRegion(resource, start, rangeLength);
        } else {
            long rangeLength = Math.min(CHUNK_SIZE, contentLength);
            region = new ResourceRegion(resource, 0, rangeLength);
        }

        String contentType = musicService.trackContentType(id);
        return ResponseEntity.status(ranges.isEmpty() ? HttpStatus.OK : HttpStatus.PARTIAL_CONTENT)
                .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                .contentType(contentType != null ? MediaType.parseMediaType(contentType) : MediaType.APPLICATION_OCTET_STREAM)
                .body(region);
    }
}