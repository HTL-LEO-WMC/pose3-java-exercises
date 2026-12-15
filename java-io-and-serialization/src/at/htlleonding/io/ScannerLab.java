package at.htlleonding.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Scanner;

public class ScannerLab {

    public static void main(String[] args) throws IOException {
        // Scanner on a file: lines, split by hand
        try (Scanner lines = new Scanner(Path.of("data/notes.csv"))) {
            while (lines.hasNextLine()) {
                String[] parts = lines.nextLine().split(";");
                int id = Integer.parseInt(parts[0]);
                double rating = Double.parseDouble(parts[2]);
                System.out.printf("note %d: %-18s %.1f%n", id, parts[1], rating);
            }
        }

        // Scanner on a string: typed tokens, and the locale trap
        Scanner tokens = new Scanner("3 4.5 true Ada").useLocale(Locale.ROOT);   // 4.5 with a dot
        int count = tokens.nextInt();
        double rating = tokens.nextDouble();
        boolean pinned = tokens.nextBoolean();
        String name = tokens.next();
        System.out.printf("tokens: %d, %.1f, %b, %s%n", count, rating, pinned, name);

        // Scanner on System.in would look the same: new Scanner(System.in).nextLine()
        String source = Files.readString(Path.of("data/notes.csv"));
        System.out.println(source.lines().count() + " lines in the source");
    }
}
