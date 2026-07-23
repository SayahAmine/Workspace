package org.core.workspace.apps.Notes.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

@Entity
@Table(name = "notes")
@Getter
@Setter
public class Note extends BaseEntity {

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private String color = "#fff176"; // default sticky-note yellow

    private int pinned; // 0/1, simple sort-to-top flag — using int keeps it trivially default-safe
}