package org.core.workspace.apps.nas.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

@Entity
@Table(name = "nas_files")
@Getter
@Setter
public class FileItem extends BaseEntity {

    @Column(nullable = false)
    private String name;           // original display name shown to user

    private String contentType;
    private long sizeBytes;

    @Column(nullable = false, unique = true)
    private String storedFileName; // physical name on disk, e.g. UUID.ext — never shown to user

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "folder_id")
    private Folder folder;         // null = file lives at root
}