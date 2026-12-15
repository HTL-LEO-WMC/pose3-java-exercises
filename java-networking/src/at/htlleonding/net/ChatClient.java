package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * A chat client needs two threads: messages from the server arrive at any time,
 * not only as a reply to what we typed. One thread prints, the main thread types.
 */
public class ChatClient {

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8081;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), UTF_8), true);
             Scanner keyboard = new Scanner(System.in)) {

            Thread reader = Thread.ofVirtual().start(() -> {
                try {
                    String line;
                    while ((line = in.readLine()) != null) {
                        System.out.println(line);
                    }
                    System.out.println("server closed the connection");
                } catch (IOException e) {
                    // the socket was closed by our own side, nothing to report
                }
            });

            while (keyboard.hasNextLine() && reader.isAlive()) {
                out.println(keyboard.nextLine());
            }
        }
    }
}
