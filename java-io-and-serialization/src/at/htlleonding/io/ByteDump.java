package at.htlleonding.io;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ByteDump {

    public static void main(String[] args) throws IOException {
        String file = args.length > 0 ? args[0] : "data/quotes.txt";

        int count = 0;
        try (InputStream in = new FileInputStream(file)) {
            int b;
            while ((b = in.read()) != -1) {          // 0..255, or -1 at the end
                if (count < 24) {
                    System.out.printf("%02x ", b);
                }
                count++;
            }
        }
        System.out.println();
        System.out.println(count + " bytes read one by one from " + file);

        try (InputStream in = new FileInputStream(file)) {
            byte[] all = in.readAllBytes();          // small files only
            System.out.println(all.length + " bytes with readAllBytes");
        }
    }
}
