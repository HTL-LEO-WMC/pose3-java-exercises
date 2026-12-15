package at.htlleonding.io;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class CharsetLab {

    public static void main(String[] args) throws IOException {
        firstLine("data/quotes.txt", StandardCharsets.UTF_8);
        firstLine("data/quotes.txt", StandardCharsets.ISO_8859_1);
        firstLine("data/quotes-latin1.txt", StandardCharsets.UTF_8);
        firstLine("data/quotes-latin1.txt", StandardCharsets.ISO_8859_1);

        String s = "Grüße";
        System.out.printf("%n\"%s\" is %d chars, %d bytes in UTF-8, %d in ISO-8859-1, %d in UTF-16%n",
                s, s.length(),
                s.getBytes(StandardCharsets.UTF_8).length,
                s.getBytes(StandardCharsets.ISO_8859_1).length,
                s.getBytes(StandardCharsets.UTF_16).length);
        System.out.println("default charset: " + Charset.defaultCharset());
    }

    static void firstLine(String file, Charset charset) throws IOException {
        try (Reader reader = new InputStreamReader(new FileInputStream(file), charset)) {
            StringBuilder line = new StringBuilder();
            int c;
            while ((c = reader.read()) != -1 && c != '\n') {   // a char, or -1
                line.append((char) c);
            }
            System.out.printf("%-22s read as %-10s -> %s%n", file, charset, line);
        }
    }
}
