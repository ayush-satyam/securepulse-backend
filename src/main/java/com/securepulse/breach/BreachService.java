package com.securepulse.breach;

import com.securepulse.breach.dto.HibpBreachResponse;
import com.securepulse.breach.provider.BreachProvider;
import com.securepulse.common.AesUtil;
import com.securepulse.identity.MonitoredIdentity;
import com.securepulse.identity.MonitoredIdentityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BreachService {

//    private final RestTemplate restTemplate;
    private final MonitoredIdentityRepository identityRepository;
    private final BreachResultRepository breachResultRepository;

    private final BreachProvider breachProvider;

    public BreachResult checkBreach(Long identityId) {

        MonitoredIdentity identity = identityRepository.findById(identityId)
                .orElseThrow(() -> new RuntimeException("Identity not found"));

        BreachResult result = breachProvider.check(identity);

        return breachResultRepository.save(result);
    }
//    public BreachResult checkBreach(Long identityId) {
//
//        MonitoredIdentity identity = identityRepository.findById(identityId)
//                .orElseThrow(() -> new RuntimeException("Identity not found"));
//
//        String email = AesUtil.decrypt(identity.getEncryptedValue());
//
//        String url =
//                "https://haveibeenpwned.com/api/v3/breachedaccount/" + email;
//
//        HttpHeaders headers = new HttpHeaders();
//
//        headers.set("hibp-api-key", "YOUR_API_KEY");
//        headers.set("user-agent", "SecurePulse");
//
//        HttpEntity<String> entity = new HttpEntity<>(headers);
//
//        try {
//
//            ResponseEntity<HibpBreachResponse[]> response =
//                    restTemplate.exchange(
//                            url,
//                            HttpMethod.GET,
//                            entity,
//                            HibpBreachResponse[].class
//                    );
//
//            HibpBreachResponse[] breaches = response.getBody();
//
//            if (breaches == null || breaches.length == 0) {
//                throw new RuntimeException("No breaches found");
//            }
//
//            HibpBreachResponse first = breaches[0];
//
//            BreachResult result = BreachResult.builder()
//                    .breachName(first.getName())
//                    .breachDate(LocalDate.parse(first.getBreachDate()))
//                    .leakedFields(String.join(",", first.getDataClasses()))
//                    .riskPoints(calculateRisk(first))
//                    .identity(identity)
//                    .build();
//
//            return breachResultRepository.save(result);
//
//        } catch (Exception e) {
//
//            throw new RuntimeException("HIBP API failed: " + e.getMessage());
//        }
//    }
//
//    private Integer calculateRisk(HibpBreachResponse breach) {
//
//        int risk = 0;
//
//        for (String field : breach.getDataClasses()) {
//
//            switch (field.toUpperCase()) {
//
//                case "PASSWORDS":
//                    risk += 40;
//                    break;
//
//                case "EMAIL ADDRESSES":
//                    risk += 10;
//                    break;
//
//                case "PHONE NUMBERS":
//                    risk += 15;
//                    break;
//
//                case "PHYSICAL ADDRESSES":
//                    risk += 20;
//                    break;
//
//                default:
//                    risk += 5;
//            }
//        }
//
//        return Math.min(risk, 100);
//    }
}