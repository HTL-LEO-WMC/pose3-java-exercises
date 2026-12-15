package at.htlleonding.errors;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

// Extensions 1 to 3, collected in one class so that the reference end state has them.
public class Extras {

    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            System.err.println("fatal in " + thread.getName() + ": " + throwable);
            System.exit(1);
        });

        StudentLoader loader = new StudentLoader();
        List<Path> files = List.of(Path.of("data/students.csv"), Path.of("data/broken.csv"));
        files.forEach(f -> {
            try {
                System.out.println(f + ": " + loader.load(f).size());
            } catch (IOException | InvalidRecordException e) {
                throw new RuntimeException("cannot load " + f, e);
            }
        });
    }

    static Student parseChecked(StudentLoader loader, String line, int lineNumber) throws InvalidRecordException {
        assert lineNumber >= 2 : "header is line 1, records start at 2, got " + lineNumber;
        return loader.parseLine(line, lineNumber);
    }
}
