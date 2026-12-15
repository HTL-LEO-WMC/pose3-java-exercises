package at.htlleonding.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class SerialStore {

    /** Only these classes may appear in a stream we read. Everything else is rejected. */
    private static final ObjectInputFilter FILTER = ObjectInputFilter.Config.createFilter(
            "at.htlleonding.io.Notebook;at.htlleonding.io.Note;at.htlleonding.io.Tag;"
            + "java.util.ArrayList;java.lang.*;!*");

    public void save(Notebook notebook, Path file) throws IOException {
        try (OutputStream bytes = Files.newOutputStream(file);
             ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(notebook);                   // the whole graph: notes, tags, lists
        }
    }

    public Notebook load(Path file) throws IOException, ClassNotFoundException {
        try (InputStream bytes = Files.newInputStream(file);
             ObjectInputStream in = new ObjectInputStream(bytes)) {   // reads the header: may throw
            in.setObjectInputFilter(FILTER);
            return (Notebook) in.readObject();          // Object comes back, we cast
        }
    }
}
