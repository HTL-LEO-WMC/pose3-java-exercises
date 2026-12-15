package at.htlleonding.time;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Step8Clock {

    public static void main(String[] args) {
        Meeting kickoff = new Meeting("Kickoff", LocalDateTime.of(2026, 12, 25, 10, 0), Team.VIENNA, Duration.ofMinutes(90));

        System.out.println("-- a clock that stands still");
        Clock fixed = Clock.fixed(Instant.parse("2026-09-23T07:30:00Z"), Team.VIENNA);
        Countdown countdown = new Countdown(fixed);
        System.out.println("now:  " + LocalDateTime.now(fixed));
        System.out.println(countdown.describe(kickoff));
        System.out.println("due on 2026-09-23? " + countdown.isDue(LocalDate.of(2026, 9, 23)));
        System.out.println("due on 2026-09-24? " + countdown.isDue(LocalDate.of(2026, 9, 24)));

        System.out.println("-- a clock that runs ahead");
        Clock morning = Clock.offset(fixed, Duration.ofDays(93));
        System.out.println("now:  " + LocalDateTime.now(morning));
        System.out.println(new Countdown(morning).describe(kickoff));
        Clock afternoon = Clock.offset(fixed, Duration.ofDays(93).plusHours(4));
        System.out.println("now:  " + LocalDateTime.now(afternoon));
        System.out.println(new Countdown(afternoon).describe(kickoff));

        System.out.println("-- the real clock, only here");
        Countdown live = new Countdown(Clock.systemDefaultZone());
        System.out.println(live.describe(kickoff).replaceAll("\\d+", "N"));
    }
}
