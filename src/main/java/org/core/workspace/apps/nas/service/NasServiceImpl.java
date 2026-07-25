package org.core.workspace.apps.nas.service;


import lombok.RequiredArgsConstructor;

import org.core.workspace.apps.nas.domaine.FileItem;
import org.core.workspace.apps.nas.domaine.Folder;
import org.core.workspace.apps.nas.dto.mapper.NasMapper;
import org.core.workspace.apps.nas.dto.request.CreateFolderRequest;
import org.core.workspace.apps.nas.dto.response.BrowseResponse;
import org.core.workspace.apps.nas.dto.response.FileResponse;
import org.core.workspace.apps.nas.dto.response.FolderResponse;
import org.core.workspace.apps.nas.dto.response.StorageInfoResponse;
import org.core.workspace.apps.nas.repository.FileItemRepository;
import org.core.workspace.apps.nas.repository.FolderRepository;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NasServiceImpl implements INasService {

    private final FolderRepository folderRepository;
    private final FileItemRepository fileItemRepository;
    private final FileStorageService fileStorageService;
    private final NasMapper mapper;

    @Override
    public BrowseResponse browse(UUID folderId) {
        Folder current = folderId != null ? getFolderOrThrow(folderId) : null;

        List<Folder> subfolders = folderId != null
                ? folderRepository.findByParentId(folderId)
                : folderRepository.findByParentIsNull();

        List<FileItem> files = folderId != null
                ? fileItemRepository.findByFolderId(folderId)
                : fileItemRepository.findByFolderIsNull();

        return new BrowseResponse(
                current != null ? mapper.toResponse(current) : null,
                buildBreadcrumb(current),
                subfolders.stream().map(mapper::toResponse).toList(),
                files.stream().map(mapper::toResponse).toList()
        );
    }

    @Override
    public FileResponse upload(UUID folderId, MultipartFile file) {
        String storedName = fileStorageService.store(file);

        FileItem item = new FileItem();
        item.setName(file.getOriginalFilename());
        item.setContentType(file.getContentType());
        item.setSizeBytes(file.getSize());
        item.setStoredFileName(storedName);
        if (folderId != null) item.setFolder(getFolderOrThrow(folderId));

        return mapper.toResponse(fileItemRepository.save(item));
    }

    @Override
    public Resource download(UUID fileId) {
        FileItem item = getFileOrThrow(fileId);
        return fileStorageService.loadAsResource(item.getStoredFileName());
    }

    @Override
    public String downloadFileName(UUID fileId) {
        return getFileOrThrow(fileId).getName();
    }

    @Override
    public void createFolder(CreateFolderRequest request) {
        Folder folder = new Folder();
        folder.setName(request.name());
        if (request.parentId() != null) {
            folder.setParent(getFolderOrThrow(request.parentId()));
        }
        folderRepository.save(folder);
    }

    @Override
    public void deleteFolder(UUID folderId) {
        // Simple v1 rule: refuse to delete non-empty folders.
        // Add recursive delete later if you actually need it.
        Folder folder = getFolderOrThrow(folderId);
        boolean hasSubfolders = !folderRepository.findByParentId(folderId).isEmpty();
        boolean hasFiles = !fileItemRepository.findByFolderId(folderId).isEmpty();
        if (hasSubfolders || hasFiles) {
            throw new IllegalStateException("Folder is not empty");
        }
        folderRepository.delete(folder);
    }

    @Override
    public void deleteFile(UUID fileId) {
        FileItem item = getFileOrThrow(fileId);
        fileStorageService.delete(item.getStoredFileName());
        fileItemRepository.delete(item);
    }

    private List<FolderResponse> buildBreadcrumb(Folder folder) {
        List<FolderResponse> trail = new ArrayList<>();
        Folder cursor = folder;
        while (cursor != null) {
            trail.add(0, mapper.toResponse(cursor));
            cursor = cursor.getParent();
        }
        return trail;
    }

    private Folder getFolderOrThrow(UUID id) {
        return folderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Folder not found: " + id));
    }

    private FileItem getFileOrThrow(UUID id) {
        return fileItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("File not found: " + id));
    }

    @Override
    public StorageInfoResponse storageInfo() {
        return fileStorageService.storageInfo();
    }
}
