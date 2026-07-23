package org.core.workspace.apps.Tasks.repository;

import org.core.workspace.apps.Tasks.domaine.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByMyDayDate(LocalDate date);
    List<Task> findByImportantTrueAndCompletedFalse();
    List<Task> findByCompletedFalseAndDueDateIsNotNull();
}