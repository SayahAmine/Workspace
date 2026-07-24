package org.core.workspace.apps.nas.repository;

import org.core.workspace.apps.nas.domaine.FileItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FileItemRepository extends JpaRepository<FileItem, UUID> {
    List<FileItem> findByFolderId(UUID folderId);
    List<FileItem> findByFolderIsNull();
}