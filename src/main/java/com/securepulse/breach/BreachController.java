package com.securepulse.breach;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/breach")
@RequiredArgsConstructor
public class BreachController {

    private final BreachService breachService;

    @PostMapping("/check/{identityId}")
    public BreachResult checkBreach(
            @PathVariable Long identityId
    ) {

        return breachService.checkBreach(identityId);
    }
}