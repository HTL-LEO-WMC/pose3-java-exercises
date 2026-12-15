package at.htlleonding.time;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class Step4Zones {

    public static void main(String[] args) {
        Meeting kickoff = new Meeting("Kickoff", LocalDateTime.of(2026, 12, 25, 10, 0), Team.VIENNA, Duration.ofMinutes(90));

        System.out.println("-- one meeting, three wall clocks");
        System.out.println("start:   " + kickoff.start());
        System.out.println("end:     " + kickoff.end());
        System.out.println("instant: " + kickoff.instant());
        for (Member member : Team.MEMBERS) {
            System.out.println(member.name() + " sees " + kickoff.startIn(member.zone()));
        }

        System.out.println("-- same instant versus same local");
        ZonedDateTime utc = LocalDateTime.of(2026, 12, 25, 0, 0).atZone(ZoneOffset.UTC);
        System.out.println("utc:          " + utc);
        System.out.println("same instant: " + utc.withZoneSameInstant(Team.TOKYO));
        System.out.println("same local:   " + utc.withZoneSameLocal(Team.TOKYO));
        System.out.println("as local:     " + utc.withZoneSameInstant(Team.LOS_ANGELES).toLocalDateTime());

        System.out.println("-- a summer meeting has another offset");
        Meeting summer = new Meeting("Review", LocalDateTime.of(2026, 7, 1, 10, 0), Team.VIENNA, Duration.ofHours(1));
        System.out.println(summer.start() + " -> " + summer.startIn(Team.LOS_ANGELES));
    }
}
