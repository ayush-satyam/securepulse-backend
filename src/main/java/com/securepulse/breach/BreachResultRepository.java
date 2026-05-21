package com.securepulse.breach;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BreachResultRepository
        extends JpaRepository<BreachResult, Long> {

    List<BreachResult> findByIdentityId(Long identityId);
}