package org.core.workspace.apps.music.service;



import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.music.domaine.PlaybackState;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlaybackStateService {

    private final SimpMessagingTemplate messagingTemplate;
    private final PlaybackState state = new PlaybackState();

    public synchronized PlaybackState getState() { return state; }

    public synchronized void play(UUID trackId, double positionSeconds) {
        state.setCurrentTrackId(trackId);
        state.setPositionSeconds(positionSeconds);
        state.setPlaying(true);
        state.setUpdatedAtEpochMs(System.currentTimeMillis());
        broadcast();
    }

    public synchronized void pause() {
        state.setPlaying(false);
        state.setUpdatedAtEpochMs(System.currentTimeMillis());
        broadcast();
    }

    public synchronized void seek(double positionSeconds) {
        state.setPositionSeconds(positionSeconds);
        state.setUpdatedAtEpochMs(System.currentTimeMillis());
        broadcast();
    }

    private void broadcast() {
        messagingTemplate.convertAndSend("/topic/playback", state);
    }
}