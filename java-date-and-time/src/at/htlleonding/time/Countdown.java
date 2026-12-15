package at.htlleonding.time;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZonedDateTime;

public class Countdown {

    private final Clock mClock;                       // injected: the test decides what "now" is

    public Countdown(Clock clock) {
        mClock = clock;
    }

    public Duration until(Meeting meeting) {
        return Duration.between(ZonedDateTime.now(mClock), meeting.start());
    }

    public boolean isDue(LocalDate dueDate) {
        return !LocalDate.now(mClock).isBefore(dueDate);
    }

    public String describe(Meeting meeting) {
        Duration left = until(meeting);
        if (left.isNegative()) {
            return meeting.title() + " has started";
        }
        return meeting.title() + " starts in " + left.toDays() + " d " + left.toHoursPart() + " h " + left.toMinutesPart() + " min";
    }
}
