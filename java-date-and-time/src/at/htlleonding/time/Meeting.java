package at.htlleonding.time;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public record Meeting(String title, LocalDateTime localStart, ZoneId zone, Duration length) {

    public ZonedDateTime start() {
        return localStart.atZone(zone);              // interpret: same digits, now a moment
    }

    public ZonedDateTime end() {
        return start().plus(length);
    }

    public Instant instant() {
        return start().toInstant();                  // the same moment everywhere
    }

    public ZonedDateTime startIn(ZoneId other) {
        return start().withZoneSameInstant(other);   // convert: same moment, other digits
    }
}
