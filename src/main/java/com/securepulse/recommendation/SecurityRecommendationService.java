package com.securepulse.recommendation;

import com.securepulse.breach.BreachResultRepository;
import com.securepulse.identity.MonitoredIdentityRepository;
import com.securepulse.recommendation.dto.SecurityRecommendationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SecurityRecommendationService {

    private final MonitoredIdentityRepository identityRepository;
    private final BreachResultRepository breachRepository;

    public SecurityRecommendationResponse generate(Long userId, Integer riskScore) {

        var identities = identityRepository.findByUserId(userId);

        var breaches = breachRepository.findAll()
                .stream()
                .filter(b -> identities.stream()
                        .anyMatch(i -> i.getId().equals(b.getIdentity().getId())))
                .toList();

        List<String> recommendations = new ArrayList<>();

        // RULE 1
        if (breaches.stream().anyMatch(b -> b.getLeakedFields().contains("PASSWORD"))) {
            recommendations.add("Change your passwords immediately across all accounts");
        }

        // RULE 2
        if (riskScore >= 60) {
            recommendations.add("Enable Two-Factor Authentication (2FA)");
        }

        // RULE 3
        if (breaches.size() > 2) {
            recommendations.add("Your data has appeared in multiple breaches — consider email change");
        }

        // RULE 4
        if (breaches.stream().anyMatch(b -> b.getLeakedFields().contains("PHONE"))) {
            recommendations.add("Be aware of SIM swap attacks and phishing calls");
        }

        // RULE 5 fallback
        if (recommendations.isEmpty()) {
            recommendations.add("No major risks detected — keep monitoring your accounts");
        }

        return SecurityRecommendationResponse.builder()
                .userId(userId)
                .riskScore(riskScore)
                .recommendations(recommendations)
                .build();
    }
}