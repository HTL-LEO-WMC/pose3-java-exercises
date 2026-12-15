package at.htlleonding.nio;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.stream.Stream;

public class DirReport {

    public static void main(String[] args) throws IOException {
        Path root = Path.of(args.length > 0 ? args[0] : "sample");

        System.out.println("-- list: one level");
        try (Stream<Path> entries = Files.list(root)) {
            entries.sorted().forEach(e -> System.out.println("   " + e));
        }

        System.out.println("-- walk: every .txt in the tree");
        try (Stream<Path> tree = Files.walk(root)) {
            tree.filter(Files::isRegularFile)
                .filter(f -> f.toString().endsWith(".txt"))
                .sorted()
                .forEach(f -> System.out.println("   " + f));
        }

        System.out.println("-- find: files larger than 30 bytes, depth 2");
        try (Stream<Path> found = Files.find(root, 2,
                (path, attrs) -> attrs.isRegularFile() && attrs.size() > 30)) {
            found.sorted().forEach(f -> System.out.println("   " + f));
        }

        System.out.println("-- glob: *.{txt,md} in docs");
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(root.resolve("docs"), "*.{txt,md}")) {
            for (Path entry : ds) {
                System.out.println("   " + entry.getFileName());
            }
        }

        System.out.println("-- walkFileTree: size per directory, skipping .cache");
        Files.walkFileTree(root, new SimpleFileVisitor<>() {
            private long mBytes;

            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                if (dir.getFileName().toString().equals(".cache")) {
                    return FileVisitResult.SKIP_SUBTREE;
                }
                mBytes = 0;
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                mBytes += attrs.size();
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) {
                System.out.printf("   %-14s %4d bytes in its own files%n", dir, mBytes);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
