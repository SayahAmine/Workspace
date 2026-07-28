package org.core.workspace.apps.Weight.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record WeightEntryResponse(
        UUID id,
        LocalDate entryDate,
        double weightKg
) {}