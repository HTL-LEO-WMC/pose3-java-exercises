package at.htlleonding.time;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

public class Step7Adjusters {

    // your own rule: the last day of the month, moved back off the weekend
    static final TemporalAdjuster LAST_WORKING_DAY = temporal -> {
        LocalDate date = LocalDate.from(temporal).with(TemporalAdjusters.lastDayOfMonth());
        return switch (date.getDayOfWeek()) {
            case SATURDAY -> date.minusDays(1);
            case SUNDAY -> date.minusDays(2);
            default -> date;
        };
    };

    static final TemporalAdjuster NEXT_PAYDAY =
            TemporalAdjusters.ofDateAdjuster(d -> d.plusMonths(1).withDayOfMonth(15));

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2015, Month.OCTOBER, 15);          // a Thursday

        System.out.println("-- ready-made rules");
        System.out.println("first of month:     " + date.with(TemporalAdjusters.firstDayOfMonth()));
        System.out.println("last of month:      " + date.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println("first Monday:       " + date.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY)));
        System.out.println("last Friday:        " + date.with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY)));
        System.out.println("next Monday:        " + date.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));
        System.out.println("previous or same Thursday: " + date.with(TemporalAdjusters.previousOrSame(DayOfWeek.THURSDAY)));
        System.out.println("first of next month: " + date.with(TemporalAdjusters.firstDayOfNextMonth()));
        System.out.println("second Tuesday:     " + date.with(TemporalAdjusters.dayOfWeekInMonth(2, DayOfWeek.TUESDAY)));

        System.out.println("-- your own rules");
        System.out.println("last working day of May 2026:     " + LocalDate.of(2026, 5, 1).with(LAST_WORKING_DAY));
        System.out.println("last working day of October 2026: " + LocalDate.of(2026, 10, 1).with(LAST_WORKING_DAY));
        System.out.println("next payday after 2026-09-23:     " + LocalDate.of(2026, 9, 23).with(NEXT_PAYDAY));
        System.out.println("kickoff follow-up, first Monday of the next month: "
                           + LocalDate.of(2026, 12, 25).with(TemporalAdjusters.firstDayOfNextMonth())
                                      .with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY)));
    }
}
