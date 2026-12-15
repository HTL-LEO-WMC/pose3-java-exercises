package at.htlleonding.time;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Step5Formatting {

    static final DateTimeFormatter AGENDA = DateTimeFormatter.ofPattern("EEEE, d. MMMM yyyy HH:mm z");

    public static void main(String[] args) {
        Meeting kickoff = new Meeting("Kickoff", LocalDateTime.of(2026, 12, 25, 10, 0), Team.VIENNA, Duration.ofMinutes(90));
        ZonedDateTime start = kickoff.start();

        System.out.println("-- ISO 8601, for machines");
        System.out.println(start.toLocalDateTime());
        System.out.println(start.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println(start.format(DateTimeFormatter.BASIC_ISO_DATE));
        System.out.println(start.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
        System.out.println(start.format(DateTimeFormatter.ISO_ZONED_DATE_TIME));
        System.out.println(start.format(DateTimeFormatter.ISO_INSTANT));
        System.out.println(start.format(DateTimeFormatter.RFC_1123_DATE_TIME));

        System.out.println("-- patterns, for people");
        System.out.println(start.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
        System.out.println(start.format(DateTimeFormatter.ofPattern("E, dd.MM.yy HH:mm", Locale.ENGLISH)));
        System.out.println(start.format(DateTimeFormatter.ofPattern("E, dd.MM.yy HH:mm", Locale.GERMAN)));
        System.out.println("the hh trap: " + start.withHour(0).format(DateTimeFormatter.ofPattern("hh:mm"))
                           + " versus " + start.withHour(0).format(DateTimeFormatter.ofPattern("HH:mm")));

        System.out.println("-- the agenda, one line per member");
        for (Member member : Team.MEMBERS) {
            System.out.printf("%-6s %s%n", member.name(),
                              kickoff.startIn(member.zone()).format(AGENDA.withLocale(member.locale())));
        }
    }
}
