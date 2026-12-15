package at.htlleonding.nio;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.concurrent.TimeUnit;

public class Watcher {

    public static void main(String[] args) throws IOException, InterruptedException {
        Path inbox = Path.of("out/inbox");
        Files.createDirectories(inbox);

        Thread watcherThread = new Thread(() -> watch(inbox), "watcher");
        watcherThread.start();
        Thread.sleep(500);                                             // let the watcher register

        Path letter = inbox.resolve("letter.txt");                     // the "user" changes the folder
        Files.writeString(letter, "hello\n");
        Thread.sleep(300);
        Files.writeString(letter, "world\n", StandardOpenOption.APPEND);
        Thread.sleep(300);
        Files.delete(letter);

        watcherThread.join();                                          // ends after two quiet seconds
        System.out.println("main: done");
    }

    static void watch(Path dir) {
        try (WatchService watcher = FileSystems.getDefault().newWatchService()) {
            dir.register(watcher,
                    StandardWatchEventKinds.ENTRY_CREATE,
                    StandardWatchEventKinds.ENTRY_MODIFY,
                    StandardWatchEventKinds.ENTRY_DELETE);
            System.out.println("watching " + dir);

            while (true) {
                WatchKey key = watcher.poll(2, TimeUnit.SECONDS);      // null after two quiet seconds
                if (key == null) {
                    System.out.println("watcher: nothing for two seconds, stopping");
                    return;
                }
                for (WatchEvent<?> event : key.pollEvents()) {
                    Path changed = dir.resolve((Path) event.context());
                    System.out.println("watcher: " + event.kind() + " " + changed + " x" + event.count());
                }
                if (!key.reset()) {                                    // the directory itself is gone
                    return;
                }
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("watcher failed: " + e.getMessage());
        }
    }
}
