package com.securepulse.breach.provider;

import com.securepulse.identity.MonitoredIdentity;
import com.securepulse.breach.BreachResult;

public interface BreachProvider {

    BreachResult check(MonitoredIdentity identity);
}