package org.core.workspace.apps.music.controller;


import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.music.dto.request.PlayCommand;
import org.core.workspace.apps.music.dto.request.SeekCommand;
import org.core.workspace.apps.music.service.PlaybackStateService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class PlaybackController {

    private final PlaybackStateService stateService;

    @MessageMapping("/playback/play")
    public void play(PlayCommand cmd) { stateService.play(cmd.trackId(), cmd.positionSeconds()); }

    @MessageMapping("/playback/pause")
    public void pause() { stateService.pause(); }

    @MessageMapping("/playback/seek")
    public void seek(SeekCommand cmd) { stateService.seek(cmd.positionSeconds()); }
}
