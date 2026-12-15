package at.htlleonding.net;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ObjectClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8082);
             ObjectInputStream ois = new ObjectInputStream(
                     new BufferedInputStream(socket.getInputStream()));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), UTF_8), true)) {
            Message message = (Message) ois.readObject();          // blocks until the object arrives
            System.out.println("received: " + message);
            System.out.println("sender:   " + message.sender());
            System.out.println("sent at:  " + message.sentAt());
            out.println("THANKS");
        } catch (EOFException e) {
            System.out.println("server closed the connection");
        } catch (ClassNotFoundException e) {
            System.err.println("unknown class on the wire: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("connection failed: " + e.getMessage());
        }
    }
}
