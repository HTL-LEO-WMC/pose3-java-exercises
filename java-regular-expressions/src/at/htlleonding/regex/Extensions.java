package at.htlleonding.regex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

/**
 * The extensions at the end of the exercise, for pupils who are ahead.
 */
public class Extensions {

    private static final Pattern PASSWORD = Pattern.compile("^(?=.*\\d)(?=.*[A-Z])(?=.*[a-z]).{8,}$");
    private static final Pattern THOUSANDS = Pattern.compile("(?<=\\d)(?=(\\d{3})+\\b)");
    private static final Pattern EMAIL = Pattern.compile("\\b([\\w.+-])[\\w.+-]*@(?<domain>[\\w-]+(?:\\.[\\w-]+)+)\\b");

    public static void main(String[] args) throws IOException {
        System.out.println("-- 1: password rules with lookahead");
        for (String candidate : List.of("secret", "Secret12", "SECRET12", "longbutnodigits", "Str0ngEnough")) {
            System.out.printf("  %-16s => %s%n", candidate, PASSWORD.matcher(candidate).matches() ? "ok" : "rejected");
        }

        System.out.println("-- 2: thousands separators");
        System.out.println("  " + THOUSANDS.matcher("Order 4711 total 1999 cents, 1234567 bytes").replaceAll("."));

        System.out.println("-- 3: anonymise the log");
        List<String> lines = Files.readAllLines(Path.of("server.log"));
        lines.stream()
             .filter(line -> line.contains("@"))
             .map(line -> EMAIL.matcher(line).replaceAll(mr -> mr.group(1) + "***@" + mr.group("domain")))
             .forEach(line -> System.out.println("  " + line));
    }
}
