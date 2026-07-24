package org.core.workspace.apps.nas.dto.response;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public record FolderResponse(
        UUID id,
        String name,
        UUID parentId,
        Instant createdAt
) implements Serializable {
}
