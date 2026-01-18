package edu.mayo.lt.rtubackend.common.util;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

/**
 *
 * LocalDateTime utcTime = timeService.nowUtc();
 * LocalDateTime chicagoTime = timeService.nowChicago();
 * LocalDateTime laTime = timeService.nowLosAngeles();
 * LocalDateTime tokyoTime = timeService.nowInZone("Asia/Tokyo");
 *
 * output:
 *
 * UTC:        2025-03-20T16:00
 * Chicago:    2025-03-20T11:00
 * LosAngeles: 2025-03-20T09:00
 * Tokyo:      2025-03-21T01:00
 *
 * */

@Service
public class ClockService {

    private final Clock utcClock;

    public ClockService() {
        // Canonical backend clock (UTC)
        this.utcClock = Clock.system(ZoneOffset.UTC);
    }

    /**
     * Canonical backend time (UTC)
     */
    public LocalDateTime nowUtc() {
        return LocalDateTime.now(utcClock);
    }

    /**
     * Business time (example: US Central)
     */
    public LocalDateTime nowChicago() {
        return LocalDateTime.now(clockForZone("America/Chicago"));
    }

    /**
     * User-facing example (Pacific Time)
     */
    public LocalDateTime nowLosAngeles() {
        return LocalDateTime.now(clockForZone("America/Los_Angeles"));
    }

    /**
     * Generic method for any zone
     */
    public LocalDateTime nowInZone(String zoneId) {
        return LocalDateTime.now(clockForZone(zoneId));
    }

    /**
     * Helper: create a clock for a given zone
     */
    private Clock clockForZone(String zoneId) {
        return Clock.system(ZoneId.of(zoneId));
    }
}
