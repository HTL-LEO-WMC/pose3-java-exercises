package at.htlleonding.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class LineTool {

    public static void main(String[] args) throws IOException {
        Path source = Path.of("data/quotes.txt");

        int lines = 0;
        String longest = "";
        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {       // null at the end
                lines++;
                if (line.length() > longest.length()) {
                    longest = line;
                }
            }
        }

        Path report = Path.of("out/report.txt");
        Files.createDirectories(report.getParent());
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(report, StandardCharsets.UTF_8))) {
            out.println("Report for " + source);
            out.printf("lines:   %d%n", lines);
            out.printf("longest: %s (%d chars)%n", longest, longest.length());
        }                                                      // close() flushes the buffer

        System.out.print(Files.readString(report));
    }
}
