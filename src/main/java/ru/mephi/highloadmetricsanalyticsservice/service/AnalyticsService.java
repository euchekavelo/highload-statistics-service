package ru.mephi.highloadmetricsanalyticsservice.service;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.mephi.highloadmetricsanalyticsservice.model.Metric;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class AnalyticsService {

    private final MetricService metricService;
    private final static int WINDOW_SIZE = 50;
    private final static double Z_SCORE_THRESHOLD = 2.0;
    private final AtomicInteger anomalyCpuState = new AtomicInteger(0);
    private final AtomicInteger anomalyRpsState = new AtomicInteger(0);

    @Autowired
    public AnalyticsService(MeterRegistry meterRegistry, MetricService metricService) {
        this.metricService = metricService;

        Gauge.builder("cpu_anomaly_status", anomalyCpuState, AtomicInteger::get)
                .register(meterRegistry);
        Gauge.builder("rps_anomaly_status", anomalyRpsState, AtomicInteger::get)
                .register(meterRegistry);
    }

    @Scheduled(fixedRate = 5000)
    public void performAnalysis() {
        List<Metric> metrics = metricService.findLastMetricsEntities()
                .stream()
                .toList();

        if (metrics.size() < WINDOW_SIZE) {
            System.out.println("Not enough data for analysis yet.");
            return;
        }

        DescriptiveStatistics statsCpu = new DescriptiveStatistics(WINDOW_SIZE);
        DescriptiveStatistics statsRps = new DescriptiveStatistics(WINDOW_SIZE);
        for (Metric metric : metrics) {
            statsCpu.addValue(metric.getCpu());
            statsRps.addValue(metric.getRps());
        }

        System.out.println();
        performAnalysisCpu(statsCpu, metrics.getFirst().getCpu());
        performAnalysisRps(statsRps, metrics.getFirst().getRps());
        System.out.println();
    }

    private void performAnalysisCpu(DescriptiveStatistics statsCpu, double latestCpu) {
        double mean = statsCpu.getMean();
        double standardDeviation = statsCpu.getStandardDeviation();

        System.out.println("--------------------- CPU start ----------------------");
        System.out.printf("Rolling Average CPU (Prediction): %.2f\n", mean);

        if (standardDeviation > 0) {
            double zScore = (latestCpu - mean) / standardDeviation;
            System.out.printf("Latest CPU: %.2f, Z-Score: %.2f\n", latestCpu, zScore);

            if (Math.abs(zScore) > Z_SCORE_THRESHOLD) {
                System.out.println("!!! Anomaly CPU detected !!!");
                anomalyCpuState.set(1);
            } else {
                anomalyCpuState.set(0);
            }
        }

        System.out.println("--------------------- CPU end ----------------------");
    }

    private void performAnalysisRps(DescriptiveStatistics statsRps, double latestRps) {
        double mean = statsRps.getMean();
        double standardDeviation = statsRps.getStandardDeviation();

        System.out.println("--------------------- RPS start ----------------------");
        System.out.printf("Rolling Average RPS (Prediction): %.2f\n", mean);

        if (standardDeviation > 0) {
            double zScore = (latestRps - mean) / standardDeviation;
            System.out.printf("Latest RPS: %.2f, Z-Score: %.2f\n", latestRps, zScore);

            if (Math.abs(zScore) > Z_SCORE_THRESHOLD) {
                System.out.println("!!! Anomaly RPS detected !!!");
                anomalyRpsState.set(1);
            } else {
                anomalyRpsState.set(0);
            }
        }

        System.out.println("--------------------- RPS end ----------------------");
    }
}
