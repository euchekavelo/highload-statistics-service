package ru.mephi.highloadmetricsanalyticsservice.dto.response;

import lombok.Data;

@Data
public class MetricResponseDto {

    private long timestamp;
    private double cpu;
    private double rps;
}
