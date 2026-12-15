package at.htlleonding.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SerialDemo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Files.createDirectories(Path.of("out"));
        Path file = Path.of("out/notebook.ser");

        Notebook notebook = new Notebook("school");
        notebook.add(new Note(1, "Buy milk", 4.5, "ada").tag("home"));
        notebook.add(new Note(2, "Read the NIO deck", 3.0, "grace").tag("school").tag("java"));
        System.out.println("before: " + notebook);
        notebook.getNotes().forEach(n -> System.out.println("  " + n));

        SerialStore store = new SerialStore();
        store.save(notebook, file);
        System.out.println(Files.size(file) + " bytes in " + file);

        Note.sInstances = 99;                            // static: not in the file, stays 99
        Notebook back = store.load(file);
        System.out.println("after:  " + back);
        back.getNotes().forEach(n -> System.out.println("  " + n));
        System.out.println("instances counter: " + Note.sInstances);
    }
}
