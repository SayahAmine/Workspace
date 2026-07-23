package org.core.workspace.apps.Tasks.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task extends BaseEntity {

    private String title;
    @Column(columnDefinition = "TEXT")
    private String notes;

    private boolean completed;
    private Instant completedAt;

    private LocalDate dueDate;
    private LocalDateTime reminderAt;

    private boolean important;
    private LocalDate myDayDate;      // set = today's date to appear in "My Day"

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

}