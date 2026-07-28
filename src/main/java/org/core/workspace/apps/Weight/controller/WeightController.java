package org.core.workspace.apps.Weight.controller;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.Weight.dto.request.UpsertWeightRequest;
import org.core.workspace.apps.Weight.dto.response.WeightEntryResponse;
import org.core.workspace.apps.Weight.service.IWeightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/weight")
@RequiredArgsConstructor
public class WeightController {

    private final IWeightService weightService;

    @GetMapping
    public ResponseEntity<List<WeightEntryResponse>> findAll() {
        return ResponseEntity.ok(weightService.findAll());
    }

    @PostMapping
    public ResponseEntity<WeightEntryResponse> upsert(@RequestBody UpsertWeightRequest request) {
        return ResponseEntity.ok(weightService.upsert(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        weightService.delete(id);
        return ResponseEntity.noContent().build();
    }
}