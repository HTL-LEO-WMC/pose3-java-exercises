package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ChatServer {

    private final Map<String, PrintWriter> mClients = new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {
        new ChatServer().start(8081);
    }

    public void start(int port) throws IOException {
        try (ServerSocket server = new ServerSocket(port);
             ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println("chat listening on " + port);
            while (true) {
                Socket client = server.accept();          // this thread only accepts
                pool.submit(() -> serve(client));         // a virtual thread talks
            }
        }
    }

    private void serve(Socket socket) {
        String name = null;
        try (socket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), UTF_8), true)) {
            out.println("OK your name?");
            name = in.readLine();
            if (name == null || name.isBlank() || mClients.putIfAbsent(name, out) != null) {
                out.println("ERR name missing or taken");
                return;
            }
            System.out.println(name + " joined from " + socket.getRemoteSocketAddress());
            broadcast("* " + name + " joined, " + mClients.size() + " online");
            String line;
            while ((line = in.readLine()) != null) {
                broadcast(name + ": " + line);
            }
        } catch (IOException e) {
            System.err.println("client dropped: " + e.getMessage());
        } finally {
            if (name != null && mClients.remove(name) != null) {
                System.out.println(name + " left");
                broadcast("* " + name + " left, " + mClients.size() + " online");
            }
        }
    }

    private void broadcast(String message) {
        mClients.values().forEach(out -> out.println(message));
    }
}
