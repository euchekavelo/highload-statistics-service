package ru.mephi.highloadmetricsanalyticsservice.repository;

import ru.mephi.highloadmetricsanalyticsservice.model.Metric;

import java.util.Set;

public interface MetricRepository {

    void addMetric(Metric metric);

    Set<Metric> findLastMetrics();
}
