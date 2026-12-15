package at.htlleonding.time;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Optional;

public class Step6Parsing {

    static final DateTimeFormatter FORM = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    static final DateTimeFormatter STRICT = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm")
                                                             .withResolverStyle(ResolverStyle.STRICT);

    // user input never throws at the caller: an empty Optional means "not a date"
    static Optional<LocalDateTime> parseForm(String input, DateTimeFormatter formatter) {
        try {
            return Optional.of(LocalDateTime.parse(input, formatter));
        } catch (DateTimeParseException e) {
            System.out.println("  rejected '" + input + "': " + e.getMessage());
            return Optional.empty();
        }
    }

    public static void main(String[] args) {
        System.out.println("-- ISO needs no formatter");
        System.out.println(LocalDate.parse("2026-12-25"));
        System.out.println(LocalDateTime.parse("2026-12-25T10:00"));
        System.out.println(Instant.parse("2026-12-25T09:00:00Z"));
        System.out.println(ZonedDateTime.parse("2026-12-25T10:00+01:00[Europe/Vienna]"));

        System.out.println("-- a form field needs a pattern");
        List<String> inputs = List.of("25.12.2026 10:00", "25/12/2026 10:00", "30.02.2026 10:00", "2026-12-25 10:00");
        for (String input : inputs) {
            System.out.println(input + " -> " + parseForm(input, FORM).map(Object::toString).orElse("no meeting"));
        }

        System.out.println("-- SMART clamped 30 February, STRICT refuses it");
        System.out.println(parseForm("30.02.2026 10:00", STRICT).map(Object::toString).orElse("no meeting"));

        System.out.println("-- impossible dates are impossible");
        try {
            LocalDate.parse("2026-02-30");
        } catch (DateTimeParseException e) {
            System.out.println(e.getMessage());
        }
    }
}
