

package org.core.workspace.apps.nas.dto.response;

import java.io.Serializable;

public record StorageInfoResponse(
        long totalBytes,
        long usedBytes,
        long freeBytes
) implements Serializable {
}