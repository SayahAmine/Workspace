package org.core.workspace.apps.Weight.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record UpsertWeightRequest(
        @NotNull LocalDate entryDate,
        @Positive double weightKg
) {}