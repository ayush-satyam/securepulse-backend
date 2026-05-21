package com.securepulse.risk;

import com.securepulse.breach.BreachResultRepository;
import com.securepulse.identity.MonitoredIdentityRepository;
import com.securepulse.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RiskService {

    private final UserRepository userRepository;
    private final MonitoredIdentityRepository identityRepository;
    private final BreachResultRepository breachRepository;

    public Integer calculateUserRisk(Long userId) {

        List<Long> identityIds =
                identityRepository.findByUserId(userId)
                        .stream()
                        .map(i -> i.getId())
                        .toList();

        int totalRisk = breachRepository.findAll()
                .stream()
                .filter(b -> identityIds.contains(b.getIdentity().getId()))
                .mapToInt(b -> b.getRiskPoints() == null ? 0 : b.getRiskPoints())
                .sum();

        // normalize score (0–100)
        if (totalRisk > 100) return 100;

        return totalRisk;
    }
}