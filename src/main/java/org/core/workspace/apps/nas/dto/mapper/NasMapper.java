package org.core.workspace.apps.nas.dto.mapper;



import org.core.workspace.apps.nas.domaine.FileItem;
import org.core.workspace.apps.nas.domaine.Folder;
import org.core.workspace.apps.nas.dto.response.FileResponse;
import org.core.workspace.apps.nas.dto.response.FolderResponse;
import org.springframework.stereotype.Component;

@Component
public class NasMapper {

    public FolderResponse toResponse(Folder folder) {
        return new FolderResponse(
                folder.getId(),
                folder.getName(),
                folder.getParent() != null ? folder.getParent().getId() : null,
                folder.getCreatedAt()
        );
    }

    public FileResponse toResponse(FileItem file) {
        return new FileResponse(
                file.getId(),
                file.getName(),
                file.getContentType(),
                file.getSizeBytes(),
                file.getFolder() != null ? file.getFolder().getId() : null,
                file.getCreatedAt()
        );
    }
}