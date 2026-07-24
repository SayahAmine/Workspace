package org.core.workspace.apps.nas.repository;

import org.core.workspace.apps.nas.domaine.Folder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FolderRepository extends JpaRepository<Folder, UUID> {
    List<Folder> findByParentId(UUID parentId);
    List<Folder> findByParentIsNull();
}