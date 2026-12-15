package at.htlleonding.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

import static java.nio.charset.StandardCharsets.UTF_8;

public class TimeoutClient {

    public static void main(String[] args) {
        // 1: nothing listens on port 9
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("localhost", 9), 2_000);
        } catch (ConnectException e) {
            System.out.println("1 refused:  " + e.getMessage());
        } catch (IOException e) {
            System.out.println("1 failed:   " + e);
        }

        // 2: a host that never answers, give up after two seconds
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("10.255.255.1", 8080), 2_000);
        } catch (SocketTimeoutException e) {
            System.out.println("2 timeout:  " + e.getMessage());
        } catch (IOException e) {
            System.out.println("2 failed:   " + e);
        }

        // 3: the server is there but too slow for us
        try (Socket socket = new Socket("localhost", 8080);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), UTF_8), true)) {
            socket.setSoTimeout(2_000);
            out.println("PING");
            System.out.println("3 fast:     " + in.readLine());
            out.println("SLOW");
            System.out.println("3 slow:     " + in.readLine());
        } catch (SocketTimeoutException e) {
            System.out.println("3 timeout:  " + e.getMessage());
        } catch (IOException e) {
            System.out.println("3 failed:   " + e);
        }
    }
}
