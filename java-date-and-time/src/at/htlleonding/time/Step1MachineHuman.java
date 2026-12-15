package at.htlleonding.time;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class Step1MachineHuman {

    public static void main(String[] args) {
        System.out.println("team members: " + Team.MEMBERS.size());

        System.out.println("-- machine time");
        Instant now = Instant.parse("2026-09-23T07:30:00Z");       // fixed, so the output is reproducible
        Instant kickoff = Instant.parse("2026-12-25T09:00:00Z");
        System.out.println("now:      " + now);
        System.out.println("epoch:    " + Instant.EPOCH);
        System.out.println("millis:   " + now.toEpochMilli());
        Duration untilKickoff = Duration.between(now, kickoff);
        System.out.println("until kickoff: " + untilKickoff + " = " + untilKickoff.toHours() + " hours");
        System.out.println("ten minutes later: " + now.plus(Duration.ofMinutes(10)));

        System.out.println("-- human time");
        LocalDate christmas = LocalDate.of(2026, Month.DECEMBER, 25);
        LocalTime atTen = LocalTime.of(10, 0);
        LocalDateTime meeting = christmas.atTime(atTen);
        System.out.println("date:     " + christmas + " is a " + christmas.getDayOfWeek());
        System.out.println("time:     " + atTen);
        System.out.println("both:     " + meeting);
        System.out.println("start of day: " + christmas.atStartOfDay());
        System.out.println("leap year " + christmas.isLeapYear() + ", days in month " + christmas.lengthOfMonth());
    }
}
