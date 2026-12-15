package at.htlleonding.time;

import java.time.ZoneId;
import java.util.Locale;

public record Member(String name, ZoneId zone, Locale locale) { }
