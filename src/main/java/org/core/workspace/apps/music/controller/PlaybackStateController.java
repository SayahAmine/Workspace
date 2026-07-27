package org.core.workspace.apps.music.controller;



import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.music.domaine.PlaybackState;
import org.core.workspace.apps.music.service.PlaybackStateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/music")
@RequiredArgsConstructor
public class PlaybackStateController {
    private final PlaybackStateService playbackStateService;

    @GetMapping("/playback-state")
    public ResponseEntity<PlaybackState> state() {
        return ResponseEntity.ok(playbackStateService.getState());
    }
}