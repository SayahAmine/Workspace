package org.core.workspace.apps.nas.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.UUID;

public record CreateFolderRequest(
        @NotBlank String name,
        UUID parentId // null = created at root
) implements Serializable {
}