package com.securepulse.recommendation;

import com.securepulse.recommendation.dto.SecurityRecommendationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class SecurityRecommendationController {

    private final SecurityRecommendationService recommendationService;

    @GetMapping("/{userId}/{riskScore}")
    public SecurityRecommendationResponse getRecommendations(
            @PathVariable Long userId,
            @PathVariable Integer riskScore
    ) {
        return recommendationService.generate(userId, riskScore);
    }
}