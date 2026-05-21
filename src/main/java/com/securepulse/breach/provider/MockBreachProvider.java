package com.securepulse.breach.provider;

import com.securepulse.breach.BreachResult;
import com.securepulse.identity.MonitoredIdentity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class MockBreachProvider implements BreachProvider {

    @Override
    public BreachResult check(MonitoredIdentity identity) {

        return BreachResult.builder()
                .breachName("Adobe (Mock)")
                .breachDate(LocalDate.of(2023, 10, 1))
                .leakedFields("EMAIL,PASSWORD")
                .riskPoints(70)
                .identity(identity)
                .build();
    }
}