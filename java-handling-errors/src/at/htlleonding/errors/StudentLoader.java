package at.htlleonding.errors;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentLoader {

    // Step 7: try-with-resources, the reader is closed on every path
    public List<Student> load(Path file) throws IOException, InvalidRecordException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String header = reader.readLine();               // skip "name;age;grade"
            if (header == null) {
                return students;
            }
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                students.add(parseLine(line, lineNumber));
            }
        }
        return students;
    }

    // Step 5: wrap the low-level exceptions into our own, keep the cause
    Student parseLine(String line, int lineNumber) throws InvalidRecordException {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new InvalidRecordException(
                    "expected 3 fields but found " + parts.length + ": \"" + line + "\"", lineNumber);
        }
        try {
            return new Student(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("not a number in \"" + line + "\"", lineNumber, e);
        } catch (IllegalArgumentException e) {
            throw new InvalidRecordException(e.getMessage() + " in \"" + line + "\"", lineNumber, e);
        }
    }

    // Step 3: handle here instead of delegating, with a finally that always reports
    public List<Student> loadOrEmpty(Path file) {
        List<Student> students = List.of();
        try {
            students = load(file);
        } catch (NoSuchFileException e) {
            System.err.println("no such file: " + e.getFile());
        } catch (IOException e) {
            System.err.println("cannot read " + file + ": " + e.getMessage());
        } catch (InvalidRecordException e) {
            System.err.println("line " + e.getLineNumber() + ": " + e.getMessage());
        } finally {
            System.err.println("loaded " + students.size() + " students from " + file);
        }
        return students;
    }
}
