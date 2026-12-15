package at.htlleonding.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BinaryNotes {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("out"));
        String file = "out/notes.bin";

        try (DataOutputStream out = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(file)))) {
            out.writeInt(2);                          // how many notes follow: 4 bytes, big-endian
            out.writeInt(1);                          // id
            out.writeUTF("Buy milk");                 // 2-byte length, then the characters
            out.writeDouble(4.5);                     // 8 bytes, IEEE 754
            out.writeBoolean(true);                   // 1 byte
            out.writeInt(2);
            out.writeUTF("Grüße");                    // ü and ß take two bytes each
            out.writeDouble(3.0);
            out.writeBoolean(false);
        }
        System.out.println(Files.size(Path.of(file)) + " bytes written to " + file);

        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            int count = in.readInt();                 // the SAME order as written
            for (int i = 0; i < count; i++) {
                int id = in.readInt();
                String title = in.readUTF();
                double rating = in.readDouble();
                boolean pinned = in.readBoolean();
                System.out.printf("note %d: %-10s rating %.1f pinned %b%n", id, title, rating, pinned);
            }
        }
    }
}
