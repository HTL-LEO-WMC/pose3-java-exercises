package at.htlleonding.gradebook;

public class Grades {

    /** Austrian grade 1 (best) to 5 (fail) from a percentage. A switch expression: exhaustive, no break. */
    static int toGrade(int percent) {
        return switch (percent / 10) {
            case 10, 9 -> 1;
            case 8 -> 2;
            case 7 -> 3;
            case 6, 5 -> 4;
            default -> 5;
        };
    }

    /** The classic statement form, with fall-through and break, as in C. */
    static String name(int grade) {
        String name;
        switch (grade) {
            case 1:
                name = "sehr gut";
                break;
            case 2:
                name = "gut";
                break;
            case 3:
                name = "befriedigend";
                break;
            case 4:
                name = "genuegend";
                break;
            default:
                name = "nicht genuegend";
        }
        return name;
    }

    /** Pattern matching: type patterns, a guard, and case null. */
    static String describe(Object input) {
        return switch (input) {
            case null -> "nothing entered";
            case Integer percent when percent > 100 -> "more than 100 percent? " + percent;
            case Integer percent -> percent + " percent is grade " + toGrade(percent);
            case String text -> "text '" + text + "' is not a number";
            case Character letter -> "letter grade " + letter;
            default -> "unexpected " + input.getClass().getSimpleName();
        };
    }
}
