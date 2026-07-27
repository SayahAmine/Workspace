package org.core.workspace.apps.metrics.service;

import lombok.RequiredArgsConstructor;
import org.core.workspace.apps.metrics.dto.MetricsResponse;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MetricsBroadcaster {

    private final MetricsService metricsService;
    private final SimpMessagingTemplate messagingTemplate;

    @Scheduled(fixedRate = 2000)
    public void broadcast() {
        messagingTemplate.convertAndSend("/topic/metrics", metricsService.collect());
    }
}
