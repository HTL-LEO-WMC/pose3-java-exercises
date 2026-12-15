package at.htlleonding.gradebook;

import java.util.Arrays;

public class GradeBook {

    private static final double PASS_MARK = 50.0;

    public static void main(String[] args) {
        String course = args.length > 0 ? args[0] : "WMC";
        System.out.println("Grade book for " + course);
        primitives();
        strings();
        arrays();
        switches();
        report();
    }

    static void primitives() {
        System.out.println("\n-- primitives and wrappers");
        int studentCount = 3;
        long lastEdited = 1_758_000_000_000L;      // milliseconds since 1970, needs the L
        double average = 71.25;
        char bestLetter = 'A';
        boolean published = false;
        System.out.printf("%d students, average %.2f, best %c, published %b, edited %d%n",
                studentCount, average, bestLetter, published, lastEdited);

        byte overflow = (byte) 200;                // Java's byte is signed
        System.out.println("(byte) 200 = " + overflow + ", & 0xFF = " + (overflow & 0xFF));

        Integer boxed = studentCount;              // autoboxing
        int unboxed = boxed;                       // unboxing
        System.out.println("boxed " + boxed + ", unboxed " + unboxed + ", parsed " + Integer.parseInt("42"));

        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println("127 == 127: " + (a == b) + ", 128 == 128: " + (c == d) + ", equals: " + c.equals(d));
    }

    static void strings() {
        System.out.println("\n-- strings");
        String name = "Ada";
        String typed = new String("Ada");
        System.out.println("== " + (name == typed) + ", equals " + name.equals(typed)
                + ", ignoreCase " + name.equalsIgnoreCase("ADA"));
        System.out.println("%s scored %d of %d points (%.1f%%)".formatted(name, 43, 60, 43 * 100.0 / 60));

        String header = """
                Name       Points  Grade
                ========== ======  =====
                """;
        System.out.print(header);

        StringBuilder row = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            row.append(i).append(';');             // a loop: StringBuilder, not +
        }
        System.out.println("built in a loop: " + row);
        System.out.println("😄 has length " + "😄".length() + " but " + "😄".codePointCount(0, 2) + " code point");
    }

    static void arrays() {
        System.out.println("\n-- arrays and loops");
        int[] points = {43, 58, 27, 60};
        System.out.println(Arrays.toString(points) + " has length " + points.length);

        int sum = 0;
        int max = points[0];
        for (int p : points) {
            sum += p;
            if (p > max) {
                max = p;
            }
        }
        System.out.printf("sum %d, max %d, average %.2f%n", sum, max, (double) sum / points.length);

        int[][] perStudent = {{43, 58}, {27}, {60, 55, 59}};   // jagged: rows of different length
        int i = 0;
        while (i < perStudent.length) {
            System.out.println("student " + i + ": " + Arrays.toString(perStudent[i])
                    + ", " + perStudent[i].length + " tests");
            i++;
        }

        String[] names = new String[2];
        System.out.println("unset element: " + names[0]);
    }

    static void switches() {
        System.out.println("\n-- switch");
        for (int percent : new int[] {95, 82, 71, 55, 30}) {
            int grade = Grades.toGrade(percent);
            System.out.println(percent + " percent -> grade " + grade + " (" + Grades.name(grade) + ")");
        }

        Object[] inputs = {60, 140, "sixty", null, 'A', 3.5};
        for (Object input : inputs) {
            System.out.println(Grades.describe(input));
        }
    }

    static void report() {
        System.out.println("\n-- report");
        String[] names = {"Ada", "Grace", "Linus"};
        int[] points = {43, 58, 27};
        int maxPoints = 60;

        StringBuilder out = new StringBuilder("""
                Name       Points  Grade
                ========== ======  =====
                """);
        for (int i = 0; i < names.length; i++) {
            int percent = points[i] * 100 / maxPoints;
            out.append("%-10s %6d  %5d%n".formatted(names[i], points[i], Grades.toGrade(percent)));
        }
        out.append(String.join(", ", names)).append(" graded, pass mark ").append(PASS_MARK).append(" percent");
        System.out.println(out);
    }
}
