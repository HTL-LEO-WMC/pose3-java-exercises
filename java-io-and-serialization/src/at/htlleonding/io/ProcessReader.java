package at.htlleonding.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

public class ProcessReader {

    public static void main(String[] args) throws IOException, InterruptedException {
        boolean windows = System.getProperty("os.name").startsWith("Windows");
        ProcessBuilder builder = windows
                ? new ProcessBuilder("cmd.exe", "/c", "dir", "data")
                : new ProcessBuilder("ls", "-l", "data");

        Process process = builder.start();                              // the child starts now
        int lines = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(),         // ITS output is OUR input
                                      Charset.defaultCharset()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("child> " + line);
                lines++;
            }
        }
        int exitCode = process.waitFor();                               // wait for the child to end
        System.out.println(lines + " lines, exit code " + exitCode);
    }
}
