package org.core.workspace.apps.Weight.domaine;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.core.workspace.common.entity.BaseEntity;

import java.time.LocalDate;

@Entity
@Table(name = "weight_entries")
@Getter @Setter
public class WeightEntry extends BaseEntity {

    @Column(nullable = false, unique = true)
    private LocalDate entryDate;

    @Column(nullable = false)
    private double weightKg;
}
