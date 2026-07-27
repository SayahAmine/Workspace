package org.core.workspace.apps.metrics.controller;



import lombok.RequiredArgsConstructor;

import org.core.workspace.apps.metrics.dto.MetricsResponse;
import org.core.workspace.apps.metrics.service.MetricsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/metrics")
@RequiredArgsConstructor
public class MetricsController {

    private final MetricsService metricsService;

    @GetMapping
    public ResponseEntity<MetricsResponse> get() {
        return ResponseEntity.ok(metricsService.collect());
    }
}