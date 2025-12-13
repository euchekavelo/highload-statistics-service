package ru.mephi.highloadmetricsanalyticsservice.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Metric {

    private long timestamp;
    private double cpu;
    private double rps;
}
