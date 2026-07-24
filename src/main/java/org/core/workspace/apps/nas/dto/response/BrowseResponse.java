package org.core.workspace.apps.nas.dto.response;

import java.io.Serializable;
import java.util.List;

public record BrowseResponse(
        FolderResponse currentFolder,      // null when browsing root
        List<FolderResponse> breadcrumb,    // root -> ... -> current
        List<FolderResponse> folders,
        List<FileResponse> files
) implements Serializable {
}