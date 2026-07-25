package org.core.workspace.apps.nas.service;


import org.core.workspace.apps.nas.dto.response.StorageInfoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${nas.storage.root:./nas-storage}")
    private String rootDir;

    public String store(MultipartFile file) {
        try {
            Path root = Paths.get(rootDir);
            Files.createDirectories(root);

            String ext = extensionOf(file.getOriginalFilename());
            String storedName = UUID.randomUUID() + (ext.isEmpty() ? "" : "." + ext);

            Path target = root.resolve(storedName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            return storedName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + e.getMessage(), e);
        }
    }

    public Resource loadAsResource(String storedName) {
        try {
            Path file = Paths.get(rootDir).resolve(storedName);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() && resource.isReadable()) return resource;
            throw new RuntimeException("File not found on disk: " + storedName);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(String storedName) {
        try {
            Files.deleteIfExists(Paths.get(rootDir).resolve(storedName));
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file: " + e.getMessage(), e);
        }
    }

    private String extensionOf(String filename) {
        if (filename == null || !filename.contains(".")) return "";
        return filename.substring(filename.lastIndexOf('.') + 1);
    }



    public StorageInfoResponse storageInfo() {
        File dir = new File(rootDir);
        dir.mkdirs();
        long total = dir.getTotalSpace();
        long free = dir.getFreeSpace();
        return new StorageInfoResponse(total, total - free, free);
    }
}