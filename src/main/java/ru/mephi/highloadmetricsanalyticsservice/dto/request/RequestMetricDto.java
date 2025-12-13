package ru.mephi.highloadmetricsanalyticsservice.dto.request;

import lombok.Data;

@Data
public class RequestMetricDto {

    private long timestamp;
    private double cpu;
    private double rps;
}
