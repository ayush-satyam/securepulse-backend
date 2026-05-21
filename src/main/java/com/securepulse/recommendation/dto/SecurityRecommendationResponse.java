package com.securepulse.recommendation.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SecurityRecommendationResponse {

    private Long userId;

    private Integer riskScore;

    private List<String> recommendations;
}