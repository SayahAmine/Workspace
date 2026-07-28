package org.core.workspace.apps.Weight.service;

import org.core.workspace.apps.Weight.dto.request.UpsertWeightRequest;
import org.core.workspace.apps.Weight.dto.response.WeightEntryResponse;

import java.util.List;
import java.util.UUID;

public interface IWeightService {
    List<WeightEntryResponse> findAll();
    WeightEntryResponse upsert(UpsertWeightRequest request);
    void delete(UUID id);
}