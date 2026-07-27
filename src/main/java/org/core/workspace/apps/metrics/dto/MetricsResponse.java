package org.core.workspace.apps.metrics.dto;


public record MetricsResponse(
        double cpuLoadPercent,      // -1 if the JVM can't read it
        Double cpuTempCelsius,      // null if no sensor is readable (e.g. not Linux, no permission)
        long memoryUsedBytes,
        long memoryTotalBytes,
        long uptimeSeconds,
        int availableProcessors,
        String osName
) {}
