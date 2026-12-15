package at.htlleonding.time;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZonedDateTime;

public class Step3PeriodDuration {

    static void switchDay(LocalDateTime noonBefore) {
        ZonedDateTime start = noonBefore.atZone(Team.VIENNA);
        ZonedDateTime plusPeriod = start.plus(Period.ofDays(1));      // tomorrow, same wall clock
        ZonedDateTime plusDuration = start.plus(Duration.ofDays(1));  // exactly 86 400 seconds later
        System.out.println("start:         " + start);
        System.out.println("plus Period:   " + plusPeriod + "  real hours: " + Duration.between(start, plusPeriod).toHours());
        System.out.println("plus Duration: " + plusDuration + "  real hours: " + Duration.between(start, plusDuration).toHours());
    }

    public static void main(String[] args) {
        System.out.println("-- March: the night is one hour short");
        switchDay(LocalDateTime.of(2026, 3, 28, 12, 0));

        System.out.println("-- October: the night is one hour long");
        switchDay(LocalDateTime.of(2026, 10, 24, 12, 0));

        System.out.println("-- the gap and the overlap");
        LocalDateTime gap = LocalDateTime.of(2026, 3, 29, 2, 30);            // does not exist in Vienna
        System.out.println(gap + " in Vienna is " + gap.atZone(Team.VIENNA));
        LocalDateTime overlap = LocalDateTime.of(2026, 10, 25, 2, 30);       // exists twice
        ZonedDateTime first = overlap.atZone(Team.VIENNA);
        ZonedDateTime second = first.withLaterOffsetAtOverlap();
        System.out.println(overlap + " in Vienna is " + first + " or " + second
                           + ", " + Duration.between(first, second) + " apart");
    }
}
