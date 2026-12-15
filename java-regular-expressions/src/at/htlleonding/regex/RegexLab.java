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
