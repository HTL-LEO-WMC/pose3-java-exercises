package at.htlleonding.time;

import java.time.ZoneId;
import java.util.List;
import java.util.Locale;

public final class Team {

    public static final ZoneId VIENNA = ZoneId.of("Europe/Vienna");
    public static final ZoneId TOKYO = ZoneId.of("Asia/Tokyo");
    public static final ZoneId LOS_ANGELES = ZoneId.of("America/Los_Angeles");

    public static final List<Member> MEMBERS = List.of(
            new Member("Ada", VIENNA, Locale.of("de", "AT")),
            new Member("Yuki", TOKYO, Locale.JAPAN),
            new Member("Grace", LOS_ANGELES, Locale.US));

    private Team() { }
}
