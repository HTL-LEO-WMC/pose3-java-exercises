package at.htlleonding.errors;

import java.nio.file.Path;

// Step 4: why "catch (Exception e)" hides bugs
public class CatchAll {

    public static void main(String[] args) {
        StudentLoader loader = new StudentLoader();
        Path file = null;                                  // the bug: nobody set the path
        try {
            System.out.println(loader.load(file).size() + " students");
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());   // "null", and the NPE is gone
        }
        System.out.println("program continues as if nothing happened");
    }
}
