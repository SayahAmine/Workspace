package org.core.workspace.apps.Weight.service;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Weight.domaine.WeightEntry;
import org.core.workspace.apps.Weight.dto.mapper.WeightMapper;
import org.core.workspace.apps.Weight.dto.request.UpsertWeightRequest;
import org.core.workspace.apps.Weight.dto.response.WeightEntryResponse;

import org.core.workspace.apps.Weight.repository.WeightEntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WeightServiceImpl implements IWeightService {

    private final WeightEntryRepository repository;
    private final WeightMapper mapper;

    @Override
    public List<WeightEntryResponse> findAll() {
        return repository.findAllByOrderByEntryDateAsc().stream().map(mapper::toResponse).toList();
    }

    @Override
    public WeightEntryResponse upsert(UpsertWeightRequest request) {
        WeightEntry entry = repository.findByEntryDate(request.entryDate()).orElseGet(WeightEntry::new);
        entry.setEntryDate(request.entryDate());
        entry.setWeightKg(request.weightKg());
        return mapper.toResponse(repository.save(entry));
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}