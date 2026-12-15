package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;

public class LineClient {

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8080;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), UTF_8), true);
             Scanner keyboard = new Scanner(System.in)) {
            System.out.printf("connected to %s from local port %d%n",
                    socket.getRemoteSocketAddress(), socket.getLocalPort());
            while (keyboard.hasNextLine()) {
                out.println(keyboard.nextLine());
                String reply = in.readLine();
                if (reply == null) {
                    System.out.println("server closed the connection");
                    return;
                }
                System.out.println("server: " + reply);
            }
        }
    }
}
