package org.core.workspace.apps.nas.dto.response;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public record FileResponse(
        UUID id,
        String name,
        String contentType,
        long sizeBytes,
        UUID folderId,
        Instant createdAt
) implements Serializable {
}
