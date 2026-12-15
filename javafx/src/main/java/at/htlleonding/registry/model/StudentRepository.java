package at.htlleonding.registry.model;

import java.util.ArrayList;
import java.util.List;

/** The model: plain Java, no javafx.scene imports. Pretends to be a slow database. */
public class StudentRepository {

    private final List<Student> mStudents = new ArrayList<>();

    public void save(Student student) {
        mStudents.add(student);
    }

    public List<Student> findAll() {
        return List.copyOf(mStudents);
    }

    /** Simulates an import from a slow source: one student per half second. */
    public List<Student> importDemoData(ProgressCallback callback) throws InterruptedException {
        String[][] rows = {
                {"Ada Lovelace", "ada@example.org", "3AHIF"},
                {"Grace Hopper", "grace@example.org", "3AHIF"},
                {"Linus Torvalds", "linus@example.org", "4AHIF"},
                {"Margaret Hamilton", "margaret@example.org", "4AHIF"},
                {"Ken Thompson", "ken@example.org", "5AHIF"}
        };
        List<Student> imported = new ArrayList<>();
        for (int i = 0; i < rows.length; i++) {
            Thread.sleep(500);                                   // the slow part
            Student student = new Student(rows[i][0], rows[i][1], rows[i][2]);
            mStudents.add(student);
            imported.add(student);
            callback.progress(i + 1, rows.length);
        }
        return imported;
    }

    @FunctionalInterface
    public interface ProgressCallback {
        void progress(long done, long total);
    }
}
