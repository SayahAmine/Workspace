package org.core.workspace.apps.music.dto.request;

import java.util.UUID;
public record PlayCommand(UUID trackId, double positionSeconds) {}
