package at.htlleonding.nio;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.stream.Stream;

public class Sync {

    public static void main(String[] args) throws IOException {
        Path source = Path.of("sample");
        Path mirror = Path.of("out/mirror");

        // 1. copy the tree: directories first, then every file
        Files.walkFileTree(source, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Files.createDirectories(mirror.resolve(source.relativize(dir)));
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.copy(file, mirror.resolve(source.relativize(file)),
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
                return FileVisitResult.CONTINUE;
            }
        });
        try (Stream<Path> copied = Files.walk(mirror)) {
            System.out.println("copied " + copied.filter(Files::isRegularFile).count() + " files into " + mirror);
        }

        // 2. move, delete, temp
        Path moved = Files.move(mirror.resolve("README.txt"), mirror.resolve("docs/README.txt"),
                StandardCopyOption.REPLACE_EXISTING);
        System.out.println("moved to " + moved + ", old name exists? " + Files.exists(mirror.resolve("README.txt")));

        System.out.println("deleted tmp.bin? " + Files.deleteIfExists(mirror.resolve(".cache/tmp.bin")));
        System.out.println("deleted again?   " + Files.deleteIfExists(mirror.resolve(".cache/tmp.bin")));

        Path tmp = Files.createTempFile("sync-", ".log");
        Files.writeString(tmp, "sync done\n");
        System.out.println("temp file " + tmp.getFileName() + " in " + tmp.getParent() + ", " + Files.size(tmp) + " bytes");
        Files.delete(tmp);

        // 3. delete the whole mirror: files first, then the emptied directories
        Files.walkFileTree(mirror, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }
        });
        System.out.println("mirror gone? " + Files.notExists(mirror));
    }
}
