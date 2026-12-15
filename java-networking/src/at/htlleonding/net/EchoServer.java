package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import static java.nio.charset.StandardCharsets.UTF_8;

public class EchoServer {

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
                        out.println(line.toUpperCase());
                    }
                    System.out.println("client left");
                }
            }
        }
    }
}
