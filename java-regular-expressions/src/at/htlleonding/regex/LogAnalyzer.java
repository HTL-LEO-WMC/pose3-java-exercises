package at.htlleonding.regex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Steps 5 to 8 of the exercise: Pattern and Matcher over a real log file.
 * The starter only reads the file. Every step adds one static final Pattern and one method.
 */
public class LogAnalyzer {

    private final List<String> mLines;

    public LogAnalyzer(List<String> lines) {
        mLines = lines;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "server.log");
        LogAnalyzer analyzer = new LogAnalyzer(Files.readAllLines(file));
        System.out.println("read " + analyzer.mLines.size() + " lines from " + file);
    }
}
