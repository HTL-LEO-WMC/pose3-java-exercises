package at.htlleonding.time;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.time.MonthDay;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Step2Fluent {

    public static void main(String[] args) {
        System.out.println("-- the discarded return value");
        LocalDate due = LocalDate.of(2026, 12, 25);
        due.plusDays(7);                                   // computed and thrown away
        System.out.println("still:    " + due);
        LocalDate later = due.plusDays(7);
        System.out.println("later:    " + later);

        System.out.println("-- arithmetic clamps");
        LocalDate endOfJanuary = LocalDate.of(2026, 1, 31);
        System.out.println(endOfJanuary + " + 1 month = " + endOfJanuary.plusMonths(1));
        System.out.println(endOfJanuary.withYear(2028) + " + 1 month = " + endOfJanuary.withYear(2028).plusMonths(1));
        LocalTime late = LocalTime.of(23, 30);
        System.out.println(late + " + 1 hour = " + late.plusHours(1));

        System.out.println("-- differences");
        LocalDate birthday = LocalDate.of(2008, 5, 17);
        LocalDate today = LocalDate.of(2026, 9, 23);
        System.out.println("days:   " + ChronoUnit.DAYS.between(birthday, today));
        System.out.println("years:  " + ChronoUnit.YEARS.between(birthday, today));
        Period age = Period.between(birthday, today);
        System.out.println("period: " + age + " = " + age.getYears() + " years, "
                           + age.getMonths() + " months, " + age.getDays() + " days");

        System.out.println("-- enums and partial dates");
        System.out.println(DayOfWeek.SUNDAY.plus(5) + " " + DayOfWeek.SUNDAY.getValue() + " " + DayOfWeek.of(1));
        System.out.println(Month.FEBRUARY.plus(13) + " " + Month.FEBRUARY.length(true) + " "
                           + Month.FEBRUARY.getDisplayName(TextStyle.FULL, Locale.GERMAN));
        System.out.println("2028 leap: " + Year.of(2028).isLeap());
        YearMonth invoice = YearMonth.of(2026, 9);
        System.out.println(invoice + " ends " + invoice.atEndOfMonth() + ", next " + invoice.plusMonths(1));
        System.out.println("christmas eve 2027: " + MonthDay.of(12, 24).atYear(2027));
    }
}
