package at.htlleonding.io;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class ChainDemo {

    public static void main(String[] args) throws IOException {
        InputStream file = new FileInputStream("data/quotes.txt");          // base: touches the disk
        CountingInputStream counter = new CountingInputStream(file);        // decorator: counts bytes
        Reader decoder = new InputStreamReader(counter, StandardCharsets.UTF_8);   // decorator: bytes to chars
        BufferedReader reader = new BufferedReader(decoder);                // decorator: chars to lines

        System.out.println("chain: " + reader.getClass().getSimpleName()
                + " -> " + decoder.getClass().getSimpleName()
                + " -> " + counter.getClass().getSimpleName()
                + " -> " + file.getClass().getSimpleName());

        try (reader) {                                  // closing the outermost closes the chain
            int lines = 0;
            int chars = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
                chars += line.length();
            }
            System.out.println(lines + " lines, " + chars + " characters, "
                    + counter.count() + " bytes passed through the counter");
        }
    }
}
