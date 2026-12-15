package at.htlleonding.io;

import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class RogueDemo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Files.createDirectories(Path.of("out"));
        Path file = Path.of("out/rogue.ser");

        // the "attacker" writes a stream that names a class we never asked for
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(new Rogue());
        }

        // 1. an unfiltered ObjectInputStream: the Rogue code runs BEFORE the cast fails
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            Notebook notebook = (Notebook) in.readObject();
            System.out.println(notebook);
        } catch (ClassCastException e) {
            System.out.println("unfiltered: " + e.getMessage());
        }

        // 2. the filtered SerialStore: rejected before any Rogue code runs
        try {
            new SerialStore().load(file);
        } catch (InvalidClassException e) {
            System.out.println("filtered:   " + e.getMessage());
        }
    }
}
