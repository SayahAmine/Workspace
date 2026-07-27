package org.core.workspace.apps.music.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class MusicStorageService {

    @Value("${music.storage.root:./music-storage}")
    private String rootDir;

    public String store(MultipartFile file) {
        try {
            Path root = Paths.get(rootDir);
            Files.createDirectories(root);
            String ext = extensionOf(file.getOriginalFilename());
            String storedName = UUID.randomUUID() + (ext.isEmpty() ? "" : "." + ext);
            Files.copy(file.getInputStream(), root.resolve(storedName), StandardCopyOption.REPLACE_EXISTING);
            return storedName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store track: " + e.getMessage(), e);
        }
    }

    public Resource loadAsResource(String storedName) {
        try {
            Path file = Paths.get(rootDir).resolve(storedName);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() && resource.isReadable()) return resource;
            throw new RuntimeException("Track file not found on disk: " + storedName);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(String storedName) {
        try { Files.deleteIfExists(Paths.get(rootDir).resolve(storedName)); }
        catch (IOException e) { throw new RuntimeException(e); }
    }

    private String extensionOf(String filename) {
        if (filename == null || !filename.contains(".")) return "";
        return filename.substring(filename.lastIndexOf('.') + 1);
    }
}