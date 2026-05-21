package com.securepulse.dashboard;

import com.securepulse.breach.BreachResultRepository;
import com.securepulse.dashboard.dto.DashboardResponse;
import com.securepulse.identity.MonitoredIdentityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final MonitoredIdentityRepository identityRepository;
    private final BreachResultRepository breachRepository;

    public DashboardResponse getDashboard(Long userId) {

        var identities = identityRepository.findByUserId(userId);

        var breaches = breachRepository.findAll()
                .stream()
                .filter(b -> identities.stream()
                        .anyMatch(i -> i.getId().equals(b.getIdentity().getId())))
                .toList();

        LocalDate lastBreachDate = breaches.stream()
                .map(b -> b.getBreachDate())
                .max(Comparator.naturalOrder())
                .orElse(null);

        long highRisk = breaches.stream()
                .filter(b -> b.getRiskPoints() != null && b.getRiskPoints() >= 60)
                .count();

        int riskScore = breaches.stream()
                .mapToInt(b -> b.getRiskPoints() == null ? 0 : b.getRiskPoints())
                .sum();

        if (riskScore > 100) riskScore = 100;

        return DashboardResponse.builder()
                .totalIdentities((long) identities.size())
                .totalBreaches((long) breaches.size())
                .riskScore(riskScore)
                .lastBreachDate(lastBreachDate)
                .highRiskIdentities(highRisk)
                .build();
    }
}