package com.securepulse.breach;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.securepulse.identity.MonitoredIdentity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "breach_result")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BreachResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String breachName;

    private LocalDate breachDate;

    private String leakedFields;

    private Integer riskPoints;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "identity_id")
    private MonitoredIdentity identity;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}