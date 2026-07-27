package org.core.workspace.apps.music.domaine;


import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class PlaybackState {
    private UUID currentTrackId;
    private boolean playing;
    private double positionSeconds;
    private long updatedAtEpochMs;
}
