package ru.mephi.highloadmetricsanalyticsservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import ru.mephi.highloadmetricsanalyticsservice.dto.request.RequestMetricDto;
import ru.mephi.highloadmetricsanalyticsservice.dto.response.MetricResponseDto;
import ru.mephi.highloadmetricsanalyticsservice.model.Metric;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MetricMapper {

    Metric toEntity(RequestMetricDto requestMetricDto);

    MetricResponseDto toMetricResponseDto(Metric metric);
}
