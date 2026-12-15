package at.htlleonding.net;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ObjectServer {

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(8082)) {
            System.out.println("object server on " + server.getLocalPort());
            while (true) {
                try (Socket client = server.accept();
                     ObjectOutputStream oos = new ObjectOutputStream(
                             new BufferedOutputStream(client.getOutputStream()));
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(client.getInputStream(), UTF_8))) {
                    Message message = new Message("server", "Hello from the object server", LocalDateTime.now().withNano(0));
                    oos.writeObject(message);
                    oos.flush();                                  // push it out of the buffer
                    System.out.println("sent " + message + " to " + client.getRemoteSocketAddress());

                    String reply = in.readLine();                 // the agreed text reply
                    System.out.println("client said: " + reply);
                }
            }
        }
    }
}
