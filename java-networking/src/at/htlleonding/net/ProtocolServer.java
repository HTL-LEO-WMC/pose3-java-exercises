package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * A line-based protocol. One request line, one reply line, first word is the status.
 *
 * C: PING            S: OK pong
 * C: ECHO some text  S: OK some text
 * C: TIME            S: OK 10:15:42
 * C: SLOW            S: OK done          (after five seconds)
 * C: QUIT            S: BYE
 * C: anything else   S: ERR unknown command
 */
public class ProtocolServer {

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(8080)) {
            System.out.println("listening on " + server.getLocalPort());
            while (true) {
                try (Socket client = server.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(client.getInputStream(), UTF_8));
                     PrintWriter out = new PrintWriter(
                             new OutputStreamWriter(client.getOutputStream(), UTF_8), true)) {
                    System.out.println("client " + client.getRemoteSocketAddress());
                    String line;
                    while ((line = in.readLine()) != null) {
                        if (!handle(line, out)) {
                            break;
                        }
                    }
                    System.out.println("client left");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    /** Returns false when the client asked to quit. */
    static boolean handle(String line, PrintWriter out) throws InterruptedException {
        String[] parts = line.split(" ", 2);
        switch (parts[0]) {
            case "PING" -> out.println("OK pong");
            case "ECHO" -> out.println("OK " + (parts.length > 1 ? parts[1] : ""));
            case "TIME" -> out.println("OK " + LocalTime.now().withNano(0));
            case "SLOW" -> {
                Thread.sleep(5_000);
                out.println("OK done");
            }
            case "QUIT" -> {
                out.println("BYE");
                return false;
            }
            default -> out.println("ERR unknown command " + parts[0]);
        }
        return true;
    }
}
