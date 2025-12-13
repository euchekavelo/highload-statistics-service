package ru.mephi.highloadmetricsanalyticsservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mephi.highloadmetricsanalyticsservice.dto.request.RequestMetricDto;
import ru.mephi.highloadmetricsanalyticsservice.mapper.MetricMapper;
import ru.mephi.highloadmetricsanalyticsservice.model.Metric;
import ru.mephi.highloadmetricsanalyticsservice.repository.MetricRepository;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class MetricService {

    private final MetricRepository metricRepository;
    private final MetricMapper metricMapper;

    public void addMetrics(RequestMetricDto requestMetricDto) {
        Metric metric = metricMapper.toEntity(requestMetricDto);
        metricRepository.addMetric(metric);
    }

    public Set<Metric> findLastMetricsEntities() {
        return metricRepository.findLastMetrics();
    }
}
