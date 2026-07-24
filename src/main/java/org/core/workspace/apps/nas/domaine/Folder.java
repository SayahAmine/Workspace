package org.core.workspace.apps.nas.domaine;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

@Entity
@Table(name = "nas_folders")
@Getter
@Setter
public class Folder extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Folder parent; // null = root folder
}