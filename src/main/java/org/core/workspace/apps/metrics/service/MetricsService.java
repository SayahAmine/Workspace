package org.core.workspace.apps.metrics.service;



import com.sun.management.OperatingSystemMXBean;

import org.core.workspace.apps.metrics.dto.MetricsResponse;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class MetricsService {

    public MetricsResponse collect() {
        OperatingSystemMXBean osBean =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        double cpuLoad = osBean.getCpuLoad(); // 0.0–1.0, or -1 if unavailable
        long totalMem = osBean.getTotalMemorySize();
        long freeMem = osBean.getFreeMemorySize();

        return new MetricsResponse(
                cpuLoad >= 0 ? Math.round(cpuLoad * 1000) / 10.0 : -1,
                readCpuTemp(),
                totalMem - freeMem,
                totalMem,
                readSystemUptimeSeconds(),
                osBean.getAvailableProcessors(),
                osBean.getName() + " " + osBean.getVersion()
        );
    }

    /** Best-effort: only works on Linux with a readable thermal zone. Returns null otherwise. */
    private Double readCpuTemp() {
        try {
            Path path = Path.of("/sys/class/thermal/thermal_zone0/temp");
            if (!Files.exists(path)) return null;
            long milliDegrees = Long.parseLong(Files.readString(path).trim());
            return milliDegrees / 1000.0;
        } catch (Exception e) {
            return null;
        }
    }

    /** Real host uptime on Linux via /proc/uptime; falls back to JVM uptime elsewhere (e.g. local dev on macOS/Windows). */
    private long readSystemUptimeSeconds() {
        try {
            String content = Files.readString(Path.of("/proc/uptime"));
            double seconds = Double.parseDouble(content.trim().split(" ")[0]);
            return (long) seconds;
        } catch (Exception e) {
            return ManagementFactory.getRuntimeMXBean().getUptime() / 1000;
        }
    }
}
