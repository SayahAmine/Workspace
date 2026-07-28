package org.core.workspace.apps.Weight.repository;

import org.core.workspace.apps.Weight.domaine.WeightEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WeightEntryRepository extends JpaRepository<WeightEntry, UUID> {
    List<WeightEntry> findAllByOrderByEntryDateAsc();
    Optional<WeightEntry> findByEntryDate(LocalDate date);
}