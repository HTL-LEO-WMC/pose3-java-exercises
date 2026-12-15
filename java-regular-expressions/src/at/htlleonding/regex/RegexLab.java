package at.htlleonding.regex;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Steps 1 to 4 of the exercise: the building blocks of a regular expression,
 * tried out one static method per step. Each step adds a method and a call in main.
 */
public class RegexLab {

    public static void main(String[] args) {
        System.out.println("RegexLab ready");
        step1Escaping();
        step2Tokens();
        step3Groups();
        step4Replacements();
    }

    static void step1Escaping() {
        System.out.println("== Step 1: escaping and matches ==");
        String digits = "\\d+";
        System.out.println("the literal \"\\\\d+\" has length " + digits.length() + " and reads " + digits);
        System.out.println("1234  postal code? " + "1234".matches("[1-9]\\d{3}") + " by hand: " + isPostalCodeByHand("1234"));
        System.out.println("0123  postal code? " + "0123".matches("[1-9]\\d{3}") + " by hand: " + isPostalCodeByHand("0123"));
        System.out.println("12345 postal code? " + "12345".matches("[1-9]\\d{3}") + " by hand: " + isPostalCodeByHand("12345"));
        System.out.println("a.b matches a\\.b? " + "a.b".matches("a\\.b"));
        System.out.println("axb matches a\\.b? " + "axb".matches("a\\.b"));
        System.out.println("axb matches a.b?   " + "axb".matches("a.b"));
        String quoted = """
                "(\\w+)"\\s*=\\s*"(\\w+)"
                """.strip();
        System.out.println("text block pattern: " + quoted);
        System.out.println("\"key\" = \"value\" matches it? " + "\"key\" = \"value\"".matches(quoted));
    }

    static void step2Tokens() {
        System.out.println("== Step 2: classes, boundaries, quantifiers ==");
        System.out.println("cat in 'the cat sat'? " + Pattern.compile("\\bcat\\b").matcher("the cat sat").find());
        System.out.println("cat in 'category'?    " + Pattern.compile("\\bcat\\b").matcher("category").find());
        System.out.println("Müller is \\w+?      " + "Müller".matches("\\w+"));
        System.out.println("Müller is (?U)\\w+?  " + "Müller".matches("(?U)\\w+"));
        System.out.println("Müller is \\p{L}+?   " + "Müller".matches("\\p{L}+"));
        System.out.println("[a-z&&[^bc]] on b: " + "b".matches("[a-z&&[^bc]]") + ", on d: " + "d".matches("[a-z&&[^bc]]"));
        String html = "<b>bold</b> and <i>italic</i>";
        System.out.println("greedy     <.+>  : " + firstMatch("<.+>", html));
        System.out.println("reluctant  <.+?> : " + allMatches("<.+?>", html));
        System.out.println("possessive <.++> : " + firstMatch("<.++>", html));
        System.out.println("a{2,4} on aaaaa: " + firstMatch("a{2,4}", "aaaaa") + ", a{2,4}? : " + firstMatch("a{2,4}?", "aaaaa"));
        System.out.println("^abc on abc123: " + firstMatch("^abc", "abc123") + ", on 123abc: " + firstMatch("^abc", "123abc"));
    }

    static void step3Groups() {
        System.out.println("== Step 3: groups, names, back references ==");
        Matcher m = Pattern.compile("((A)(B(C)))D").matcher("ABCD");
        if (m.matches()) {
            System.out.println("groupCount = " + m.groupCount());
            for (int i = 0; i <= m.groupCount(); i++) {
                System.out.println("  group " + i + ": " + m.group(i));
            }
        }
        Matcher date = Pattern.compile("(?<year>\\d{4})-(?<month>\\d{2})-(?<day>\\d{2})").matcher("2026-09-22");
        if (date.matches()) {
            System.out.println("year=" + date.group("year") + " month=" + date.group("month") + " day=" + date.group(3));
        }
        System.out.println("doubled word in 'it is the the end': " + firstMatch("\\b(\\w+) \\1\\b", "it is the the end"));
        System.out.println("<b>bold</b> closes its own tag? " + "<b>bold</b>".matches("<(?<tag>\\w+)>.*?</\\k<tag>>"));
        System.out.println("<b>bold</i> closes its own tag? " + "<b>bold</i>".matches("<(?<tag>\\w+)>.*?</\\k<tag>>"));
        Matcher alt = Pattern.compile("(a)|(b)").matcher("b");
        alt.matches();
        System.out.println("(a)|(b) on b: group 1 = " + alt.group(1) + ", group 2 = " + alt.group(2));
    }

    static void step4Replacements() {
        System.out.println("== Step 4: replacements and the String methods ==");
        String iso = "2026-09-22";
        System.out.println("numbered: " + iso.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "$3.$2.$1"));
        System.out.println("named:    " + iso.replaceAll("(?<y>\\d{4})-(?<m>\\d{2})-(?<d>\\d{2})", "${d}.${m}.${y}"));
        System.out.println("escaped dollar: " + "price: 10".replaceAll("\\d+", "\\$20"));
        System.out.println("quoteReplacement: " + "a".replaceAll("a", Matcher.quoteReplacement("$1.00")));
        System.out.println("function: " + Pattern.compile("\\d+").matcher("a1b22c333")
                .replaceAll(mr -> String.valueOf(mr.group().length())));
        System.out.println("abc matches a.c? " + "abc".matches("a.c") + ", matches b? " + "abc".matches("b"));
        System.out.println("replaceAll \\d+ -> #: " + "a1b22c333".replaceAll("\\d+", "#")
                + ", replaceFirst: " + "a1b22c333".replaceFirst("\\d+", "#"));
        System.out.println("a.b.c replace(\".\", \"-\")    : " + "a.b.c".replace(".", "-"));
        System.out.println("a.b.c replaceAll(\".\", \"-\") : " + "a.b.c".replaceAll(".", "-"));
        System.out.println("split on \\s*,\\s*: " + Arrays.toString("en, de ,fr".split("\\s*,\\s*")));
        System.out.println("1.2.3 split(\".\")       : " + Arrays.toString("1.2.3".split(".")));
        System.out.println("1.2.3 split(\"\\\\.\")     : " + Arrays.toString("1.2.3".split("\\.")));
        System.out.println("1.2.3 split(quote(\".\")): " + Arrays.toString("1.2.3".split(Pattern.quote("."))));
    }

    /** The first match of regex in input, quoted, or "no match". */
    static String firstMatch(String regex, String input) {
        Matcher m = Pattern.compile(regex).matcher(input);
        return m.find() ? "'" + m.group() + "'" : "no match";
    }

    /** Every match of regex in input, in order. */
    static List<String> allMatches(String regex, String input) {
        List<String> matches = new ArrayList<>();
        Matcher m = Pattern.compile(regex).matcher(input);
        while (m.find()) {
            matches.add(m.group());
        }
        return matches;
    }

    /** The hand-written postal code check from the deck, kept for comparison. */
    static boolean isPostalCodeByHand(String s) {
        if (s == null || s.length() != 4) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return s.charAt(0) != '0';
    }
}
