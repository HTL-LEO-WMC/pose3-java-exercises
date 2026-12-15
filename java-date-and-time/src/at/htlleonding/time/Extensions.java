package at.htlleonding.time;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class Extensions {

    // extension 1: a series of meetings, every second Friday, as a stream of moments
    static List<ZonedDateTime> series(Meeting first, int count) {
        return Stream.iterate(first.start(), start -> start.plus(Period.ofWeeks(2)))
                     .limit(count)
                     .toList();
    }

    // extension 2: the same weekday in every language of the team
    static void weekdayNames(DayOfWeek day) {
        for (Member member : Team.MEMBERS) {
            System.out.println(member.name() + ": " + day.getDisplayName(TextStyle.FULL, member.locale()));
        }
    }

    // extension 3: talking to old code
    static Instant fromLegacy(Date legacy) {
        return legacy.toInstant();
    }

    public static void main(String[] args) {
        Meeting standup = new Meeting("Standup", LocalDateTime.of(2026, 10, 16, 9, 0), Team.VIENNA, Duration.ofMinutes(15));
        series(standup, 4).forEach(System.out::println);
        weekdayNames(DayOfWeek.FRIDAY);
        System.out.println(fromLegacy(new Date(0)));
    }
}
