package org.core.workspace.apps.nas.service;

import org.core.workspace.apps.nas.dto.response.StorageInfoResponse;
import org.springframework.core.io.Resource;
import org.core.workspace.apps.nas.dto.request.CreateFolderRequest;
import org.core.workspace.apps.nas.dto.response.BrowseResponse;
import org.core.workspace.apps.nas.dto.response.FileResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface INasService {

    StorageInfoResponse storageInfo();

    BrowseResponse browse(UUID folderId); // null = root

    FileResponse upload(UUID folderId, MultipartFile file);

    Resource download(UUID fileId);

    String downloadFileName(UUID fileId);

    void createFolder(CreateFolderRequest request);

    void deleteFolder(UUID folderId);

    void deleteFile(UUID fileId);
}
