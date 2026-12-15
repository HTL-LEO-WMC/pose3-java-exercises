package at.htlleonding.errors;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class App {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("usage: java -cp out at.htlleonding.errors.App <csv file>");
            System.exit(2);                                   // usage error, our own code
        }
        Path file = Path.of(args[0]);
        StudentLoader loader = new StudentLoader();

        try (AuditLog audit = new AuditLog("main", false)) {
            audit.note("loading " + file);
            List<Student> students = loader.load(file);
            for (Student s : students) {
                System.out.println(s);
            }
            audit.note(students.size() + " students loaded");
        } catch (InvalidRecordException e) {
            System.err.println("line " + e.getLineNumber() + " of " + file + ": " + e.getMessage());
            e.printStackTrace();
            System.exit(3);
        } catch (IOException e) {
            System.err.println("cannot read " + file + ": " + e.getMessage());
            System.exit(4);
        }
    }
}
