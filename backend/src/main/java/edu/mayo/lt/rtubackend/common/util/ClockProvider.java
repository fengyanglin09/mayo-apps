package edu.mayo.lt.rtubackend.common.util;

import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

@Component
public class ClockProvider {

    private final Clock clock;

    // Default constructor: system UTC clock
    public ClockProvider() {
        this(Clock.systemUTC());
    }

    // Allow injection for tests or special cases
    public ClockProvider(Clock clock) {
        this.clock = clock;
    }

    public Instant now() {
        return Instant.now(clock);
    }

    public Clock clock() {
        return clock;
    }

    public ZoneId zone() {
        return clock.getZone();
    }
}
