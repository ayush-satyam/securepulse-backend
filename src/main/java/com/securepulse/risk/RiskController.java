package com.securepulse.risk;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
public class RiskController {

    private final RiskService riskService;

    @GetMapping("/{userId}")
    public Integer getRisk(@PathVariable Long userId) {
        return riskService.calculateUserRisk(userId);
    }
}