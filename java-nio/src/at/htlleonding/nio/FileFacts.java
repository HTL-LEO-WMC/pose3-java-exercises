package at.htlleonding.nio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.stream.Stream;

public class FileFacts {

    public static void main(String[] args) throws IOException {
        Path notes = Path.of("sample/docs/notes.md");

        String text = Files.readString(notes);                         // UTF-8, whole file
        List<String> lines = Files.readAllLines(notes);
        System.out.println(text.length() + " chars, " + lines.size() + " lines, first: " + lines.get(0));

        try (Stream<String> stream = Files.lines(notes)) {             // lazy, must be closed
            System.out.println(stream.filter(l -> l.startsWith("- ")).count() + " bullet lines");
        }

        System.out.println("exists:      " + Files.exists(notes));
        System.out.println("directory?   " + Files.isDirectory(notes.getParent()));
        System.out.println("size:        " + Files.size(notes) + " bytes");
        BasicFileAttributes attrs = Files.readAttributes(notes, BasicFileAttributes.class);
        System.out.println("regular?     " + attrs.isRegularFile() + ", modified " + attrs.lastModifiedTime());

        Path out = Path.of("out/facts.txt");
        Files.createDirectories(out.getParent());
        Files.writeString(out, "first line\n", StandardCharsets.UTF_8);          // create or truncate
        Files.writeString(out, "second line\n", StandardOpenOption.APPEND);
        Files.write(out, List.of("third", "fourth"), StandardOpenOption.APPEND); // one line per element
        System.out.println("written:     " + Files.readAllLines(out));

        try {
            Files.size(Path.of("sample/missing.txt"));
        } catch (NoSuchFileException e) {
            System.out.println("missing:     NoSuchFileException: " + e.getMessage());
        }
    }
}
