package com.securepulse.identity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonitoredIdentityRepository
        extends JpaRepository<MonitoredIdentity, Long> {

    List<MonitoredIdentity> findByUserId(Long userId);
}