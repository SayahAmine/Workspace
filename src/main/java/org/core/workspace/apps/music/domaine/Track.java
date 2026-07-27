package org.core.workspace.apps.music.domaine;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

@Entity
@Table(name = "tracks")
@Getter @Setter
public class Track extends BaseEntity {

    @Column(nullable = false)
    private String title;

    private String artist;
    private String album;

    private int durationSeconds; // 0 until the browser reports it after first load — see upload flow below

    private String contentType;
    private long sizeBytes;

    @Column(nullable = false, unique = true)
    private String storedFileName;
}