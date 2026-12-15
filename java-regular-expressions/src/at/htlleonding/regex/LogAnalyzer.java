package at.htlleonding.regex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;

/**
 * Steps 5 to 8 of the exercise: Pattern and Matcher over a real log file.
 * The starter only reads the file. Every step adds one static final Pattern and one method.
 */
public class LogAnalyzer {

    private static final Pattern LINE = Pattern.compile(
            "^(?<date>\\d{4}-\\d{2}-\\d{2}) (?<time>\\d{2}:\\d{2}:\\d{2}) (?<level>[A-Z]+)\\s+(?<msg>.*)$");
    private static final Pattern IP = Pattern.compile("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");
    private static final Pattern EMAIL = Pattern.compile("\\b[\\w.+-]+@[\\w-]+(?:\\.[\\w-]+)+\\b");
    private static final Pattern PHONE_FIELD = Pattern.compile("phone=(?<number>.+)$");
    private static final Pattern PHONE = Pattern.compile("""
            ^                       # start of the string
            (                       # optional international prefix:
              (\\+|00) \\d{1,3}     #   + or 00, then 1 to 3 digit country code
              [-\\ ]?               #   optional hyphen or space
            )?
            \\(? \\d{1,4} \\)?      # 1 to 4 digit area code, optional parentheses
            [-\\ ]?                 # optional separator
            \\d{1,4}                # 1 to 4 digits
            [-\\ ]?                 # optional separator
            \\d{4,6}                # 4 to 6 digits
            $                       # end of the string
            """, Pattern.COMMENTS);

    private final List<String> mLines;

    public LogAnalyzer(List<String> lines) {
        mLines = lines;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "server.log");
        LogAnalyzer analyzer = new LogAnalyzer(Files.readAllLines(file));
        System.out.println("read " + analyzer.mLines.size() + " lines from " + file);
        analyzer.step5Levels();
        analyzer.step6Extract();
        analyzer.step7Phones();
        analyzer.step8Performance();
    }

    void step5Levels() {
        System.out.println("== Step 5: parse every line with a named-group pattern ==");
        Map<String, Integer> counts = new TreeMap<>();
        int unparsed = 0;
        for (String line : mLines) {
            Matcher m = LINE.matcher(line);
            if (m.matches()) {
                counts.merge(m.group("level"), 1, Integer::sum);
            } else {
                unparsed++;
                System.out.println("  cannot parse: " + line);
            }
        }
        System.out.println("levels: " + counts + ", unparsed lines: " + unparsed);
        Matcher first = LINE.matcher(mLines.get(0));
        if (first.matches()) {
            System.out.println("first line: date=" + first.group("date") + " time=" + first.group("time")
                    + " level=" + first.group("level") + " msg='" + first.group("msg") + "'");
        }
    }

    void step6Extract() {
        System.out.println("== Step 6: find, lookingAt, results, asPredicate ==");
        String joined = String.join("\n", mLines);
        Matcher ip = IP.matcher(joined);
        int hits = 0;
        while (ip.find()) {
            hits++;
        }
        System.out.println("IP addresses found with find(): " + hits);
        Set<String> distinctIps = IP.matcher(joined).results()
                .map(MatchResult::group)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("distinct IPs via results(): " + distinctIps);
        List<String> emails = EMAIL.matcher(joined).results()
                .map(MatchResult::group)
                .distinct()
                .toList();
        System.out.println("e-mail addresses: " + emails);
        Predicate<String> isError = Pattern.compile("\\bERROR\\b").asPredicate();
        System.out.println("error lines: " + mLines.stream().filter(isError).count());
        Predicate<String> isWellFormed = LINE.asMatchPredicate();
        System.out.println("well-formed lines: " + mLines.stream().filter(isWellFormed).count());
        String first = mLines.get(0);
        Pattern date = Pattern.compile("\\d{4}-\\d{2}-\\d{2}");
        System.out.println("date pattern on the first line: matches=" + date.matcher(first).matches()
                + " lookingAt=" + date.matcher(first).lookingAt()
                + " find=" + date.matcher(first).find());
        long words = Pattern.compile("\\s+").splitAsStream(first).count();
        System.out.println("words in the first line via splitAsStream: " + words);
    }

    void step7Phones() {
        System.out.println("== Step 7: phone numbers with a COMMENTS pattern ==");
        for (String line : mLines) {
            Matcher m = PHONE_FIELD.matcher(line);
            if (m.find()) {
                String number = m.group("number");
                System.out.printf("  '%-18s' => %s%n", number, PHONE.matcher(number).matches() ? "Valid" : "Invalid");
            }
        }
        try {
            Pattern.compile("(\\d+");
        } catch (PatternSyntaxException e) {
            System.out.println("broken pattern: " + e.getDescription() + " at index " + e.getIndex()
                    + " in '" + e.getPattern() + "'");
        }
    }

    void step8Performance() {
        System.out.println("== Step 8: recompiling and catastrophic backtracking ==");
        int rounds = 200_000;
        String sample = mLines.get(1);
        long t0 = System.nanoTime();
        int a = 0;
        for (int i = 0; i < rounds; i++) {
            if (sample.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
                a++;
            }
        }
        long t1 = System.nanoTime();
        Pattern compiled = Pattern.compile("\\d{4}-\\d{2}-\\d{2}.*");
        int b = 0;
        for (int i = 0; i < rounds; i++) {
            if (compiled.matcher(sample).matches()) {
                b++;
            }
        }
        long t2 = System.nanoTime();
        System.out.printf("String.matches x %d: %d ms, one Pattern x %d: %d ms (both counted %d)%n",
                rounds, (t1 - t0) / 1_000_000, rounds, (t2 - t1) / 1_000_000, a == b ? a : -1);
        Pattern nested = Pattern.compile("^((a+)+)+$");
        for (int n = 18; n <= 26; n += 2) {
            String evil = "a".repeat(n) + "b";
            long t3 = System.nanoTime();
            boolean result = nested.matcher(evil).matches();
            System.out.printf("^((a+)+)+$ on %d a and a b: %s after %d ms%n", n, result, (System.nanoTime() - t3) / 1_000_000);
        }
        String evil = "a".repeat(26) + "b";
        long t4 = System.nanoTime();
        boolean possessive = Pattern.compile("^((a++)+)+$").matcher(evil).matches();
        System.out.printf("^((a++)+)+$ on 26 a and a b: %s after %d ms%n", possessive, (System.nanoTime() - t4) / 1_000_000);
    }
}
