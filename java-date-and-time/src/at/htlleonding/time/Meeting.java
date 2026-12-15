package at.htlleonding.time;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;

// step 4 adds the methods that turn this into a moment on the time line
public record Meeting(String title, LocalDateTime localStart, ZoneId zone, Duration length) { }
