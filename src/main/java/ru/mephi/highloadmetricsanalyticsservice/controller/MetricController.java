package ru.mephi.highloadmetricsanalyticsservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mephi.highloadmetricsanalyticsservice.dto.request.RequestMetricDto;
import ru.mephi.highloadmetricsanalyticsservice.service.MetricService;

@RestController
@RequestMapping("/metrics")
@RequiredArgsConstructor
public class MetricController {

    private final MetricService metricService;

    @PostMapping
    public ResponseEntity<Void> addMetrics(@RequestBody RequestMetricDto requestMetricDto) {
        metricService.addMetrics(requestMetricDto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
