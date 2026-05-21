package com.securepulse.dashboard.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class DashboardResponse {

    private Long totalIdentities;

    private Long totalBreaches;

    private Integer riskScore;

    private LocalDate lastBreachDate;

    private Long highRiskIdentities;
}