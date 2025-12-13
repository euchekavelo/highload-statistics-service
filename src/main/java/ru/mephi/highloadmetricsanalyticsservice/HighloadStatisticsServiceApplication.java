package ru.mephi.highloadmetricsanalyticsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HighloadStatisticsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HighloadStatisticsServiceApplication.class, args);
	}
}
