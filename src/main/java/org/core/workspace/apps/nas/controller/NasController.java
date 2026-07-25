package org.core.workspace.apps.nas.controller;


import lombok.RequiredArgsConstructor;

import org.core.workspace.apps.nas.dto.request.CreateFolderRequest;
import org.core.workspace.apps.nas.dto.response.BrowseResponse;
import org.core.workspace.apps.nas.dto.response.FileResponse;
import org.core.workspace.apps.nas.dto.response.StorageInfoResponse;
import org.core.workspace.apps.nas.service.INasService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/api/nas")
@RequiredArgsConstructor
public class NasController {

    private final INasService nasService;

    @GetMapping("/browse")
    public ResponseEntity<BrowseResponse> browse(@RequestParam(required = false) UUID folderId) {
        return ResponseEntity.ok(nasService.browse(folderId));
    }

    @PostMapping("/folders")
    public ResponseEntity<Void> createFolder(@RequestBody CreateFolderRequest request) {
        nasService.createFolder(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/folders/{id}")
    public ResponseEntity<Void> deleteFolder(@PathVariable UUID id) {
        nasService.deleteFolder(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(value = "/files/upload", consumes = "multipart/form-data")
    public ResponseEntity<FileResponse> upload(
            @RequestParam(required = false) UUID folderId,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED).body(nasService.upload(folderId, file));
    }

    @GetMapping("/files/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable UUID id) {
        Resource resource = nasService.download(id);
        String fileName = nasService.downloadFileName(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(resource);
    }

    @DeleteMapping("/files/{id}")
    public ResponseEntity<Void> deleteFile(@PathVariable UUID id) {
        nasService.deleteFile(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/storage-info")
    public ResponseEntity<StorageInfoResponse> storageInfo() {
        return ResponseEntity.ok(nasService.storageInfo());
    }
}
