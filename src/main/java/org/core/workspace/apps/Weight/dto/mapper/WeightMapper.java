package org.core.workspace.apps.Weight.dto.mapper;

import org.core.workspace.apps.Weight.domaine.WeightEntry;
import org.core.workspace.apps.Weight.dto.response.WeightEntryResponse;
import org.springframework.stereotype.Component;

@Component
public class WeightMapper {

    public WeightEntryResponse toResponse(WeightEntry e) {
        return new WeightEntryResponse(
                e.getId(),
                e.getEntryDate(),
                e.getWeightKg()
        );
    }
}